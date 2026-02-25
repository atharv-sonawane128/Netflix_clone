package com.studentanger.movies.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.GridLayoutManager;

import com.studentanger.movies.R;
import com.studentanger.movies.adapters.MovieAdapter;
import com.studentanger.movies.databinding.FragmentSearchBinding;
import com.studentanger.movies.models.Movie;
import com.studentanger.movies.viewmodel.SearchViewModel;

public class SearchFragment extends Fragment {

    private FragmentSearchBinding binding;
    private SearchViewModel viewModel;
    private MovieAdapter searchAdapter;
    private Runnable searchTimeoutRunnable;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentSearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(SearchViewModel.class);

        setupRecyclerView();
        setupSearchView();
        observeSearchResults();
    }

    private void setupRecyclerView() {
        searchAdapter = new MovieAdapter(this::onMovieClick);
        binding.searchResultsRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.searchResultsRecyclerView.setAdapter(searchAdapter);
    }

    private void setupSearchView() {
        binding.searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() > 2) {
                    android.util.Log.d("SearchFragment", "Searching for: " + s.toString());
                    binding.progressBar.setVisibility(View.VISIBLE);
                    binding.emptyStateText.setVisibility(View.GONE);

                    // Remove previous timeout if exists
                    if (searchTimeoutRunnable != null) {
                        binding.getRoot().removeCallbacks(searchTimeoutRunnable);
                    }

                    // Set new timeout - hide progress bar after 10 seconds
                    searchTimeoutRunnable = () -> {
                        if (binding != null && binding.progressBar.getVisibility() == View.VISIBLE) {
                            android.util.Log.w("SearchFragment", "Search timeout - no response after 10 seconds");
                            binding.progressBar.setVisibility(View.GONE);
                            binding.emptyStateText.setVisibility(View.VISIBLE);
                            binding.emptyStateText.setText("Search timed out. Please check your connection.");
                        }
                    };
                    binding.getRoot().postDelayed(searchTimeoutRunnable, 10000);

                    viewModel.searchMovies(s.toString());
                } else if (s.length() == 0) {
                    binding.emptyStateText.setVisibility(View.VISIBLE);
                    binding.emptyStateText.setText("Search for movies...");
                    binding.progressBar.setVisibility(View.GONE);
                    searchAdapter.setMovies(null);

                    // Cancel timeout
                    if (searchTimeoutRunnable != null) {
                        binding.getRoot().removeCallbacks(searchTimeoutRunnable);
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void observeSearchResults() {
        viewModel.getSearchResults().observe(getViewLifecycleOwner(), movieResponse -> {
            android.util.Log.d("SearchFragment", "Search results observer triggered");

            // Cancel timeout when we get a response
            if (searchTimeoutRunnable != null) {
                binding.getRoot().removeCallbacks(searchTimeoutRunnable);
            }

            binding.progressBar.setVisibility(View.GONE);

            if (movieResponse != null && movieResponse.getResults() != null && !movieResponse.getResults().isEmpty()) {
                android.util.Log.d("SearchFragment", "Search results: " + movieResponse.getResults().size() + " movies found");
                searchAdapter.setMovies(movieResponse.getResults());
                binding.emptyStateText.setVisibility(View.GONE);
            } else {
                android.util.Log.d("SearchFragment", "No search results found");
                binding.emptyStateText.setVisibility(View.VISIBLE);
                binding.emptyStateText.setText("No movies found");
                searchAdapter.setMovies(null);
            }
        });
    }

    private void onMovieClick(Movie movie) {
        Bundle bundle = new Bundle();
        bundle.putInt("movieId", movie.getId());
        bundle.putString("movieTitle", movie.getTitle());
        Navigation.findNavController(binding.getRoot())
                .navigate(R.id.action_search_to_movie_detail, bundle);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Clean up timeout
        if (searchTimeoutRunnable != null && binding != null) {
            binding.getRoot().removeCallbacks(searchTimeoutRunnable);
        }
        binding = null;
    }
}

