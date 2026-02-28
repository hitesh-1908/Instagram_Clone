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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.instagram.API.Environment_Variables;
import com.example.instagram.Adapter.PostItemClicked;
import com.example.instagram.Adapter.PostListAdapter;
import com.example.instagram.Adapter.ReelsListAdapter;
import com.example.instagram.Adapter.StoryAdapter;
import com.example.instagram.POJO.PostResponse;
import com.example.instagram.POJO.ReelResponse;
import com.example.instagram.POJO.StoryResponse;
import com.example.instagram.R;
import com.google.gson.Gson;

import org.asynchttpclient.AsyncHttpClient;
import org.asynchttpclient.DefaultAsyncHttpClient;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class HomeFragment extends Fragment implements ReelsListAdapter.ReelsItemClicked,
        PostItemClicked, StoryAdapter.OnStoryClickListener {

    private RecyclerView recyclerViewReels, recyclerViewFeed, recyclerViewStories;
    private SwipeRefreshLayout swipeRefreshLayout;

    private List<ReelResponse.Items> reelList = new ArrayList<>();
    private List<PostResponse.FeedItem> feedList = new ArrayList<>();
    private List<StoryResponse.StoryItem> storyList = new ArrayList<>();

    private AsyncHttpClient client;
    private int completedRequests = 0;

    final static String YOUR_RAPIDAPI_KEY = "07c2c0ba27msh450976cf9858166p17f74cjsn709c19f373b5";

    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize UI
        recyclerViewReels = view.findViewById(R.id.recyclerViewReels);
        recyclerViewReels.setLayoutManager(new LinearLayoutManager(getContext()));

        recyclerViewFeed = view.findViewById(R.id.recyclerViewFeed);
        recyclerViewFeed.setLayoutManager(new LinearLayoutManager(getContext()));

        recyclerViewStories = view.findViewById(R.id.recyclerViewStories);
        recyclerViewStories.setLayoutManager(
                new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));

        swipeRefreshLayout = view.findViewById(R.id.swipeRefreshLayout);
        swipeRefreshLayout.setOnRefreshListener(this::refreshAllData);
        swipeRefreshLayout.setColorSchemeColors(getResources().getColor(R.color.instabtn, null));

        android.widget.ImageButton btnMessages = view.findViewById(R.id.btnMessages);
        btnMessages.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, new ChatListFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });

        android.widget.ImageButton btnHeart = view.findViewById(R.id.btnHeart);
        btnHeart.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, new NotificationsFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });

        client = new DefaultAsyncHttpClient();

        // Fetch data initially
        refreshAllData();
    }

    private void refreshAllData() {
        swipeRefreshLayout.setRefreshing(true);
        completedRequests = 0;
        reelList.clear();
        feedList.clear();
        storyList.clear();

        fetchReelsData();
        fetchFeedPosts();
        fetchStories();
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
                    ReelResponse reelResponse = gson.fromJson(responseBody, ReelResponse.class);

                    if (reelResponse != null && reelResponse.getData() != null
                            && reelResponse.getData().getItems() != null) {
                        reelList.addAll(reelResponse.getData().getItems());
                        ReelsListAdapter adapter = new ReelsListAdapter(reelList, this);
                        recyclerViewReels.setAdapter(adapter);
                    }
                }
                checkRefreshComplete();
            });
        }).exceptionally(throwable -> {
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "Failed to fetch reels", Toast.LENGTH_SHORT).show();
                    checkRefreshComplete();
                });
            }
            return null;
        });
    }

    private void fetchFeedPosts() {
        CompletableFuture.supplyAsync(() -> {
            try {
                return client
                        .prepare("GET",
                                "https://" + Environment_Variables.RAPIDAPI_HOST + "/v1/feed?username_or_id=25025320")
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
                    PostResponse postResponse = gson.fromJson(responseBody, PostResponse.class);

                    if (postResponse != null && postResponse.getData() != null
                            && postResponse.getData().getItems() != null) {
                        feedList.addAll(postResponse.getData().getItems());
                        PostListAdapter adapter = new PostListAdapter(feedList, this);
                        recyclerViewFeed.setAdapter(adapter);
                    }
                }
                checkRefreshComplete();
            });
        }).exceptionally(throwable -> {
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "Failed to fetch feed", Toast.LENGTH_SHORT).show();
                    checkRefreshComplete();
                });
            }
            return null;
        });
    }

    private void fetchStories() {
        CompletableFuture.supplyAsync(() -> {
            try {
                return client
                        .prepare("GET",
                                "https://" + Environment_Variables.RAPIDAPI_HOST
                                        + "/v1/stories?username_or_id=25025320")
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
                    StoryResponse storyResponse = gson.fromJson(responseBody, StoryResponse.class);

                    if (storyResponse != null && storyResponse.getData() != null
                            && storyResponse.getData().getItems() != null) {
                        storyList.addAll(storyResponse.getData().getItems());
                        StoryAdapter adapter = new StoryAdapter(storyList, this);
                        recyclerViewStories.setAdapter(adapter);
                    }
                }
                checkRefreshComplete();
            });
        }).exceptionally(throwable -> {
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "Failed to fetch stories", Toast.LENGTH_SHORT).show();
                    checkRefreshComplete();
                });
            }
            return null;
        });
    }

    private void checkRefreshComplete() {
        completedRequests++;
        if (completedRequests >= 3 && swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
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

    // --- ReelsItemClicked ---
    @Override
    public void onReelItemClicked(int position) {
    }

    // --- PostItemClicked ---
    @Override
    public void onPostImageClicked(int position) {
    }

    @Override
    public void onPostLikeClicked(int position) {
    }

    @Override
    public void onPostCommentClicked(int position) {
    }

    @Override
    public void onPostShareClicked(int position) {
    }

    @Override
    public void onPostSaveClicked(int position) {
    }

    @Override
    public void onPostUsernameClicked(int position) {
    }

    // --- StoryAdapter.OnStoryClickListener ---
    @Override
    public void onStoryClicked(int position, long userId) {
    }
}
