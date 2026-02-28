package com.example.instagram.Adapter;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.instagram.POJO.NotificationItem;
import com.example.instagram.R;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.NotificationViewHolder> {

    private Context context;
    private List<NotificationItem> notificationItemList;

    public NotificationAdapter(Context context, List<NotificationItem> notificationItemList) {
        this.context = context;
        this.notificationItemList = notificationItemList;
    }

    @NonNull
    @Override
    public NotificationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_notification, parent, false);
        return new NotificationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NotificationViewHolder holder, int position) {
        NotificationItem item = notificationItemList.get(position);

        // Parse HTML to bold usernames (e.g. <b>user</b> liked your photo)
        holder.notificationText.setText(Html.fromHtml(item.getText(), Html.FROM_HTML_MODE_COMPACT));

        // Load profile picture
        if (item.getUserPicUrl() != null && !item.getUserPicUrl().isEmpty()) {
            Glide.with(context).load(item.getUserPicUrl()).placeholder(R.drawable.user)
                    .into(holder.notificationUserPic);
        } else {
            holder.notificationUserPic.setImageResource(R.drawable.user);
        }

        // Handle Type differences (Follow vs Like/Comment)
        if (item.getType() == NotificationItem.Type.FOLLOW) {
            holder.btnFollow.setVisibility(View.VISIBLE);
            holder.notificationPostThumbnail.setVisibility(View.GONE);

            holder.btnFollow.setOnClickListener(v -> {
                // Mock toggle follow state
                if (holder.btnFollow.getText().toString().equals("Follow")) {
                    holder.btnFollow.setText("Following");
                    holder.btnFollow.setBackgroundResource(R.drawable.story_reply_bg); // Change to pill outline
                    holder.btnFollow.setTextColor(context.getResources().getColor(android.R.color.black, null));
                } else {
                    holder.btnFollow.setText("Follow");
                    holder.btnFollow.setBackgroundResource(R.drawable.instabtn_bg); // Change back to solid blue
                    holder.btnFollow.setTextColor(context.getResources().getColor(android.R.color.white, null));
                }
            });

        } else {
            // It's a LIKE or COMMENT, show the post thumbnail
            holder.btnFollow.setVisibility(View.GONE);
            holder.notificationPostThumbnail.setVisibility(View.VISIBLE);

            if (item.getPostThumbnailUrl() != null && !item.getPostThumbnailUrl().isEmpty()) {
                Glide.with(context).load(item.getPostThumbnailUrl()).into(holder.notificationPostThumbnail);
            }
        }

        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(context, "Clicked Notification", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return notificationItemList != null ? notificationItemList.size() : 0;
    }

    static class NotificationViewHolder extends RecyclerView.ViewHolder {
        CircleImageView notificationUserPic;
        TextView notificationText, btnFollow;
        ImageView notificationPostThumbnail;

        NotificationViewHolder(@NonNull View itemView) {
            super(itemView);
            notificationUserPic = itemView.findViewById(R.id.notificationUserPic);
            notificationText = itemView.findViewById(R.id.notificationText);
            btnFollow = itemView.findViewById(R.id.btnFollow);
            notificationPostThumbnail = itemView.findViewById(R.id.notificationPostThumbnail);
        }
    }
}
