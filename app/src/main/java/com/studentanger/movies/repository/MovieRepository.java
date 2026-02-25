package com.studentanger.movies.repository;

import androidx.lifecycle.MutableLiveData;

import com.studentanger.movies.models.MovieDetail;
import com.studentanger.movies.models.MovieResponse;
import com.studentanger.movies.models.VideoResponse;
import com.studentanger.movies.network.RetrofitClient;
import com.studentanger.movies.network.TMDBApiService;
import com.studentanger.movies.utils.Constants;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MovieRepository {
    private static MovieRepository instance;
    private final TMDBApiService apiService;

    private MovieRepository() {
        apiService = RetrofitClient.getInstance().getApiService();
    }

    public static synchronized MovieRepository getInstance() {
        if (instance == null) {
            instance = new MovieRepository();
        }
        return instance;
    }

    public MutableLiveData<MovieResponse> getPopularMovies(int page) {
        MutableLiveData<MovieResponse> data = new MutableLiveData<>();
        apiService.getPopularMovies(Constants.TMDB_ACCESS_TOKEN, page, "US").enqueue(new Callback<MovieResponse>() {
            @Override
            public void onResponse(Call<MovieResponse> call, Response<MovieResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    android.util.Log.d("MovieRepository", "Popular movies response successful: " + response.body().getResults().size());
                    data.setValue(response.body());
                } else {
                    android.util.Log.e("MovieRepository", "Popular movies response unsuccessful: " + response.code());
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<MovieResponse> call, Throwable t) {
                android.util.Log.e("MovieRepository", "Popular movies API call failed: " + t.getMessage(), t);
                data.setValue(null);
            }
        });
        return data;
    }

    public MutableLiveData<MovieResponse> getTopRatedMovies(int page) {
        MutableLiveData<MovieResponse> data = new MutableLiveData<>();
        apiService.getTopRatedMovies(Constants.TMDB_ACCESS_TOKEN, page, "US").enqueue(new Callback<MovieResponse>() {
            @Override
            public void onResponse(Call<MovieResponse> call, Response<MovieResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<MovieResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public MutableLiveData<MovieResponse> getNowPlayingMovies(int page) {
        MutableLiveData<MovieResponse> data = new MutableLiveData<>();
        apiService.getNowPlayingMovies(Constants.TMDB_ACCESS_TOKEN, page, "US").enqueue(new Callback<MovieResponse>() {
            @Override
            public void onResponse(Call<MovieResponse> call, Response<MovieResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<MovieResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public MutableLiveData<MovieResponse> getTrendingMovies(int page) {
        MutableLiveData<MovieResponse> data = new MutableLiveData<>();
        apiService.getTrendingMovies(Constants.TMDB_ACCESS_TOKEN, page, "US").enqueue(new Callback<MovieResponse>() {
            @Override
            public void onResponse(Call<MovieResponse> call, Response<MovieResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    android.util.Log.d("MovieRepository", "Trending movies response successful: " + response.body().getResults().size());
                    data.setValue(response.body());
                } else {
                    android.util.Log.e("MovieRepository", "Trending movies response unsuccessful: " + response.code());
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<MovieResponse> call, Throwable t) {
                android.util.Log.e("MovieRepository", "Trending movies API call failed: " + t.getMessage(), t);
                data.setValue(null);
            }
        });
        return data;
    }

    public MutableLiveData<MovieResponse> getUpcomingMovies(int page) {
        MutableLiveData<MovieResponse> data = new MutableLiveData<>();
        apiService.getUpcomingMovies(Constants.TMDB_ACCESS_TOKEN, page, "US").enqueue(new Callback<MovieResponse>() {
            @Override
            public void onResponse(Call<MovieResponse> call, Response<MovieResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<MovieResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public MutableLiveData<MovieDetail> getMovieDetails(int movieId) {
        MutableLiveData<MovieDetail> data = new MutableLiveData<>();

        android.util.Log.d("MovieRepository", "Fetching movie details for ID: " + movieId);

        apiService.getMovieDetails(movieId, Constants.TMDB_ACCESS_TOKEN).enqueue(new Callback<MovieDetail>() {
            @Override
            public void onResponse(Call<MovieDetail> call, Response<MovieDetail> response) {
                if (response.isSuccessful() && response.body() != null) {
                    android.util.Log.d("MovieRepository", "Movie details loaded successfully: " + response.body().getTitle());
                    data.setValue(response.body());
                } else {
                    android.util.Log.e("MovieRepository", "Movie details response unsuccessful: " + response.code());
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<MovieDetail> call, Throwable t) {
                android.util.Log.e("MovieRepository", "Movie details API call failed: " + t.getMessage(), t);
                data.setValue(null);
            }
        });
        return data;
    }

    public MutableLiveData<MovieResponse> searchMovies(String query, int page) {
        MutableLiveData<MovieResponse> data = new MutableLiveData<>();
        android.util.Log.d("MovieRepository", "Searching for: " + query + " (page: " + page + ")");

        apiService.searchMovies(Constants.TMDB_ACCESS_TOKEN, query, page).enqueue(new Callback<MovieResponse>() {
            @Override
            public void onResponse(Call<MovieResponse> call, Response<MovieResponse> response) {
                android.util.Log.d("MovieRepository", "Search response code: " + response.code());

                if (response.isSuccessful() && response.body() != null) {
                    int resultCount = response.body().getResults() != null ? response.body().getResults().size() : 0;
                    android.util.Log.d("MovieRepository", "Search successful: " + resultCount + " results found");
                    data.setValue(response.body());
                } else {
                    android.util.Log.e("MovieRepository", "Search response unsuccessful: " + response.code());
                    if (response.errorBody() != null) {
                        try {
                            android.util.Log.e("MovieRepository", "Error: " + response.errorBody().string());
                        } catch (Exception e) {
                            android.util.Log.e("MovieRepository", "Error reading error body", e);
                        }
                    }
                    data.setValue(new MovieResponse()); // Return empty response instead of null
                }
            }

            @Override
            public void onFailure(Call<MovieResponse> call, Throwable t) {
                android.util.Log.e("MovieRepository", "Search API call failed: " + t.getMessage(), t);
                data.setValue(new MovieResponse()); // Return empty response instead of null
            }
        });
        return data;
    }

    public MutableLiveData<VideoResponse> getMovieVideos(int movieId) {
        MutableLiveData<VideoResponse> data = new MutableLiveData<>();
        apiService.getMovieVideos(movieId, Constants.TMDB_ACCESS_TOKEN).enqueue(new Callback<VideoResponse>() {
            @Override
            public void onResponse(Call<VideoResponse> call, Response<VideoResponse> response) {
                android.util.Log.d("MovieRepository", "Videos response code: " + response.code());
                if (response.isSuccessful() && response.body() != null) {
                    int videoCount = response.body().getResults() != null ? response.body().getResults().size() : 0;
                    android.util.Log.d("MovieRepository", "Videos response successful: " + videoCount + " videos");
                    if (videoCount > 0) {
                        for (VideoResponse.Video video : response.body().getResults()) {
                            android.util.Log.d("MovieRepository", "  - Video: " + video.getName() + " (Type: " + video.getType() + ", Site: " + video.getSite() + ")");
                        }
                    }
                    data.setValue(response.body());
                } else {
                    android.util.Log.e("MovieRepository", "Videos response unsuccessful: " + response.code());
                    if (response.errorBody() != null) {
                        try {
                            android.util.Log.e("MovieRepository", "Error body: " + response.errorBody().string());
                        } catch (Exception e) {
                            android.util.Log.e("MovieRepository", "Error reading error body", e);
                        }
                    }
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<VideoResponse> call, Throwable t) {
                android.util.Log.e("MovieRepository", "Videos API call failed: " + t.getMessage(), t);
                data.setValue(null);
            }
        });
        return data;
    }
}

