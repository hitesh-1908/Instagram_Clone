package com.example.instagram.POJO;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class StoryResponse {

    @SerializedName("data")
    private StoryData data;

    public StoryData getData() {
        return data;
    }

    public void setData(StoryData data) {
        this.data = data;
    }

    public static class StoryData {
        @SerializedName("items")
        private List<StoryItem> items;

        public List<StoryItem> getItems() {
            return items;
        }

        public void setItems(List<StoryItem> items) {
            this.items = items;
        }
    }

    public static class StoryItem {
        @SerializedName("user")
        private StoryUser user;

        @SerializedName("id")
        private String id;

        public StoryUser getUser() {
            return user;
        }

        public void setUser(StoryUser user) {
            this.user = user;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }
    }

    public static class StoryUser {
        @SerializedName("username")
        private String username;

        @SerializedName("profile_pic_url")
        private String profilePicUrl;

        @SerializedName("pk")
        private long pk;

        public String getUsername() {
            return username;
        }

        public String getProfilePicUrl() {
            return profilePicUrl;
        }

        public long getPk() {
            return pk;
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
    }
}
