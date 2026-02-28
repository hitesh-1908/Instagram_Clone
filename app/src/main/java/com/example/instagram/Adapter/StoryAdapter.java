package com.example.instagram.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.instagram.POJO.StoryResponse;
import com.example.instagram.R;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class StoryAdapter extends RecyclerView.Adapter<StoryAdapter.StoryViewHolder> {

    private List<StoryResponse.StoryItem> storyList;
    private OnStoryClickListener listener;
    private Context context;

    public interface OnStoryClickListener {
        void onStoryClicked(int position, long userId);
    }

    public StoryAdapter(List<StoryResponse.StoryItem> storyList, OnStoryClickListener listener) {
        this.storyList = storyList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public StoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.item_story, parent, false);
        return new StoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StoryViewHolder holder, int position) {
        StoryResponse.StoryItem story = storyList.get(position);

        if (story == null || story.getUser() == null)
            return;

        StoryResponse.StoryUser user = story.getUser();
        holder.storyUsername.setText(user.getUsername());

        Glide.with(context)
                .load(user.getProfilePicUrl())
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.storyProfilePic);

        holder.itemView.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION && listener != null) {
                listener.onStoryClicked(pos, user.getPk());
            }
        });
    }

    @Override
    public int getItemCount() {
        return storyList != null ? storyList.size() : 0;
    }

    public static class StoryViewHolder extends RecyclerView.ViewHolder {
        CircleImageView storyProfilePic;
        TextView storyUsername;

        public StoryViewHolder(@NonNull View itemView) {
            super(itemView);
            storyProfilePic = itemView.findViewById(R.id.storyProfilePic);
            storyUsername = itemView.findViewById(R.id.storyUsername);
        }
    }
}
