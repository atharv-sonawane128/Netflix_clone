package com.studentanger.movies.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.studentanger.movies.models.MovieResponse;
import com.studentanger.movies.repository.MovieRepository;

public class SearchViewModel extends ViewModel {
    private final MovieRepository repository;
    private MutableLiveData<MovieResponse> searchResults;

    public SearchViewModel() {
        repository = MovieRepository.getInstance();
        searchResults = new MutableLiveData<>();
    }

    public LiveData<MovieResponse> getSearchResults() {
        return searchResults;
    }

    public void searchMovies(String query) {
        if (query != null && !query.trim().isEmpty()) {
            android.util.Log.d("SearchViewModel", "Searching for: " + query);

            // Get the results from repository and forward them to searchResults
            LiveData<MovieResponse> repositoryResults = repository.searchMovies(query, 1);

            // Use observeForever to get the value and then post it to our searchResults
            repositoryResults.observeForever(movieResponse -> {
                android.util.Log.d("SearchViewModel", "Received search results from repository");
                searchResults.postValue(movieResponse);
            });
        }
    }

    public void clearSearch() {
        searchResults.setValue(null);
    }
}

