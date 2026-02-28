package com.example.instagram.Adapter;

import android.content.Context;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.instagram.POJO.PostResponse;
import com.example.instagram.R;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import de.hdodenhof.circleimageview.CircleImageView;

public class PostListAdapter extends RecyclerView.Adapter<PostListAdapter.PostViewHolder> {

    private List<PostResponse.FeedItem> postList;
    private PostItemClicked listener;
    private Context context;
    private Set<String> likedPosts = new HashSet<>();

    public PostListAdapter(List<PostResponse.FeedItem> postList, PostItemClicked listener) {
        this.postList = postList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PostViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.item_post, parent, false);
        return new PostViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PostViewHolder holder, int position) {
        PostResponse.FeedItem post = postList.get(position);

        if (post == null)
            return;

        // User info
        PostResponse.FeedUser user = post.getUser();
        if (user != null) {
            holder.postUsername.setText(user.getUsername());
            Glide.with(context)
                    .load(user.getProfilePicUrl())
                    .placeholder(R.drawable.ic_launcher_background)
                    .into(holder.postProfilePic);
        }

        // Post image
        if (post.getImageVersions() != null && post.getImageVersions().getCandidates() != null
                && !post.getImageVersions().getCandidates().isEmpty()) {
            String imageUrl = post.getImageVersions().getCandidates().get(0).getUrl();
            Glide.with(context)
                    .load(imageUrl)
                    .placeholder(R.drawable.ic_launcher_background)
                    .into(holder.postImage);
        }

        // Like count
        int likeCount = post.getLikeCount();
        holder.postLikeCount.setText(formatNumber(likeCount) + " likes");

        // Caption
        PostResponse.FeedCaption caption = post.getCaption();
        if (caption != null && caption.getText() != null) {
            String username = (user != null) ? user.getUsername() : "";
            holder.postCaption.setText(username + " " + caption.getText());
        } else {
            holder.postCaption.setVisibility(View.GONE);
        }

        // Comment count
        int commentCount = post.getCommentCount();
        if (commentCount > 0) {
            holder.postCommentCount.setText("View all " + formatNumber(commentCount) + " comments");
        } else {
            holder.postCommentCount.setText("No comments yet");
        }

        // Timestamp
        long takenAt = post.getTakenAt();
        holder.postTimestamp.setText(getTimeAgo(takenAt));

        // Like state
        boolean isLiked = likedPosts.contains(post.getId());
        updateLikeIcon(holder.btnLike, isLiked);

        // Like button click
        holder.btnLike.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION)
                return;
            toggleLike(post, holder);
            if (listener != null)
                listener.onPostLikeClicked(pos);
        });

        // Double-tap to like on image
        GestureDetectorCompat gestureDetector = new GestureDetectorCompat(context,
                new GestureDetector.SimpleOnGestureListener() {
                    @Override
                    public boolean onDoubleTap(@NonNull MotionEvent e) {
                        int pos = holder.getAdapterPosition();
                        if (pos == RecyclerView.NO_POSITION)
                            return false;

                        if (!likedPosts.contains(post.getId())) {
                            toggleLike(post, holder);
                        }
                        showHeartAnimation(holder.heartOverlay);
                        return true;
                    }

                    @Override
                    public boolean onSingleTapConfirmed(@NonNull MotionEvent e) {
                        int pos = holder.getAdapterPosition();
                        if (pos != RecyclerView.NO_POSITION && listener != null) {
                            listener.onPostImageClicked(pos);
                        }
                        return true;
                    }
                });

        holder.postImage.setOnTouchListener((v, event) -> {
            gestureDetector.onTouchEvent(event);
            return true;
        });

        // Other button clicks
        holder.btnComment.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION && listener != null)
                listener.onPostCommentClicked(pos);
        });

        holder.btnShare.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION && listener != null)
                listener.onPostShareClicked(pos);
        });

        holder.btnSave.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION && listener != null)
                listener.onPostSaveClicked(pos);
        });

        holder.postUsername.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION && listener != null)
                listener.onPostUsernameClicked(pos);
        });

        holder.postProfilePic.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION && listener != null)
                listener.onPostUsernameClicked(pos);
        });
    }

    private void toggleLike(PostResponse.FeedItem post, PostViewHolder holder) {
        if (likedPosts.contains(post.getId())) {
            likedPosts.remove(post.getId());
            int newCount = post.getLikeCount();
            holder.postLikeCount.setText(formatNumber(newCount) + " likes");
            updateLikeIcon(holder.btnLike, false);
        } else {
            likedPosts.add(post.getId());
            int newCount = post.getLikeCount() + 1;
            holder.postLikeCount.setText(formatNumber(newCount) + " likes");
            updateLikeIcon(holder.btnLike, true);
        }
    }

    private void updateLikeIcon(ImageButton btn, boolean isLiked) {
        if (isLiked) {
            btn.setImageResource(android.R.drawable.btn_star_big_on);
            btn.setColorFilter(0xFFED4956); // Instagram red
        } else {
            btn.setImageResource(android.R.drawable.btn_star_big_off);
            btn.clearColorFilter();
        }
    }

    private void showHeartAnimation(ImageView heartOverlay) {
        heartOverlay.setVisibility(View.VISIBLE);
        heartOverlay.setAlpha(0f);
        heartOverlay.setScaleX(0f);
        heartOverlay.setScaleY(0f);

        heartOverlay.animate()
                .alpha(1f)
                .scaleX(1.3f)
                .scaleY(1.3f)
                .setDuration(200)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .withEndAction(() -> heartOverlay.animate()
                        .alpha(0f)
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(400)
                        .setStartDelay(200)
                        .withEndAction(() -> heartOverlay.setVisibility(View.GONE))
                        .start())
                .start();
    }

    private String formatNumber(int number) {
        if (number >= 1_000_000) {
            return String.format("%.1fM", number / 1_000_000.0);
        } else if (number >= 1_000) {
            return String.format("%.1fK", number / 1_000.0);
        }
        return String.valueOf(number);
    }

    private String getTimeAgo(long takenAtSeconds) {
        long now = System.currentTimeMillis() / 1000;
        long diff = now - takenAtSeconds;

        if (diff < 60)
            return "Just now";
        if (diff < 3600)
            return (diff / 60) + " minutes ago";
        if (diff < 86400)
            return (diff / 3600) + " hours ago";
        if (diff < 604800)
            return (diff / 86400) + " days ago";
        return (diff / 604800) + " weeks ago";
    }

    @Override
    public int getItemCount() {
        return postList != null ? postList.size() : 0;
    }

    public static class PostViewHolder extends RecyclerView.ViewHolder {
        CircleImageView postProfilePic;
        TextView postUsername;
        ImageButton postOptions;
        ImageView postImage;
        ImageView heartOverlay;
        ImageButton btnLike, btnComment, btnShare, btnSave;
        TextView postLikeCount, postCaption, postCommentCount, postTimestamp;

        public PostViewHolder(@NonNull View itemView) {
            super(itemView);
            postProfilePic = itemView.findViewById(R.id.postProfilePic);
            postUsername = itemView.findViewById(R.id.postUsername);
            postOptions = itemView.findViewById(R.id.postOptions);
            postImage = itemView.findViewById(R.id.postImage);
            heartOverlay = itemView.findViewById(R.id.heartOverlay);
            btnLike = itemView.findViewById(R.id.btnLike);
            btnComment = itemView.findViewById(R.id.btnComment);
            btnShare = itemView.findViewById(R.id.btnShare);
            btnSave = itemView.findViewById(R.id.btnSave);
            postLikeCount = itemView.findViewById(R.id.postLikeCount);
            postCaption = itemView.findViewById(R.id.postCaption);
            postCommentCount = itemView.findViewById(R.id.postCommentCount);
            postTimestamp = itemView.findViewById(R.id.postTimestamp);
        }
    }
}
