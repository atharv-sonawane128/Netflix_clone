package com.studentanger.movies.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.studentanger.movies.models.Favorite;

import java.util.List;

@Dao
public interface FavoriteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertFavorite(Favorite favorite);

    @Delete
    void deleteFavorite(Favorite favorite);

    @Query("DELETE FROM favorites WHERE movieId = :movieId")
    void deleteFavoriteById(int movieId);

    @Query("SELECT * FROM favorites ORDER BY addedAt DESC")
    LiveData<List<Favorite>> getAllFavorites();

    @Query("SELECT * FROM favorites WHERE movieId = :movieId LIMIT 1")
    LiveData<Favorite> getFavoriteById(int movieId);

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE movieId = :movieId)")
    LiveData<Boolean> isFavorite(int movieId);

    @Query("SELECT COUNT(*) FROM favorites")
    LiveData<Integer> getFavoritesCount();
}

