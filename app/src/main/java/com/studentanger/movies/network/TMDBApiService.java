package com.studentanger.movies.network;

import com.studentanger.movies.models.MovieDetail;
import com.studentanger.movies.models.MovieResponse;
import com.studentanger.movies.models.VideoResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface TMDBApiService {

    @GET("movie/popular")
    Call<MovieResponse> getPopularMovies(
            @Header("Authorization") String authorization,
            @Query("page") int page,
            @Query("region") String region
    );

    @GET("movie/top_rated")
    Call<MovieResponse> getTopRatedMovies(
            @Header("Authorization") String authorization,
            @Query("page") int page,
            @Query("region") String region
    );

    @GET("movie/now_playing")
    Call<MovieResponse> getNowPlayingMovies(
            @Header("Authorization") String authorization,
            @Query("page") int page,
            @Query("region") String region
    );

    @GET("movie/upcoming")
    Call<MovieResponse> getUpcomingMovies(
            @Header("Authorization") String authorization,
            @Query("page") int page,
            @Query("region") String region
    );

    @GET("trending/movie/day")
    Call<MovieResponse> getTrendingMovies(
            @Header("Authorization") String authorization,
            @Query("page") int page,
            @Query("region") String region
    );

    @GET("trending/movie/week")
    Call<MovieResponse> getTrendingMoviesWeekly(
            @Header("Authorization") String authorization,
            @Query("page") int page,
            @Query("region") String region
    );

    @GET("movie/{movie_id}")
    Call<MovieDetail> getMovieDetails(
            @Path("movie_id") int movieId,
            @Header("Authorization") String authorization
    );

    @GET("search/movie")
    Call<MovieResponse> searchMovies(
            @Header("Authorization") String authorization,
            @Query("query") String query,
            @Query("page") int page
    );

    @GET("discover/movie")
    Call<MovieResponse> discoverMovies(
            @Header("Authorization") String authorization,
            @Query("with_genres") String genres,
            @Query("sort_by") String sortBy,
            @Query("page") int page
    );

    @GET("movie/{movie_id}/videos")
    Call<VideoResponse> getMovieVideos(
            @Path("movie_id") int movieId,
            @Header("Authorization") String authorization
    );
}

