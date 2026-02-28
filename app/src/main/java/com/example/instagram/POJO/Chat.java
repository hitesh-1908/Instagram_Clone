package com.example.instagram.POJO;

public class Chat {
    private String username;
    private String profilePicUrl;
    private String lastMessage;

    public Chat(String username, String profilePicUrl, String lastMessage) {
        this.username = username;
        this.profilePicUrl = profilePicUrl;
        this.lastMessage = lastMessage;
    }

    public String getUsername() {
        return username;
    }

    public String getProfilePicUrl() {
        return profilePicUrl;
    }

    public String getLastMessage() {
        return lastMessage;
    }
}
