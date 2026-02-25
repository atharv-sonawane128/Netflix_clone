package com.studentanger.movies.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.studentanger.movies.R;
import com.studentanger.movies.adapters.MovieAdapter;
import com.studentanger.movies.databinding.FragmentHomeBinding;
import com.studentanger.movies.models.Movie;
import com.studentanger.movies.utils.NetworkUtils;
import com.studentanger.movies.viewmodel.HomeViewModel;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private HomeViewModel viewModel;
    private MovieAdapter trendingAdapter;
    private MovieAdapter popularAdapter;
    private MovieAdapter topRatedAdapter;
    private MovieAdapter nowPlayingAdapter;
    private MovieAdapter upcomingAdapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        setupRecyclerViews();

        // Check network connectivity before loading data
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            showNetworkError();
            return;
        }

        observeData();
    }

    private void setupRecyclerViews() {
        // ...existing code...
        trendingAdapter = new MovieAdapter(this::onMovieClick);
        binding.trendingRecyclerView.setLayoutManager(
                new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.trendingRecyclerView.setAdapter(trendingAdapter);

        popularAdapter = new MovieAdapter(this::onMovieClick);
        binding.popularRecyclerView.setLayoutManager(
                new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.popularRecyclerView.setAdapter(popularAdapter);

        topRatedAdapter = new MovieAdapter(this::onMovieClick);
        binding.topRatedRecyclerView.setLayoutManager(
                new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.topRatedRecyclerView.setAdapter(topRatedAdapter);

        nowPlayingAdapter = new MovieAdapter(this::onMovieClick);
        binding.nowPlayingRecyclerView.setLayoutManager(
                new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.nowPlayingRecyclerView.setAdapter(nowPlayingAdapter);

        upcomingAdapter = new MovieAdapter(this::onMovieClick);
        binding.upcomingRecyclerView.setLayoutManager(
                new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.upcomingRecyclerView.setAdapter(upcomingAdapter);
    }

    private void showNetworkError() {
        binding.progressBar.setVisibility(View.GONE);
        String networkStatus = NetworkUtils.getNetworkStatus(getContext());

        android.util.Log.e("HomeFragment", "Network Error: " + networkStatus);

        Toast.makeText(getContext(),
            "⚠️ " + networkStatus + "\n\nPlease enable WiFi or mobile data to load movies",
            Toast.LENGTH_LONG).show();
    }

    private void observeData() {
        binding.progressBar.setVisibility(View.VISIBLE);

        // Observe Trending Movies
        viewModel.getTrendingMovies().observe(getViewLifecycleOwner(), movieResponse -> {
            binding.progressBar.setVisibility(View.GONE);
            if (movieResponse != null && movieResponse.getResults() != null) {
                trendingAdapter.setMovies(movieResponse.getResults());
                android.util.Log.d("HomeFragment", "Trending movies loaded: " + movieResponse.getResults().size());
            } else {
                android.util.Log.e("HomeFragment", "Trending movies response is null or empty");
                Toast.makeText(getContext(), "Failed to load trending movies", Toast.LENGTH_SHORT).show();
            }
        });

        // Observe Popular Movies
        viewModel.getPopularMovies().observe(getViewLifecycleOwner(), movieResponse -> {
            if (movieResponse != null && movieResponse.getResults() != null) {
                popularAdapter.setMovies(movieResponse.getResults());
                android.util.Log.d("HomeFragment", "Popular movies loaded: " + movieResponse.getResults().size());
            } else {
                android.util.Log.e("HomeFragment", "Popular movies response is null or empty");
            }
        });

        // Observe Top Rated Movies
        viewModel.getTopRatedMovies().observe(getViewLifecycleOwner(), movieResponse -> {
            if (movieResponse != null && movieResponse.getResults() != null) {
                topRatedAdapter.setMovies(movieResponse.getResults());
                android.util.Log.d("HomeFragment", "Top rated movies loaded: " + movieResponse.getResults().size());
            } else {
                android.util.Log.e("HomeFragment", "Top rated movies response is null or empty");
            }
        });

        // Observe Now Playing Movies
        viewModel.getNowPlayingMovies().observe(getViewLifecycleOwner(), movieResponse -> {
            if (movieResponse != null && movieResponse.getResults() != null) {
                nowPlayingAdapter.setMovies(movieResponse.getResults());
                android.util.Log.d("HomeFragment", "Now playing movies loaded: " + movieResponse.getResults().size());
            } else {
                android.util.Log.e("HomeFragment", "Now playing movies response is null or empty");
            }
        });

        // Observe Upcoming Movies
        viewModel.getUpcomingMovies().observe(getViewLifecycleOwner(), movieResponse -> {
            if (movieResponse != null && movieResponse.getResults() != null) {
                upcomingAdapter.setMovies(movieResponse.getResults());
                android.util.Log.d("HomeFragment", "Upcoming movies loaded: " + movieResponse.getResults().size());
            } else {
                android.util.Log.e("HomeFragment", "Upcoming movies response is null or empty");
            }
        });
    }

    private void onMovieClick(Movie movie) {
        Bundle bundle = new Bundle();
        bundle.putInt("movieId", movie.getId());
        bundle.putString("movieTitle", movie.getTitle());
        Navigation.findNavController(binding.getRoot())
                .navigate(R.id.action_home_to_movie_detail, bundle);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

