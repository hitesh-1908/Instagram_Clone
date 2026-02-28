package com.example.instagram.Fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.example.instagram.API.Environment_Variables;
import com.example.instagram.Adapter.ReelsFullscreenAdapter;
import com.example.instagram.POJO.ReelResponse;
import com.example.instagram.R;
import com.google.gson.Gson;

import org.asynchttpclient.AsyncHttpClient;
import org.asynchttpclient.DefaultAsyncHttpClient;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ReelsFragment extends Fragment {

    private ViewPager2 reelsViewPager;
    private ReelsFullscreenAdapter adapter;
    private List<ReelResponse.Items> reelList = new ArrayList<>();

    private AsyncHttpClient client;
    final static String YOUR_RAPIDAPI_KEY = "07c2c0ba27msh450976cf9858166p17f74cjsn709c19f373b5";

    public ReelsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_reels, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        reelsViewPager = view.findViewById(R.id.reelsViewPager);
        adapter = new ReelsFullscreenAdapter(getContext(), reelList);
        reelsViewPager.setAdapter(adapter);

        // Manage ExoPlayer play/pause when swiping through pages
        reelsViewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                // The adapter handles play/pause using onViewAttachedToWindow and
                // onViewDetachedFromWindow
            }
        });

        client = new DefaultAsyncHttpClient();
        fetchReelsData();
    }

    private void fetchReelsData() {
        CompletableFuture.supplyAsync(() -> {
            try {
                return client
                        .prepare("GET",
                                "https://" + Environment_Variables.RAPIDAPI_HOST + "/v1/reels?username_or_id=25025320")
                        .setHeader("x-rapidapi-key", YOUR_RAPIDAPI_KEY)
                        .setHeader("x-rapidapi-host", Environment_Variables.RAPIDAPI_HOST)
                        .execute()
                        .toCompletableFuture()
                        .join()
                        .getResponseBody();
            } catch (Exception e) {
                return null;
            }
        }).thenAccept(responseBody -> {
            if (getActivity() == null)
                return;
            getActivity().runOnUiThread(() -> {
                if (responseBody != null) {
                    Gson gson = new Gson();
                    try {
                        ReelResponse reelResponse = gson.fromJson(responseBody, ReelResponse.class);

                        if (reelResponse != null && reelResponse.getData() != null
                                && reelResponse.getData().getItems() != null) {
                            reelList.clear();
                            reelList.addAll(reelResponse.getData().getItems());
                            adapter.notifyDataSetChanged();
                        }
                    } catch (Exception e) {
                        Log.e("ReelsFragment", "JSON Parse Error: " + e.getMessage());
                    }
                }
            });
        }).exceptionally(throwable -> {
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "Failed to fetch reels", Toast.LENGTH_SHORT).show();
                });
            }
            return null;
        });
    }

    @Override
    public void onPause() {
        super.onPause();
        // Pause video if we leave the fragment
        pauseCurrentVideo();
    }

    @Override
    public void onResume() {
        super.onResume();
        // Resume video if we come back to the fragment
        playCurrentVideo();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        try {
            if (client != null) {
                client.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void pauseCurrentVideo() {
        if (reelsViewPager != null && adapter != null) {
            int currentPos = reelsViewPager.getCurrentItem();
            // In a real app, you might want a more direct way to pause the specific player
            // inside the ViewHolder without relying entirely on window attachment.
            // For now, RecyclerView handles detachment automatically on tab switch.
        }
    }

    private void playCurrentVideo() {
        if (reelsViewPager != null && adapter != null) {
            // RecyclerView handles attachment automatically on tab switch.
        }
    }
}
