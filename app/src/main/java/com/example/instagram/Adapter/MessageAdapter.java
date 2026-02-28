package com.example.instagram.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.instagram.POJO.Message;
import com.example.instagram.R;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class MessageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int VIEW_TYPE_SENT = 1;
    private static final int VIEW_TYPE_RECEIVED = 2;

    private Context context;
    private List<Message> messageList;
    private String recipientProfilePicUrl;

    public MessageAdapter(Context context, List<Message> messageList, String recipientProfilePicUrl) {
        this.context = context;
        this.messageList = messageList;
        this.recipientProfilePicUrl = recipientProfilePicUrl;
    }

    @Override
    public int getItemViewType(int position) {
        if (messageList.get(position).isSentByMe()) {
            return VIEW_TYPE_SENT;
        } else {
            return VIEW_TYPE_RECEIVED;
        }
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_SENT) {
            View view = LayoutInflater.from(context).inflate(R.layout.item_message_sent, parent, false);
            return new SentMessageViewHolder(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.item_message_received, parent, false);
            return new ReceivedMessageViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Message message = messageList.get(position);

        if (holder.getItemViewType() == VIEW_TYPE_SENT) {
            ((SentMessageViewHolder) holder).tvSentMessage.setText(message.getText());
        } else {
            ReceivedMessageViewHolder receivedHolder = (ReceivedMessageViewHolder) holder;
            receivedHolder.tvReceivedMessage.setText(message.getText());

            // Load the small avatar next to received messages
            if (recipientProfilePicUrl != null && !recipientProfilePicUrl.isEmpty()) {
                Glide.with(context)
                        .load(recipientProfilePicUrl)
                        .placeholder(R.drawable.user)
                        .into(receivedHolder.ivReceivedProfilePic);
            } else {
                receivedHolder.ivReceivedProfilePic.setImageResource(R.drawable.user);
            }
        }
    }

    @Override
    public int getItemCount() {
        return messageList != null ? messageList.size() : 0;
    }

    static class SentMessageViewHolder extends RecyclerView.ViewHolder {
        TextView tvSentMessage;

        SentMessageViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSentMessage = itemView.findViewById(R.id.tvSentMessage);
        }
    }

    static class ReceivedMessageViewHolder extends RecyclerView.ViewHolder {
        TextView tvReceivedMessage;
        CircleImageView ivReceivedProfilePic;

        ReceivedMessageViewHolder(@NonNull View itemView) {
            super(itemView);
            tvReceivedMessage = itemView.findViewById(R.id.tvReceivedMessage);
            ivReceivedProfilePic = itemView.findViewById(R.id.ivReceivedProfilePic);
        }
    }
}
