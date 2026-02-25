package com.studentanger.movies.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.studentanger.movies.models.MovieDetail;
import com.studentanger.movies.models.VideoResponse;
import com.studentanger.movies.repository.MovieRepository;

public class MovieDetailViewModel extends ViewModel {
    private final MovieRepository repository;
    private MutableLiveData<MovieDetail> movieDetail;
    private MutableLiveData<VideoResponse> movieVideos;

    public MovieDetailViewModel() {
        repository = MovieRepository.getInstance();
        movieDetail = new MutableLiveData<>();
        movieVideos = new MutableLiveData<>();
    }

    public LiveData<MovieDetail> getMovieDetail() {
        return movieDetail;
    }

    public LiveData<VideoResponse> getMovieVideos() {
        return movieVideos;
    }

    public void loadMovieDetails(int movieId) {
        android.util.Log.d("MovieDetailViewModel", "Loading movie details for ID: " + movieId);

        // Get the LiveData from repository
        LiveData<MovieDetail> detailsFromRepo = repository.getMovieDetails(movieId);

        // Observe and forward the data
        detailsFromRepo.observeForever(movieDetail -> {
            android.util.Log.d("MovieDetailViewModel", "Movie details received: " + (movieDetail != null ? movieDetail.getTitle() : "null"));
            this.movieDetail.postValue(movieDetail);
        });
    }

    public void loadMovieVideos(int movieId) {
        android.util.Log.d("MovieDetailViewModel", "Loading movie videos for ID: " + movieId);

        // Get the LiveData from repository
        LiveData<VideoResponse> videosFromRepo = repository.getMovieVideos(movieId);

        // Observe and forward the data
        videosFromRepo.observeForever(videoResponse -> {
            android.util.Log.d("MovieDetailViewModel", "Movie videos received: " + (videoResponse != null ? videoResponse.getResults().size() : "null"));
            this.movieVideos.postValue(videoResponse);
        });
    }
}

