package com.example.instagram.Fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.example.instagram.API.Environment_Variables;
import com.example.instagram.R;

// You would typically define a POJO for a single post info endpoint here.
// For now, if the endpoint isn't easily available, we can pass data from the grid adapter 
// or fetch it if we know the exact endpoint `/v1/media/info?media_id=XYZ`.

public class PostDetailFragment extends Fragment {

    private String postId;

    private ImageButton btnBack;
    private ImageView detailPostImage;
    private de.hdodenhof.circleimageview.CircleImageView detailUserProfilePic;
    private TextView detailUsername, detailLikeCount, detailCaption;

    public PostDetailFragment() {
        // Required empty public constructor
    }

    public static PostDetailFragment newInstance(String postId) {
        PostDetailFragment fragment = new PostDetailFragment();
        Bundle args = new Bundle();
        args.putString("postId", postId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            postId = getArguments().getString("postId");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_post_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        btnBack = view.findViewById(R.id.btnBack);
        detailPostImage = view.findViewById(R.id.detailPostImage);
        detailUserProfilePic = view.findViewById(R.id.detailUserProfilePic);
        detailUsername = view.findViewById(R.id.detailUsername);
        detailLikeCount = view.findViewById(R.id.detailLikeCount);
        detailCaption = view.findViewById(R.id.detailCaption);

        btnBack.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });

        // Normally, we make an API call here to fetch the specific post details:
        // fetchPostDetails(postId);
        // For demonstration, we will just show a toast indicating it loaded.
        Toast.makeText(getContext(), "Loading Post: " + postId, Toast.LENGTH_SHORT).show();

        // Optional: If you had the full RapidAPI media info endpoint:
        // client.prepare("GET", "https://" + Environment_Variables.RAPIDAPI_HOST +
        // "/v1/media/info?media_id=" + postId)
    }
}
