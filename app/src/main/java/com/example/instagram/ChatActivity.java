package com.example.instagram;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.instagram.Adapter.MessageAdapter;
import com.example.instagram.POJO.Message;

import java.util.ArrayList;
import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class ChatActivity extends AppCompatActivity {

    private ImageButton btnChatBack;
    private CircleImageView chatHeaderPic;
    private TextView chatHeaderName, btnChatSend;
    private EditText etChatMessage;
    private RecyclerView messagesRecyclerView;

    private MessageAdapter messageAdapter;
    private List<Message> messageList;

    private String chatUsername;
    private String chatProfilePicUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        chatUsername = getIntent().getStringExtra("USERNAME");
        chatProfilePicUrl = getIntent().getStringExtra("PROFILE_PIC");

        btnChatBack = findViewById(R.id.btnChatBack);
        chatHeaderPic = findViewById(R.id.chatHeaderPic);
        chatHeaderName = findViewById(R.id.chatHeaderName);
        btnChatSend = findViewById(R.id.btnChatSend);
        etChatMessage = findViewById(R.id.etChatMessage);
        messagesRecyclerView = findViewById(R.id.messagesRecyclerView);

        chatHeaderName.setText(chatUsername != null ? chatUsername : "User");
        if (chatProfilePicUrl != null && !chatProfilePicUrl.isEmpty()) {
            Glide.with(this).load(chatProfilePicUrl).placeholder(R.drawable.user).into(chatHeaderPic);
        }

        btnChatBack.setOnClickListener(v -> finish());

        // Setup mock conversation history
        messageList = new ArrayList<>();
        messageList.add(new Message("Hey there!", false));
        messageList.add(new Message("How are you doing?", false));
        messageList.add(new Message("I'm good, thanks! You?", true));

        // Setup RecyclerView
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager.setStackFromEnd(true); // Start from bottom of chat
        messagesRecyclerView.setLayoutManager(layoutManager);

        messageAdapter = new MessageAdapter(this, messageList, chatProfilePicUrl);
        messagesRecyclerView.setAdapter(messageAdapter);

        // Show/hide Send button based on input
        etChatMessage.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.toString().trim().length() > 0) {
                    btnChatSend.setVisibility(View.VISIBLE);
                } else {
                    btnChatSend.setVisibility(View.GONE);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Handle sending a simulated message
        btnChatSend.setOnClickListener(v -> {
            String text = etChatMessage.getText().toString().trim();
            if (!text.isEmpty()) {
                Message newMessage = new Message(text, true);
                messageList.add(newMessage);
                messageAdapter.notifyItemInserted(messageList.size() - 1);
                messagesRecyclerView.scrollToPosition(messageList.size() - 1); // Scroll to newest
                etChatMessage.setText(""); // Clear input
            }
        });
    }
}
