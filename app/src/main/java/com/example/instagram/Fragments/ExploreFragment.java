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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.instagram.API.Environment_Variables;
import com.example.instagram.Adapter.ExploreGridAdapter;
import com.example.instagram.POJO.ExploreResponse;
import com.example.instagram.R;
import com.google.gson.Gson;

import org.asynchttpclient.AsyncHttpClient;
import org.asynchttpclient.DefaultAsyncHttpClient;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ExploreFragment extends Fragment implements ExploreGridAdapter.OnExploreItemClickListener {

    private RecyclerView exploreRecyclerView;
    private SwipeRefreshLayout exploreSwipeRefresh;
    private ExploreGridAdapter adapter;
    private List<ExploreResponse.ExploreItem> exploreList = new ArrayList<>();

    private AsyncHttpClient client;

    // Hardcoded for now. Same as HomeFragment
    final static String YOUR_RAPIDAPI_KEY = "07c2c0ba27msh450976cf9858166p17f74cjsn709c19f373b5";

    public ExploreFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_explore, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        exploreRecyclerView = view.findViewById(R.id.exploreRecyclerView);
        exploreSwipeRefresh = view.findViewById(R.id.exploreSwipeRefresh);

        // Grid layout with 3 columns for Explore tab
        exploreRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        adapter = new ExploreGridAdapter(exploreList, this);
        exploreRecyclerView.setAdapter(adapter);

        exploreSwipeRefresh.setOnRefreshListener(this::fetchExplorePosts);
        exploreSwipeRefresh.setColorSchemeColors(getResources().getColor(R.color.instabtn, null));

        client = new DefaultAsyncHttpClient();

        // Fetch data initially
        exploreSwipeRefresh.setRefreshing(true);
        fetchExplorePosts();
    }

    private void fetchExplorePosts() {
        CompletableFuture.supplyAsync(() -> {
            try {
                return client
                        .prepare("GET",
                                "https://" + Environment_Variables.RAPIDAPI_HOST + "/v1/explore/grid")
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
                        ExploreResponse exploreResponse = gson.fromJson(responseBody, ExploreResponse.class);

                        if (exploreResponse != null && exploreResponse.getData() != null
                                && exploreResponse.getData().getItems() != null) {
                            exploreList.clear();
                            exploreList.addAll(exploreResponse.getData().getItems());
                            adapter.notifyDataSetChanged();
                        }
                    } catch (Exception e) {
                        Log.e("ExploreFragment", "Error parsing JSON: " + e.getMessage());
                    }
                }
                exploreSwipeRefresh.setRefreshing(false);
            });
        }).exceptionally(throwable -> {
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "Failed to fetch explore feed", Toast.LENGTH_SHORT).show();
                    exploreSwipeRefresh.setRefreshing(false);
                });
            }
            return null;
        });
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

    @Override
    public void onExploreItemClick(int position, String postId) {
        if (getActivity() != null) {
            PostDetailFragment postDetailFragment = PostDetailFragment.newInstance(postId);
            getActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, postDetailFragment)
                    .addToBackStack(null) // Allows the user to press 'back' to return to Explore
                    .commit();
        }
    }
}
