package com.example.instagram.Fragments;

import android.app.ProgressDialog;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.instagram.R;

import java.io.IOException;

public class AddPostFragment extends Fragment {

    private TextView btnCancelPost, btnSharePost;
    private EditText etPostCaption;
    private FrameLayout imageSelectorFrame;
    private ImageView ivSelectedImage;
    private LinearLayout emptyImageState;

    private Uri selectedImageUri = null;

    private final ActivityResultLauncher<String> openGalleryLauncher = registerForActivityResult(
            new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    selectedImageUri = uri;
                    try {
                        Bitmap bitmap = MediaStore.Images.Media.getBitmap(requireActivity().getContentResolver(), uri);
                        ivSelectedImage.setImageBitmap(bitmap);
                        emptyImageState.setVisibility(View.GONE);
                    } catch (IOException e) {
                        e.printStackTrace();
                        Toast.makeText(getContext(), "Failed to load image", Toast.LENGTH_SHORT).show();
                    }
                }
            });

    public AddPostFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_post, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        btnCancelPost = view.findViewById(R.id.btnCancelPost);
        btnSharePost = view.findViewById(R.id.btnSharePost);
        etPostCaption = view.findViewById(R.id.etPostCaption);
        imageSelectorFrame = view.findViewById(R.id.imageSelectorFrame);
        ivSelectedImage = view.findViewById(R.id.ivSelectedImage);
        emptyImageState = view.findViewById(R.id.emptyImageState);

        imageSelectorFrame.setOnClickListener(v -> {
            // Launch Android native image picker
            openGalleryLauncher.launch("image/*");
        });

        btnCancelPost.setOnClickListener(v -> {
            resetPostState();
        });

        btnSharePost.setOnClickListener(v -> {
            if (selectedImageUri == null) {
                Toast.makeText(getContext(), "Please select an image first", Toast.LENGTH_SHORT).show();
                return;
            }

            // Simulate uploading state
            ProgressDialog progressDialog = new ProgressDialog(getContext());
            progressDialog.setMessage("Uploading post...");
            progressDialog.setCancelable(false);
            progressDialog.show();

            // Simulate network delay for upload
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                progressDialog.dismiss();
                Toast.makeText(getContext(), "Post Shared (Simulated)!", Toast.LENGTH_SHORT).show();
                resetPostState();

                // Optional: navigate back to home fragment here
                // However, since MainActivity manages Bottom Nav, changing tabs
                // programmatically
                // might be better implemented via an interface to MainActivity.
            }, 1500);
        });
    }

    private void resetPostState() {
        selectedImageUri = null;
        ivSelectedImage.setImageDrawable(null);
        emptyImageState.setVisibility(View.VISIBLE);
        etPostCaption.setText("");
    }
}
