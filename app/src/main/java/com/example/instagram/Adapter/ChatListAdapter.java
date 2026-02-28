package com.example.instagram.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.instagram.ChatActivity;
import com.example.instagram.POJO.Chat;
import com.example.instagram.R;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class ChatListAdapter extends RecyclerView.Adapter<ChatListAdapter.ChatViewHolder> {

    private Context context;
    private List<Chat> chatList;

    public ChatListAdapter(Context context, List<Chat> chatList) {
        this.context = context;
        this.chatList = chatList;
    }

    @NonNull
    @Override
    public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_chat, parent, false);
        return new ChatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChatViewHolder holder, int position) {
        Chat chat = chatList.get(position);

        holder.chatUserName.setText(chat.getUsername());
        holder.chatLastMessage.setText(chat.getLastMessage());

        if (chat.getProfilePicUrl() != null && !chat.getProfilePicUrl().isEmpty()) {
            Glide.with(context).load(chat.getProfilePicUrl()).placeholder(R.drawable.user).into(holder.chatUserPic);
        } else {
            holder.chatUserPic.setImageResource(R.drawable.user);
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ChatActivity.class);
            intent.putExtra("USERNAME", chat.getUsername());
            intent.putExtra("PROFILE_PIC", chat.getProfilePicUrl());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return chatList != null ? chatList.size() : 0;
    }

    public static class ChatViewHolder extends RecyclerView.ViewHolder {
        CircleImageView chatUserPic;
        TextView chatUserName, chatLastMessage;

        public ChatViewHolder(@NonNull View itemView) {
            super(itemView);
            chatUserPic = itemView.findViewById(R.id.chatUserPic);
            chatUserName = itemView.findViewById(R.id.chatUserName);
            chatLastMessage = itemView.findViewById(R.id.chatLastMessage);
        }
    }
}
