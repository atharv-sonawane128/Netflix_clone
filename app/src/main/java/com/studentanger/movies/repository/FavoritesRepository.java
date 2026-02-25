package com.studentanger.movies.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;

import com.studentanger.movies.database.FavoriteDao;
import com.studentanger.movies.database.MoviesDatabase;
import com.studentanger.movies.models.Favorite;

import java.util.List;

public class FavoritesRepository {
    private static FavoritesRepository instance;
    private final FavoriteDao favoriteDao;

    private FavoritesRepository(Context context) {
        MoviesDatabase database = MoviesDatabase.getInstance(context);
        this.favoriteDao = database.favoriteDao();
    }

    public static synchronized FavoritesRepository getInstance(Context context) {
        if (instance == null) {
            instance = new FavoritesRepository(context);
        }
        return instance;
    }

    // Add favorite
    public void addFavorite(Favorite favorite) {
        new Thread(() -> favoriteDao.insertFavorite(favorite)).start();
    }

    // Remove favorite
    public void removeFavorite(int movieId) {
        new Thread(() -> favoriteDao.deleteFavoriteById(movieId)).start();
    }

    // Get all favorites
    public LiveData<List<Favorite>> getAllFavorites() {
        return favoriteDao.getAllFavorites();
    }

    // Get favorite by ID
    public LiveData<Favorite> getFavoriteById(int movieId) {
        return favoriteDao.getFavoriteById(movieId);
    }

    // Check if favorite
    public LiveData<Boolean> isFavorite(int movieId) {
        return favoriteDao.isFavorite(movieId);
    }

    // Get favorites count
    public LiveData<Integer> getFavoritesCount() {
        return favoriteDao.getFavoritesCount();
    }
}

