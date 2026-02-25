package com.studentanger.movies.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.studentanger.movies.models.MovieResponse;
import com.studentanger.movies.repository.MovieRepository;

public class HomeViewModel extends ViewModel {
    private final MovieRepository repository;
    private MutableLiveData<MovieResponse> trendingMovies;
    private MutableLiveData<MovieResponse> popularMovies;
    private MutableLiveData<MovieResponse> topRatedMovies;
    private MutableLiveData<MovieResponse> nowPlayingMovies;
    private MutableLiveData<MovieResponse> upcomingMovies;

    public HomeViewModel() {
        repository = MovieRepository.getInstance();
    }

    public LiveData<MovieResponse> getTrendingMovies() {
        if (trendingMovies == null) {
            trendingMovies = repository.getTrendingMovies(1);
        }
        return trendingMovies;
    }

    public LiveData<MovieResponse> getPopularMovies() {
        if (popularMovies == null) {
            popularMovies = repository.getPopularMovies(1);
        }
        return popularMovies;
    }

    public LiveData<MovieResponse> getTopRatedMovies() {
        if (topRatedMovies == null) {
            topRatedMovies = repository.getTopRatedMovies(1);
        }
        return topRatedMovies;
    }

    public LiveData<MovieResponse> getNowPlayingMovies() {
        if (nowPlayingMovies == null) {
            nowPlayingMovies = repository.getNowPlayingMovies(1);
        }
        return nowPlayingMovies;
    }

    public LiveData<MovieResponse> getUpcomingMovies() {
        if (upcomingMovies == null) {
            upcomingMovies = repository.getUpcomingMovies(1);
        }
        return upcomingMovies;
    }

    public void refreshData() {
        // Update existing LiveData objects instead of reassigning them
        // This ensures observers continue to work

        LiveData<MovieResponse> trendingFromRepo = repository.getTrendingMovies(1);
        trendingFromRepo.observeForever(data -> {
            if (trendingMovies != null) {
                trendingMovies.postValue(data);
            }
        });

        LiveData<MovieResponse> popularFromRepo = repository.getPopularMovies(1);
        popularFromRepo.observeForever(data -> {
            if (popularMovies != null) {
                popularMovies.postValue(data);
            }
        });

        LiveData<MovieResponse> topRatedFromRepo = repository.getTopRatedMovies(1);
        topRatedFromRepo.observeForever(data -> {
            if (topRatedMovies != null) {
                topRatedMovies.postValue(data);
            }
        });

        LiveData<MovieResponse> nowPlayingFromRepo = repository.getNowPlayingMovies(1);
        nowPlayingFromRepo.observeForever(data -> {
            if (nowPlayingMovies != null) {
                nowPlayingMovies.postValue(data);
            }
        });

        LiveData<MovieResponse> upcomingFromRepo = repository.getUpcomingMovies(1);
        upcomingFromRepo.observeForever(data -> {
            if (upcomingMovies != null) {
                upcomingMovies.postValue(data);
            }
        });
    }
}

