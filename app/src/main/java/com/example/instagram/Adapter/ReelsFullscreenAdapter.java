package com.example.instagram.Adapter;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.instagram.POJO.ReelResponse;
import com.example.instagram.R;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class ReelsFullscreenAdapter extends RecyclerView.Adapter<ReelsFullscreenAdapter.ReelViewHolder> {

    private List<ReelResponse.Items> reelList;
    private Context context;

    public ReelsFullscreenAdapter(Context context, List<ReelResponse.Items> reelList) {
        this.context = context;
        this.reelList = reelList;
    }

    @NonNull
    @Override
    public ReelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_reel_fullscreen, parent, false);
        return new ReelViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReelViewHolder holder, int position) {
        ReelResponse.Items item = reelList.get(position);

        // Bind data
        if (item.getUser() != null) {
            holder.reelUsername.setText(item.getUser().getUsername());
            Glide.with(context)
                    .load(item.getUser().getProfilePicUrl())
                    .placeholder(R.drawable.user)
                    .into(holder.reelUserProfilePic);
        }

        if (item.getCaption() != null) {
            holder.reelCaption.setText(item.getCaption().getText());
        } else {
            holder.reelCaption.setText("");
        }

        holder.reelLikeCount.setText(formatNumber(item.getLike_count()));
        holder.reelCommentCount.setText(formatNumber(0)); // Comment count not in POJO currently

        // Setup ExoPlayer
        if (item.getMedia() != null && item.getMedia().getVideoVersions() != null
                && !item.getMedia().getVideoVersions().isEmpty()) {
            String videoUrl = item.getMedia().getVideoVersions().get(0).getUrl();
            holder.setVideoUrl(videoUrl);
        } else {
            // Fallback if no video URL is found
            holder.videoProgressBar.setVisibility(View.GONE);
        }
    }

    @Override
    public void onViewAttachedToWindow(@NonNull ReelViewHolder holder) {
        super.onViewAttachedToWindow(holder);
        // Play video when the view is visible on screen
        holder.playVideo();
    }

    @Override
    public void onViewDetachedFromWindow(@NonNull ReelViewHolder holder) {
        super.onViewDetachedFromWindow(holder);
        // Pause video when the view goes off screen
        holder.pauseVideo();
    }

    @Override
    public void onViewRecycled(@NonNull ReelViewHolder holder) {
        super.onViewRecycled(holder);
        // Release player resources fully when the view is recycled
        holder.releasePlayer();
    }

    @Override
    public int getItemCount() {
        return reelList == null ? 0 : reelList.size();
    }

    private String formatNumber(int count) {
        if (count < 1000)
            return String.valueOf(count);
        if (count < 1000000)
            return String.format("%.1fK", count / 1000f);
        return String.format("%.1fM", count / 1000000f);
    }

    public class ReelViewHolder extends RecyclerView.ViewHolder {

        PlayerView playerView;
        ProgressBar videoProgressBar;
        ExoPlayer exoPlayer;
        CircleImageView reelUserProfilePic;
        TextView reelUsername, reelCaption, reelLikeCount, reelCommentCount;
        ImageButton btnReelLike, btnReelComment, btnReelShare, btnReelMore;

        String currentVideoUrl = null;

        public ReelViewHolder(@NonNull View itemView) {
            super(itemView);
            playerView = itemView.findViewById(R.id.playerView);
            videoProgressBar = itemView.findViewById(R.id.videoProgressBar);
            reelUserProfilePic = itemView.findViewById(R.id.reelUserProfilePic);
            reelUsername = itemView.findViewById(R.id.reelUsername);
            reelCaption = itemView.findViewById(R.id.reelCaption);
            reelLikeCount = itemView.findViewById(R.id.reelLikeCount);
            reelCommentCount = itemView.findViewById(R.id.reelCommentCount);
            btnReelLike = itemView.findViewById(R.id.btnReelLike);
            btnReelComment = itemView.findViewById(R.id.btnReelComment);
            btnReelShare = itemView.findViewById(R.id.btnReelShare);
            btnReelMore = itemView.findViewById(R.id.btnReelMore);

            // Setup click to play/pause
            itemView.setOnClickListener(v -> {
                if (exoPlayer != null) {
                    if (exoPlayer.isPlaying()) {
                        exoPlayer.pause();
                    } else {
                        exoPlayer.play();
                    }
                }
            });
        }

        public void setVideoUrl(String url) {
            currentVideoUrl = url;
            if (exoPlayer == null) {
                exoPlayer = new ExoPlayer.Builder(context).build();
                playerView.setPlayer(exoPlayer);

                exoPlayer.addListener(new Player.Listener() {
                    @Override
                    public void onPlaybackStateChanged(int playbackState) {
                        if (playbackState == Player.STATE_BUFFERING) {
                            videoProgressBar.setVisibility(View.VISIBLE);
                        } else if (playbackState == Player.STATE_READY) {
                            videoProgressBar.setVisibility(View.GONE);
                        }
                    }
                });
            } else {
                exoPlayer.stop();
                exoPlayer.clearMediaItems();
            }

            // Loop the video
            exoPlayer.setRepeatMode(Player.REPEAT_MODE_ALL);

            // Set media item
            MediaItem mediaItem = MediaItem.fromUri(Uri.parse(url));
            exoPlayer.setMediaItem(mediaItem);
            exoPlayer.prepare();
        }

        public void playVideo() {
            if (exoPlayer != null && !exoPlayer.isPlaying()) {
                exoPlayer.play();
            }
        }

        public void pauseVideo() {
            if (exoPlayer != null && exoPlayer.isPlaying()) {
                exoPlayer.pause();
            }
        }

        public void releasePlayer() {
            if (exoPlayer != null) {
                exoPlayer.release();
                exoPlayer = null;
                playerView.setPlayer(null);
            }
        }
    }
}
