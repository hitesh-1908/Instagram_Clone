package com.example.instagram.POJO;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class PostResponse {

    @SerializedName("data")
    private FeedData data;

    public FeedData getData() {
        return data;
    }

    public void setData(FeedData data) {
        this.data = data;
    }

    // --- Nested classes ---

    public static class FeedData {
        @SerializedName("items")
        private List<FeedItem> items;

        public List<FeedItem> getItems() {
            return items;
        }

        public void setItems(List<FeedItem> items) {
            this.items = items;
        }
    }

    public static class FeedItem {
        @SerializedName("id")
        private String id;

        @SerializedName("user")
        private FeedUser user;

        @SerializedName("image_versions2")
        private FeedImageVersions imageVersions;

        @SerializedName("like_count")
        private int likeCount;

        @SerializedName("caption")
        private FeedCaption caption;

        @SerializedName("comment_count")
        private int commentCount;

        @SerializedName("taken_at")
        private long takenAt;

        @SerializedName("media_type")
        private int mediaType;

        // Getters
        public String getId() {
            return id;
        }

        public FeedUser getUser() {
            return user;
        }

        public FeedImageVersions getImageVersions() {
            return imageVersions;
        }

        public int getLikeCount() {
            return likeCount;
        }

        public FeedCaption getCaption() {
            return caption;
        }

        public int getCommentCount() {
            return commentCount;
        }

        public long getTakenAt() {
            return takenAt;
        }

        public int getMediaType() {
            return mediaType;
        }

        // Setters
        public void setId(String id) {
            this.id = id;
        }

        public void setUser(FeedUser user) {
            this.user = user;
        }

        public void setImageVersions(FeedImageVersions imageVersions) {
            this.imageVersions = imageVersions;
        }

        public void setLikeCount(int likeCount) {
            this.likeCount = likeCount;
        }

        public void setCaption(FeedCaption caption) {
            this.caption = caption;
        }

        public void setCommentCount(int commentCount) {
            this.commentCount = commentCount;
        }

        public void setTakenAt(long takenAt) {
            this.takenAt = takenAt;
        }

        public void setMediaType(int mediaType) {
            this.mediaType = mediaType;
        }
    }

    public static class FeedUser {
        @SerializedName("username")
        private String username;

        @SerializedName("profile_pic_url")
        private String profilePicUrl;

        @SerializedName("pk")
        private long pk;

        @SerializedName("full_name")
        private String fullName;

        @SerializedName("is_verified")
        private boolean isVerified;

        public String getUsername() {
            return username;
        }

        public String getProfilePicUrl() {
            return profilePicUrl;
        }

        public long getPk() {
            return pk;
        }

        public String getFullName() {
            return fullName;
        }

        public boolean isVerified() {
            return isVerified;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public void setProfilePicUrl(String profilePicUrl) {
            this.profilePicUrl = profilePicUrl;
        }

        public void setPk(long pk) {
            this.pk = pk;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        public void setVerified(boolean verified) {
            isVerified = verified;
        }
    }

    public static class FeedCaption {
        @SerializedName("text")
        private String text;

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }
    }

    public static class FeedImageVersions {
        @SerializedName("candidates")
        private List<FeedCandidate> candidates;

        public List<FeedCandidate> getCandidates() {
            return candidates;
        }

        public void setCandidates(List<FeedCandidate> candidates) {
            this.candidates = candidates;
        }
    }

    public static class FeedCandidate {
        @SerializedName("url")
        private String url;

        @SerializedName("width")
        private int width;

        @SerializedName("height")
        private int height;

        public String getUrl() {
            return url;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public void setWidth(int width) {
            this.width = width;
        }

        public void setHeight(int height) {
            this.height = height;
        }
    }
}
