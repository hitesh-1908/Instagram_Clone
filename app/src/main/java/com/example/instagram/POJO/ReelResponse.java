package com.example.instagram.POJO;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ReelResponse {
    @SerializedName("id")
    private String id;
    @SerializedName("pk")
    private long pk;
    @SerializedName("code")
    private String code;
    @SerializedName("media_type")
    private int mediaType;
    @SerializedName("image_versions2")
    private ImageVersions imageVersions2;
    @SerializedName("user")
    private User user;
    @SerializedName("like_count")
    private int likeCount;
    @SerializedName("caption")
    private Caption caption;
    @SerializedName("video_versions")
    private List<VideoVersion> videoVersions;
    @SerializedName("data")
    private Data data;

    public Data getData() {
        return data;
    }

    public void setData(Data data) {
        this.data = data;
    }

    // Getters and setters...
    public String getId() { return id; }
    public long getPk() {return pk;}
    public String getCode() {return code;}
    public int getMediaType() {return mediaType;}
    public ImageVersions getImageVersions2() {return imageVersions2;}
    public User getUser(){return user;}
    public int getLikeCount() { return likeCount; }
    public Caption getCaption() { return caption; }
    public List<VideoVersion> getVideoVersions() { return videoVersions; }

    public void setId(String id) { this.id = id; }
    public void setPk(long pk) {this.pk = pk;}
    public void setCode(String code) {this.code = code;}
    public void setMediaType(int mediaType) {this.mediaType = mediaType;}
    public void setImageVersions2(ImageVersions imageVersions2) {this.imageVersions2 = imageVersions2;}
    public void setUser(User user){this.user = user;}
    public void setLikeCount(int likeCount) { this.likeCount = likeCount; }
    public void setCaption(Caption caption) { this.caption = caption; }
    public void setVideoVersions(List<VideoVersion> videoVersions) { this.videoVersions = videoVersions; }

    // ... (Existing nested classes: ImageVersions, Candidate, User) ...

    public static class Caption {
        @SerializedName("text")
        private String text;

        public String getText() { return text; }
        public void setText(String text) { this.text = text; }
    }

    public static class VideoVersion {
        @SerializedName("url")
        private String url;

        public String getUrl() { return url; }
        public void setUrl(String url) { this.url = url; }
    }

    public static class Data{
        @SerializedName("items")
        private List<Items> items;

        public List<Items> getItems() {
            return items;
        }

        public void setItems(List<Items> items) {
            this.items = items;
        }
    }

    public static class Items{
        @SerializedName("user")
        private User user;
        @SerializedName("like_count")
        private int like_count;
        @SerializedName("caption")
        private Caption caption;
        @SerializedName("media")
        private Media media;

        public User getUser() {
            return user;
        }

        public void setUser(User user) {
            this.user = user;
        }

        public int getLike_count() {
            return like_count;
        }

        public void setLike_count(int like_count) {
            this.like_count = like_count;
        }

        public Caption getCaption() {
            return caption;
        }

        public void setCaption(Caption caption) {
            this.caption = caption;
        }

        public Media getMedia() {
            return media;
        }

        public void setMedia(Media media) {
            this.media = media;
        }
    }

    public static class Media{
        @SerializedName("id")
        private String id;
        @SerializedName("video_versions")
        private List<VideoVersion> videoVersions;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public List<VideoVersion> getVideoVersions() {
            return videoVersions;
        }

        public void setVideoVersions(List<VideoVersion> videoVersions) {
            this.videoVersions = videoVersions;
        }
    }

    public static class ImageVersions {
        @SerializedName("candidates")
        private List<Candidate> candidates;

        public List<Candidate> getCandidates() { return candidates; }
        public void setCandidates(List<Candidate> candidates) { this.candidates = candidates; }

        public static class Candidate {
            @SerializedName("url")
            private String url;
            // ... other fields

            public String getUrl() { return url; }
            public void setUrl(String url) { this.url = url; }
        }
    }

    public static class User {
        @SerializedName("username")
        private String username;
        @SerializedName("profile_pic_url")
        private String profilePicUrl;
        // ... other user fields

        public String getUsername() { return username; }
        public String getProfilePicUrl() { return profilePicUrl; }
        public void setUsername(String username) { this.username = username; }
        public void setProfilePicUrl(String profilePicUrl) { this.profilePicUrl = profilePicUrl; }
    }
}