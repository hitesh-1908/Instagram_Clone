package com.example.instagram.Fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.instagram.Adapter.NotificationAdapter;
import com.example.instagram.POJO.NotificationItem;
import com.example.instagram.R;

import java.util.ArrayList;
import java.util.List;

public class NotificationsFragment extends Fragment {

    private RecyclerView notificationsRecyclerView;
    private NotificationAdapter adapter;
    private List<NotificationItem> notificationList;

    public NotificationsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_notifications, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        notificationsRecyclerView = view.findViewById(R.id.notificationsRecyclerView);
        notificationsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Populate Mock Data
        notificationList = getMockNotifications();
        adapter = new NotificationAdapter(getContext(), notificationList);
        notificationsRecyclerView.setAdapter(adapter);
    }

    private List<NotificationItem> getMockNotifications() {
        List<NotificationItem> mockList = new ArrayList<>();

        mockList.add(new NotificationItem(
                "https://i.pravatar.cc/150?u=12",
                "<b>cristiano</b> liked your photo. <font color='#8E8E8E'>12m</font>",
                NotificationItem.Type.LIKE,
                "https://picsum.photos/200/200?random=1"));

        mockList.add(new NotificationItem(
                "https://i.pravatar.cc/150?u=15",
                "<b>therock</b> started following you. <font color='#8E8E8E'>2h</font>",
                NotificationItem.Type.FOLLOW));

        mockList.add(new NotificationItem(
                "https://i.pravatar.cc/150?u=9",
                "<b>selenagomez</b> mentioned you in a comment: @demo Great shot! <font color='#8E8E8E'>5h</font>",
                NotificationItem.Type.COMMENT,
                "https://picsum.photos/200/200?random=2"));

        mockList.add(new NotificationItem(
                "https://i.pravatar.cc/150?u=5",
                "<b>leomessi</b> started following you. <font color='#8E8E8E'>1d</font>",
                NotificationItem.Type.FOLLOW));

        mockList.add(new NotificationItem(
                "https://i.pravatar.cc/150?u=4",
                "<b>kyliejenner</b> and 42 others liked your reel. <font color='#8E8E8E'>2d</font>",
                NotificationItem.Type.LIKE,
                "https://picsum.photos/200/200?random=3"));

        return mockList;
    }
}
