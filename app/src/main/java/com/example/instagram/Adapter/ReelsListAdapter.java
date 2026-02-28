package com.example.instagram.Adapter;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.instagram.POJO.ReelResponse;
import com.example.instagram.R;

import java.util.List;

public class ReelsListAdapter extends RecyclerView.Adapter<ReelsListAdapter.ReelsViewHolder> {

    private List<ReelResponse.Items> reelList;
    private ReelsItemClicked listener;
    private Context context;

    public ReelsListAdapter(List<ReelResponse.Items> reelList, ReelsItemClicked listener) {
        this.reelList = reelList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ReelsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.item_reels, parent, false);
        return new ReelsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReelsViewHolder holder, int position) {
        ReelResponse.Items reelItem = reelList.get(position);

        if (reelItem != null) {
            ReelResponse.User user = reelItem.getUser();
            if (user != null) {
                holder.textViewUsername.setText(user.getUsername());
                Log.d("ReelsListAdapter", "Username: " + user.getUsername());

                Glide.with(context)
                        .load(user.getProfilePicUrl())
                        .into(holder.imageViewProfilePic);
            }

            holder.textViewLikes.setText(String.valueOf(reelItem.getLike_count()) + " Likes");
            Log.d("ReelsListAdapter", "Likes: " + reelItem.getLike_count());

            ReelResponse.Caption caption = reelItem.getCaption();
            if (caption != null) {
                holder.textViewCaption.setText(caption.getText());
                Log.d("ReelsListAdapter", "Caption: " + caption.getText());
            }

            ReelResponse.Media media = reelItem.getMedia();
            if (media != null && media.getVideoVersions() != null && !media.getVideoVersions().isEmpty()) {
                String videoUrl = media.getVideoVersions().get(0).getUrl();
                Log.d("ReelsListAdapter", "Video URL: " + videoUrl);

                holder.videoViewReel.setVideoURI(Uri.parse(videoUrl));

                holder.videoViewReel.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mp) {
                        holder.videoViewReel.start();
                    }
                });
            }
        } else {
            holder.textViewUsername.setText("Data not available");
            holder.textViewLikes.setText("0 Likes");
            holder.textViewCaption.setText("");
            holder.imageViewProfilePic.setImageResource(R.drawable.ic_launcher_background);
        }
    }

    @Override
    public int getItemCount() {
        return reelList.size();
    }

    public interface ReelsItemClicked {
        void onReelItemClicked(int position);
    }

    public class ReelsViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        ImageView imageViewProfilePic;
        TextView textViewUsername;
        TextView textViewLikes;
        TextView textViewCaption;
        VideoView videoViewReel;

        public ReelsViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewProfilePic = itemView.findViewById(R.id.profilePic);
            textViewUsername = itemView.findViewById(R.id.username);
            textViewLikes = itemView.findViewById(R.id.likes);
            textViewCaption = itemView.findViewById(R.id.caption);
            videoViewReel = itemView.findViewById(R.id.videoViewReel);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            listener.onReelItemClicked(getAdapterPosition());
        }
    }
}