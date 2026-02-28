package com.example.instagram.Fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.bumptech.glide.Glide;
import com.example.instagram.API.Environment_Variables;
import com.example.instagram.Adapter.ExploreGridAdapter;
import com.example.instagram.POJO.ExploreResponse;
import com.example.instagram.POJO.UserProfileResponse;
import com.example.instagram.R;
import com.google.gson.Gson;

import org.asynchttpclient.AsyncHttpClient;
import org.asynchttpclient.DefaultAsyncHttpClient;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import de.hdodenhof.circleimageview.CircleImageView;

public class ProfileFragment extends Fragment implements ExploreGridAdapter.OnExploreItemClickListener {

    private TextView profileTopUsername, tvPostsCount, tvFollowersCount, tvFollowingCount, tvFullName, tvBio;
    private CircleImageView profileImageView;
    private RecyclerView profilePostsRecyclerView;
    private SwipeRefreshLayout profileSwipeRefresh;
    private Button btnEditProfile;

    private ExploreGridAdapter adapter;
    private List<ExploreResponse.ExploreItem> profilePostsList = new ArrayList<>();

    private AsyncHttpClient client;
    private int completedRequests = 0;

    // Hardcoded for now. Same as HomeFragment/ReelsFragment
    final static String YOUR_RAPIDAPI_KEY = "07c2c0ba27msh450976cf9858166p17f74cjsn709c19f373b5";
    final static String TARGET_USERNAME = "therock";

    public ProfileFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Init views
        profileTopUsername = view.findViewById(R.id.profileTopUsername);
        profileImageView = view.findViewById(R.id.profileImageView);
        tvPostsCount = view.findViewById(R.id.tvPostsCount);
        tvFollowersCount = view.findViewById(R.id.tvFollowersCount);
        tvFollowingCount = view.findViewById(R.id.tvFollowingCount);
        tvFullName = view.findViewById(R.id.tvFullName);
        tvBio = view.findViewById(R.id.tvBio);
        btnEditProfile = view.findViewById(R.id.btnEditProfile);

        profilePostsRecyclerView = view.findViewById(R.id.profilePostsRecyclerView);
        profileSwipeRefresh = view.findViewById(R.id.profileSwipeRefresh);

        profilePostsRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        adapter = new ExploreGridAdapter(profilePostsList, this);
        profilePostsRecyclerView.setAdapter(adapter);

        android.widget.ImageButton btnProfileMenu = view.findViewById(R.id.btnProfileMenu);
        btnProfileMenu.setOnClickListener(v -> {
            if (getActivity() != null) {
                android.content.Intent intent = new android.content.Intent(getActivity(),
                        com.example.instagram.SettingsActivity.class);
                startActivity(intent);
            }
        });

        client = new DefaultAsyncHttpClient();

        profileSwipeRefresh.setOnRefreshListener(this::refreshProfileData);
        profileSwipeRefresh.setColorSchemeColors(getResources().getColor(R.color.instabtn, null));

        // Initial Load
        refreshProfileData();
    }

    private void refreshProfileData() {
        profileSwipeRefresh.setRefreshing(true);
        completedRequests = 0;

        fetchUserInfo();
        fetchUserPosts();
    }

    private void fetchUserInfo() {
        CompletableFuture.supplyAsync(() -> {
            try {
                return client
                        .prepare("GET",
                                "https://" + Environment_Variables.RAPIDAPI_HOST + "/v1/info?username_or_id="
                                        + TARGET_USERNAME)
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
                    try {
                        UserProfileResponse response = new Gson().fromJson(responseBody, UserProfileResponse.class);
                        if (response != null && response.getData() != null && response.getData().getUser() != null) {
                            UserProfileResponse.User user = response.getData().getUser();

                            profileTopUsername.setText(user.getUsername());
                            tvFullName.setText(user.getFullName());
                            tvBio.setText(user.getBiography());

                            tvPostsCount.setText(formatNumber(user.getMediaCount()));
                            tvFollowersCount.setText(formatNumber(user.getFollowerCount()));
                            tvFollowingCount.setText(formatNumber(user.getFollowingCount()));

                            Glide.with(this)
                                    .load(user.getProfilePicUrl())
                                    .placeholder(R.drawable.user)
                                    .into(profileImageView);
                        }
                    } catch (Exception e) {
                        Log.e("ProfileFragment", "Error parsing info JSON: " + e.getMessage());
                    }
                }
                checkRefreshComplete();
            });
        });
    }

    private void fetchUserPosts() {
        // We reuse the explore/grid endpoint functionality or similar to get a user's
        // feed.
        // For demonstration passing the rapid API /v1/feed endpoint format here if
        // available,
        // or falling back to explore grid data structured as ExploreResponse.
        CompletableFuture.supplyAsync(() -> {
            try {
                return client
                        .prepare("GET",
                                "https://" + Environment_Variables.RAPIDAPI_HOST + "/v1/feed?username_or_id="
                                        + TARGET_USERNAME)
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
                    try {
                        // Reusing ExploreResponse POJO mapping since /v1/feed json structure for images
                        // is very similar.
                        ExploreResponse exploreResponse = new Gson().fromJson(responseBody, ExploreResponse.class);
                        if (exploreResponse != null && exploreResponse.getData() != null
                                && exploreResponse.getData().getItems() != null) {
                            profilePostsList.clear();
                            profilePostsList.addAll(exploreResponse.getData().getItems());
                            adapter.notifyDataSetChanged();
                        }
                    } catch (Exception e) {
                        Log.e("ProfileFragment", "Error parsing feed JSON: " + e.getMessage());
                    }
                }
                checkRefreshComplete();
            });
        });
    }

    private synchronized void checkRefreshComplete() {
        completedRequests++;
        if (completedRequests >= 2 && profileSwipeRefresh != null) {
            profileSwipeRefresh.setRefreshing(false);
        }
    }

    private String formatNumber(int count) {
        if (count < 1000)
            return String.valueOf(count);
        if (count < 1000000)
            return String.format("%.1fK", count / 1000f);
        return String.format("%.1fM", count / 1000000f);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        try {
            if (client != null)
                client.close();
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
                    .addToBackStack(null) // Allows the user to press 'back' to return to Profile
                    .commit();
        }
    }
}
