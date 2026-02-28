package com.example.instagram.Adapter;

public interface PostItemClicked {
    void onPostImageClicked(int position);

    void onPostLikeClicked(int position);

    void onPostCommentClicked(int position);

    void onPostShareClicked(int position);

    void onPostSaveClicked(int position);

    void onPostUsernameClicked(int position);
}
