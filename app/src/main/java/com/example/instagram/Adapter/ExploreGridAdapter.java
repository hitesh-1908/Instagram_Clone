package com.example.instagram.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.instagram.POJO.ExploreResponse;
import com.example.instagram.R;

import java.util.List;

public class ExploreGridAdapter extends RecyclerView.Adapter<ExploreGridAdapter.ExploreViewHolder> {

    private List<ExploreResponse.ExploreItem> exploreList;
    private OnExploreItemClickListener listener;

    public interface OnExploreItemClickListener {
        void onExploreItemClick(int position, String postId);
    }

    public ExploreGridAdapter(List<ExploreResponse.ExploreItem> exploreList, OnExploreItemClickListener listener) {
        this.exploreList = exploreList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ExploreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_explore_post, parent, false);
        return new ExploreViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExploreViewHolder holder, int position) {
        ExploreResponse.ExploreItem item = exploreList.get(position);

        if (item.getImage_versions2() != null && item.getImage_versions2().getCandidates() != null
                && !item.getImage_versions2().getCandidates().isEmpty()) {

            // Get the first candidate for best resolution, or adapt if needed
            String imageUrl = item.getImage_versions2().getCandidates().get(0).getUrl();

            Glide.with(holder.itemView.getContext())
                    .load(imageUrl)
                    .centerCrop()
                    .placeholder(R.color.instabg) // Optional placeholder
                    .into(holder.postImage);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onExploreItemClick(position, item.getId());
            }
        });
    }

    @Override
    public int getItemCount() {
        return exploreList == null ? 0 : exploreList.size();
    }

    public static class ExploreViewHolder extends RecyclerView.ViewHolder {
        ImageView postImage;

        public ExploreViewHolder(@NonNull View itemView) {
            super(itemView);
            postImage = itemView.findViewById(R.id.explore_post_image);
        }
    }
}
