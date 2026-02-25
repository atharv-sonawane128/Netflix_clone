package com.studentanger.movies.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.studentanger.movies.R;
import com.studentanger.movies.databinding.ItemFavoriteBinding;
import com.studentanger.movies.models.Favorite;
import java.util.ArrayList;
import java.util.List;

public class FavoriteAdapter extends RecyclerView.Adapter<FavoriteAdapter.FavoriteViewHolder> {

    private List<Favorite> favorites = new ArrayList<>();
    private OnFavoriteClickListener clickListener;
    private OnFavoriteRemoveListener removeListener;

    public interface OnFavoriteClickListener {
        void onFavoriteClick(Favorite favorite);
    }

    public interface OnFavoriteRemoveListener {
        void onFavoriteRemove(Favorite favorite);
    }

    public FavoriteAdapter(OnFavoriteClickListener clickListener, OnFavoriteRemoveListener removeListener) {
        this.clickListener = clickListener;
        this.removeListener = removeListener;
    }

    public void setFavorites(List<Favorite> favorites) {
        this.favorites = favorites;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FavoriteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFavoriteBinding binding = ItemFavoriteBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new FavoriteViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull FavoriteViewHolder holder, int position) {
        Favorite favorite = favorites.get(position);
        holder.bind(favorite);
    }

    @Override
    public int getItemCount() {
        return favorites.size();
    }

    public class FavoriteViewHolder extends RecyclerView.ViewHolder {
        private ItemFavoriteBinding binding;

        public FavoriteViewHolder(@NonNull ItemFavoriteBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Favorite favorite) {
            binding.movieTitle.setText(favorite.getTitle());
            binding.movieRating.setText(String.format("%.1f", favorite.getRating()));

            // Load poster image
            Glide.with(itemView.getContext())
                    .load("https://image.tmdb.org/t/p/w500" + favorite.getPosterPath())
                    .placeholder(R.drawable.ic_movie_placeholder)
                    .error(R.drawable.ic_movie_placeholder)
                    .into(binding.moviePoster);

            // Click listener
            itemView.setOnClickListener(v -> {
                if (clickListener != null) {
                    clickListener.onFavoriteClick(favorite);
                }
            });

            // Remove button
            binding.removeButton.setOnClickListener(v -> {
                if (removeListener != null) {
                    removeListener.onFavoriteRemove(favorite);
                }
            });
        }
    }
}

