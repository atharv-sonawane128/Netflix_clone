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
import androidx.recyclerview.widget.GridLayoutManager;

import com.studentanger.movies.R;
import com.studentanger.movies.adapters.FavoriteAdapter;
import com.studentanger.movies.databinding.FragmentMySpaceBinding;
import com.studentanger.movies.models.Favorite;
import com.studentanger.movies.repository.FavoritesRepository;

public class MySpaceFragment extends Fragment {

    private FragmentMySpaceBinding binding;
    private FavoritesRepository favoritesRepository;
    private FavoriteAdapter favoriteAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentMySpaceBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        favoritesRepository = FavoritesRepository.getInstance(requireContext());

        setupRecyclerView();
        observeFavorites();
    }

    private void setupRecyclerView() {
        favoriteAdapter = new FavoriteAdapter(this::onFavoriteClick, this::onFavoriteRemove);
        binding.favoritesRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        binding.favoritesRecyclerView.setAdapter(favoriteAdapter);
    }

    private void observeFavorites() {
        favoritesRepository.getAllFavorites().observe(getViewLifecycleOwner(), favorites -> {
            if (favorites != null && !favorites.isEmpty()) {
                binding.emptyStateText.setVisibility(View.GONE);
                binding.favoritesRecyclerView.setVisibility(View.VISIBLE);
                favoriteAdapter.setFavorites(favorites);
                binding.favoritesCount.setText("❤️ " + favorites.size() + " Favorites");
            } else {
                binding.emptyStateText.setVisibility(View.VISIBLE);
                binding.favoritesRecyclerView.setVisibility(View.GONE);
                binding.emptyStateText.setText("No favorites yet!\n\nAdd movies to your favorites by tapping the heart icon on movie details.");
                binding.favoritesCount.setText("❤️ 0 Favorites");
            }
        });
    }

    private void onFavoriteClick(Favorite favorite) {
        // Navigate to movie detail
        Bundle bundle = new Bundle();
        bundle.putInt("movieId", favorite.getMovieId());
        bundle.putString("movieTitle", favorite.getTitle());
        Navigation.findNavController(binding.getRoot())
                .navigate(R.id.action_myspace_to_movie_detail, bundle);
    }

    private void onFavoriteRemove(Favorite favorite) {
        favoritesRepository.removeFavorite(favorite.getMovieId());
        Toast.makeText(getContext(), "Removed from favorites", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

