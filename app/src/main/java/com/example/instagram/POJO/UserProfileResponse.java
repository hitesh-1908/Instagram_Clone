package com.example.instagram.POJO;

import com.google.gson.annotations.SerializedName;

public class UserProfileResponse {

    @SerializedName("data")
    private Data data;

    public Data getData() {
        return data;
    }

    public static class Data {
        @SerializedName("user")
        private User user;

        public User getUser() {
            return user;
        }
    }

    public static class User {
        @SerializedName("username")
        private String username;

        @SerializedName("full_name")
        private String fullName;

        @SerializedName("biography")
        private String biography;

        @SerializedName("profile_pic_url")
        private String profilePicUrl;

        @SerializedName("follower_count")
        private int followerCount;

        @SerializedName("following_count")
        private int followingCount;

        @SerializedName("media_count")
        private int mediaCount;

        // Getters
        public String getUsername() {
            return username;
        }

        public String getFullName() {
            return fullName;
        }

        public String getBiography() {
            return biography;
        }

        public String getProfilePicUrl() {
            return profilePicUrl;
        }

        public int getFollowerCount() {
            return followerCount;
        }

        public int getFollowingCount() {
            return followingCount;
        }

        public int getMediaCount() {
            return mediaCount;
        }
    }
}
