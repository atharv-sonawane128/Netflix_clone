package com.studentanger.movies.utils;

import com.studentanger.movies.models.Movie;
import com.studentanger.movies.models.MovieResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * Mock data generator for testing without internet connection
 */
public class MockDataGenerator {

    public static MovieResponse generateMockMovies() {
        List<Movie> movies = new ArrayList<>();

        // Add 20 mock movies
        movies.add(createMockMovie(1, "Avatar", "/0kl500MglPZqL9pNMyuD8A5UbfJ.jpg", 8.3));
        movies.add(createMockMovie(2, "The Shawshank Redemption", "/lyQCf9cW1ycXCGHAoYYfO7x7zGz.jpg", 9.3));
        movies.add(createMockMovie(3, "Inception", "/9gk7adHYeDMNNGmelZ9hkD918Ot.jpg", 8.8));
        movies.add(createMockMovie(4, "The Dark Knight", "/qJ2tW6WMUDQHoWAQSl4psBZUmvs.jpg", 9.0));
        movies.add(createMockMovie(5, "Interstellar", "/rZsvo0P8pnMjrlBtF3dL2wwTZTA.jpg", 8.6));
        movies.add(createMockMovie(6, "Pulp Fiction", "/d5iIlW_JByJeGcKrBQwWOu4mgkc.jpg", 8.9));
        movies.add(createMockMovie(7, "Forrest Gump", "/arw2vcBveWOVZr6pxd9XTd1TdQa.jpg", 8.8));
        movies.add(createMockMovie(8, "The Matrix", "/vU75weNMD00QTplcnovQEvt8pWm.jpg", 8.7));
        movies.add(createMockMovie(9, "Gladiator", "/PHrZPt75DsNFSZIhTIb3ct0Of1w.jpg", 8.5));
        movies.add(createMockMovie(10, "The Lion King", "/sKCj2dfsKYzJ2s7KcR5sOmRQq82.jpg", 8.3));
        movies.add(createMockMovie(11, "Titanic", "/7WJjV0eL3rXvMFNFJ5jBkR7wwuI.jpg", 7.9));
        movies.add(createMockMovie(12, "The Avengers", "/cezWGsk-DFeJ-PkAbnRBsuy7IMm.jpg", 8.0));
        movies.add(createMockMovie(13, "Iron Man", "/78lPtwv72eTNqFW9COBYI0dWDJa.jpg", 7.6));
        movies.add(createMockMovie(14, "Captain America", "/vSNgUGEqWrETT21tYvLCReyFile.jpg", 6.9));
        movies.add(createMockMovie(15, "Thor", "/prSZX8JxjGGLzMseqyHfxQkb6Dd.jpg", 7.0));
        movies.add(createMockMovie(16, "Black Panther", "/uxzzxijgPIY7r9CC7xIB9GAP0sv.jpg", 7.3));
        movies.add(createMockMovie(17, "Doctor Strange", "/ngBkZsKuNDjBiG6ci86fg1xiklP.jpg", 7.5));
        movies.add(createMockMovie(18, "Ant-Man", "/Or7iZj2z8rPFf01fb4mKx0iCChF.jpg", 7.1));
        movies.add(createMockMovie(19, "Guardians of the Galaxy", "/r7vmZjiyZikJ5zYkcRBT2yeY9x8.jpg", 7.7));
        movies.add(createMockMovie(20, "Spider-Man", "/1g0dhYtq4Cm9qSoNCR0dCvLn2KL.jpg", 7.3));

        MovieResponse response = new MovieResponse();
        response.setResults(movies);
        response.setPage(1);
        response.setTotalPages(50);
        response.setTotalResults(1000);

        return response;
    }

    private static Movie createMockMovie(int id, String title, String posterPath, double rating) {
        Movie movie = new Movie();
        movie.setId(id);
        movie.setTitle(title);
        movie.setOriginalTitle(title);
        movie.setPosterPath(posterPath);
        movie.setBackdropPath(posterPath);
        movie.setOverview("This is a great movie that you will enjoy watching. Check it out now!");
        movie.setVoteAverage(rating);
        movie.setVoteCount(1000 + (id * 100));
        movie.setPopularity(75.5);
        movie.setAdult(false);
        movie.setVideo(false);

        List<Integer> genreIds = new ArrayList<>();
        genreIds.add(id % 3 + 1);
        genreIds.add((id + 1) % 3 + 1);
        movie.setGenreIds(genreIds);

        return movie;
    }
}

