package com.example.instagram.Fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.instagram.Adapter.ChatListAdapter;
import com.example.instagram.POJO.Chat;
import com.example.instagram.R;

import java.util.ArrayList;
import java.util.List;

public class ChatListFragment extends Fragment {

    private ImageButton btnBack;
    private RecyclerView chatListRecyclerView;
    private ChatListAdapter adapter;
    private List<Chat> chatList;

    public ChatListFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_chat_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        btnBack = view.findViewById(R.id.btnBack);
        chatListRecyclerView = view.findViewById(R.id.chatListRecyclerView);

        // Manage Back Navigation
        btnBack.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });

        // Initialize RecyclerView with dummy data
        chatListRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        chatList = getMockChats();
        adapter = new ChatListAdapter(getContext(), chatList);
        chatListRecyclerView.setAdapter(adapter);
    }

    private List<Chat> getMockChats() {
        List<Chat> mockList = new ArrayList<>();
        mockList.add(new Chat("cristiano", "https://i.pravatar.cc/150?u=1", "Liked a message • 2h"));
        mockList.add(new Chat("therock", "https://i.pravatar.cc/150?u=2", "Active yesterday"));
        mockList.add(
                new Chat("selenagomez", "https://i.pravatar.cc/150?u=3", "Reacted \u2764\uFE0F to your message • 5h"));
        mockList.add(new Chat("kyliejenner", "https://i.pravatar.cc/150?u=4", "Sent you a reel • 1d"));
        mockList.add(new Chat("leomessi", "https://i.pravatar.cc/150?u=5", "Great match! • 1w"));
        return mockList;
    }
}
