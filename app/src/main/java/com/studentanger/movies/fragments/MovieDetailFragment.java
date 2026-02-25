package com.studentanger.movies.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.studentanger.movies.R;
import com.studentanger.movies.activities.VideoPlayerActivity;
import com.studentanger.movies.databinding.FragmentMovieDetailBinding;
import com.studentanger.movies.models.Favorite;
import com.studentanger.movies.models.Genre;
import com.studentanger.movies.models.MovieDetail;
import com.studentanger.movies.models.VideoResponse;
import com.studentanger.movies.repository.FavoritesRepository;
import com.studentanger.movies.viewmodel.MovieDetailViewModel;

import androidx.navigation.Navigation;
import androidx.activity.OnBackPressedCallback;

public class MovieDetailFragment extends Fragment {

    private FragmentMovieDetailBinding binding;
    private MovieDetailViewModel viewModel;
    private FavoritesRepository favoritesRepository;
    private int movieId;
    private String movieTitle;
    private String trailerUrl = null;
    private MovieDetail currentMovie;
    private boolean isFavorite = false;
    private Runnable timeoutRunnable;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentMovieDetailBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            movieId = getArguments().getInt("movieId", 0);
            movieTitle = getArguments().getString("movieTitle", "Movie");
        }

        android.util.Log.d("MovieDetailFragment", "Loading movie with ID: " + movieId);

        viewModel = new ViewModelProvider(this).get(MovieDetailViewModel.class);
        favoritesRepository = FavoritesRepository.getInstance(requireContext());

        setupObservers();
        viewModel.loadMovieDetails(movieId);
        viewModel.loadMovieVideos(movieId); // Load trailer videos

        // Check if movie is favorite
        favoritesRepository.isFavorite(movieId).observe(getViewLifecycleOwner(), isFav -> {
            isFavorite = isFav != null && isFav;
            updateFavoriteButton();
        });

        // Handle system back button
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                android.util.Log.d("MovieDetailFragment", "System back button pressed");
                try {
                    Navigation.findNavController(binding.getRoot()).popBackStack();
                } catch (Exception e) {
                    android.util.Log.e("MovieDetailFragment", "Error with system back: " + e.getMessage(), e);
                    requireActivity().finish();
                }
            }
        });

        binding.playButton.setOnClickListener(v -> playMovie());
        binding.backButton.setOnClickListener(v -> {
            android.util.Log.d("MovieDetailFragment", "Back button clicked");
            try {
                Navigation.findNavController(v).popBackStack();
            } catch (Exception e) {
                android.util.Log.e("MovieDetailFragment", "Error navigating back: " + e.getMessage(), e);
                // Fallback to finish activity if navigation fails
                requireActivity().finish();
            }
        });

        // Add heart button click listener
        binding.heartButton.setOnClickListener(v -> toggleFavorite());

        // Add timeout handler - if loading takes more than 10 seconds, show error
        timeoutRunnable = () -> {
            if (binding != null && binding.progressBar.getVisibility() == View.VISIBLE) {
                binding.progressBar.setVisibility(View.GONE);
                Toast.makeText(getContext(), "Failed to load movie details. Please check your internet connection.", Toast.LENGTH_LONG).show();
                Navigation.findNavController(binding.getRoot()).popBackStack();
            }
        };
        view.postDelayed(timeoutRunnable, 10000); // 10 second timeout
    }

    private void setupObservers() {
        viewModel.getMovieDetail().observe(getViewLifecycleOwner(), this::updateUI);
        viewModel.getMovieVideos().observe(getViewLifecycleOwner(), this::updateVideoInfo);
    }

    private void updateVideoInfo(VideoResponse videoResponse) {
        if (videoResponse == null) {
            android.util.Log.e("MovieDetailFragment", "Video response is null - API call may have failed");
            return;
        }

        if (videoResponse.getResults() == null) {
            android.util.Log.e("MovieDetailFragment", "Video results list is null");
            return;
        }

        android.util.Log.d("MovieDetailFragment", "Video response received with " + videoResponse.getResults().size() + " videos");

        if (videoResponse.getResults().isEmpty()) {
            android.util.Log.w("MovieDetailFragment", "No videos found for this movie");
            return;
        }

        // Find the first official trailer
        for (VideoResponse.Video video : videoResponse.getResults()) {
            android.util.Log.d("MovieDetailFragment", "Video: " + video.getName() + ", Type: " + video.getType() + ", Site: " + video.getSite() + ", Key: " + video.getKey());

            if (video.isTrailer() && "YouTube".equalsIgnoreCase(video.getSite())) {
                trailerUrl = video.getYoutubeUrl();
                android.util.Log.d("MovieDetailFragment", "Found official trailer: " + trailerUrl);
                break;
            }
        }

        // If no trailer found, use first YouTube video (regardless of type)
        if (trailerUrl == null) {
            for (VideoResponse.Video video : videoResponse.getResults()) {
                if ("YouTube".equalsIgnoreCase(video.getSite())) {
                    trailerUrl = video.getYoutubeUrl();
                    android.util.Log.d("MovieDetailFragment", "Using first YouTube video: " + trailerUrl);
                    break;
                }
            }
        }

        // If still no video, use the very first one if it's YouTube
        if (trailerUrl == null && !videoResponse.getResults().isEmpty()) {
            VideoResponse.Video firstVideo = videoResponse.getResults().get(0);
            if ("YouTube".equalsIgnoreCase(firstVideo.getSite())) {
                trailerUrl = firstVideo.getYoutubeUrl();
                android.util.Log.d("MovieDetailFragment", "Using first available video: " + trailerUrl);
            } else {
                android.util.Log.w("MovieDetailFragment", "First video is not from YouTube, site: " + firstVideo.getSite());
            }
        }

        if (trailerUrl == null) {
            android.util.Log.w("MovieDetailFragment", "No suitable video found after checking all videos");
        }
    }

    private void updateUI(MovieDetail movie) {
        binding.progressBar.setVisibility(View.GONE);

        if (movie == null) {
            android.util.Log.e("MovieDetailFragment", "Movie details are null");
            Toast.makeText(getContext(), "Failed to load movie details", Toast.LENGTH_SHORT).show();
            Navigation.findNavController(binding.getRoot()).popBackStack();
            return;
        }

        currentMovie = movie;
        android.util.Log.d("MovieDetailFragment", "Updating UI with movie: " + movie.getTitle());

        binding.movieTitle.setText(movie.getTitle());
        movieTitle = movie.getTitle();
        binding.movieOverview.setText(movie.getOverview());
        binding.movieRating.setText(String.format("⭐ %.1f/10", movie.getVoteAverage()));
        binding.movieReleaseDate.setText("Release: " + movie.getReleaseDate());
        binding.movieRuntime.setText(movie.getRuntime() + " min");

        // Genres
        if (movie.getGenres() != null && !movie.getGenres().isEmpty()) {
            StringBuilder genres = new StringBuilder();
            for (Genre genre : movie.getGenres()) {
                genres.append(genre.getName()).append(" • ");
            }
            if (genres.length() > 3) {
                genres.setLength(genres.length() - 3);
            }
            binding.movieGenres.setText(genres.toString());
        }

        // Load backdrop image
        Glide.with(this)
                .load(movie.getFullBackdropPath())
                .placeholder(R.drawable.ic_movie_placeholder)
                .error(R.drawable.ic_movie_placeholder)
                .into(binding.movieBackdrop);

        // Load poster image
        Glide.with(this)
                .load(movie.getFullPosterPath())
                .placeholder(R.drawable.ic_movie_placeholder)
                .error(R.drawable.ic_movie_placeholder)
                .into(binding.moviePoster);

        binding.contentLayout.setVisibility(View.VISIBLE);
    }

    private void updateFavoriteButton() {
        if (isFavorite) {
            binding.heartButton.setImageResource(R.drawable.ic_heart_filled);
            binding.heartButton.setContentDescription("Remove from favorites");
        } else {
            binding.heartButton.setImageResource(R.drawable.ic_heart_outlined);
            binding.heartButton.setContentDescription("Add to favorites");
        }
    }

    private void toggleFavorite() {
        if (currentMovie == null) {
            Toast.makeText(getContext(), "Movie details not loaded yet", Toast.LENGTH_SHORT).show();
            return;
        }

        if (isFavorite) {
            // Remove from favorites
            favoritesRepository.removeFavorite(movieId);
            Toast.makeText(getContext(), "Removed from favorites", Toast.LENGTH_SHORT).show();
        } else {
            // Add to favorites
            Favorite favorite = new Favorite(movieId, currentMovie.getTitle(), currentMovie.getPosterPath(), currentMovie.getVoteAverage());
            favoritesRepository.addFavorite(favorite);
            Toast.makeText(getContext(), "Added to favorites", Toast.LENGTH_SHORT).show();
        }
    }

    private void playMovie() {
        String videoUrl;

        // If we have a trailer URL from TMDB, use it
        if (trailerUrl != null && !trailerUrl.isEmpty()) {
            videoUrl = trailerUrl;
            android.util.Log.d("MovieDetailFragment", "Playing TMDB trailer: " + videoUrl);
        } else {
            // Fallback to sample video if no trailer is available
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4";
            android.util.Log.d("MovieDetailFragment", "No trailer available, using sample video");
            Toast.makeText(getContext(), "No trailer available. Playing sample video.", Toast.LENGTH_SHORT).show();
        }

        Intent intent = new Intent(getContext(), VideoPlayerActivity.class);
        intent.putExtra("video_url", videoUrl);
        intent.putExtra("movie_title", movieTitle != null ? movieTitle : "Movie");
        startActivity(intent);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Remove the timeout runnable to prevent null pointer exceptions
        if (binding != null && timeoutRunnable != null) {
            binding.getRoot().removeCallbacks(timeoutRunnable);
        }
        binding = null;
    }
}

