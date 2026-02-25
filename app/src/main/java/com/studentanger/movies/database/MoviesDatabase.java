package com.studentanger.movies.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.studentanger.movies.models.Favorite;

@Database(entities = {Favorite.class}, version = 1, exportSchema = false)
public abstract class MoviesDatabase extends RoomDatabase {
    private static volatile MoviesDatabase instance;

    public abstract FavoriteDao favoriteDao();

    public static MoviesDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (MoviesDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            MoviesDatabase.class,
                            "movies_database"
                    ).build();
                }
            }
        }
        return instance;
    }
}

