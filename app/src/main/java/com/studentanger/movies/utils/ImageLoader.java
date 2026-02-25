package com.studentanger.movies.utils;

import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestOptions;
import com.studentanger.movies.R;

public class ImageLoader {

    public static void loadPoster(ImageView imageView, String posterPath) {
        String fullUrl = Constants.IMAGE_BASE_URL + Constants.POSTER_SIZE_W342 + posterPath;

        Glide.with(imageView.getContext())
                .load(fullUrl)
                .apply(new RequestOptions()
                        .transform(new RoundedCorners(16))
                        .placeholder(R.drawable.ic_movie_placeholder)
                        .error(R.drawable.ic_movie_placeholder))
                .into(imageView);
    }

    public static void loadBackdrop(ImageView imageView, String backdropPath) {
        String fullUrl = Constants.IMAGE_BASE_URL + Constants.BACKDROP_SIZE_W780 + backdropPath;

        Glide.with(imageView.getContext())
                .load(fullUrl)
                .apply(new RequestOptions()
                        .placeholder(R.drawable.ic_movie_placeholder)
                        .error(R.drawable.ic_movie_placeholder))
                .into(imageView);
    }

    public static void loadPosterHighQuality(ImageView imageView, String posterPath) {
        String fullUrl = Constants.IMAGE_BASE_URL + Constants.POSTER_SIZE_W500 + posterPath;

        Glide.with(imageView.getContext())
                .load(fullUrl)
                .apply(new RequestOptions()
                        .transform(new RoundedCorners(8))
                        .placeholder(R.drawable.ic_movie_placeholder)
                        .error(R.drawable.ic_movie_placeholder))
                .into(imageView);
    }
}

