package com.example.instagram.POJO;

public class NotificationItem {

    public enum Type {
        LIKE,
        COMMENT,
        FOLLOW
    }

    private String userPicUrl;
    private String text;
    private Type type;
    private String postThumbnailUrl; // Used only for LIKE and COMMENT

    // Constructor for Follow notifications (no thumbnail needed)
    public NotificationItem(String userPicUrl, String text, Type type) {
        this.userPicUrl = userPicUrl;
        this.text = text;
        this.type = type;
    }

    // Constructor for Like/Comment notifications (thumbnail needed)
    public NotificationItem(String userPicUrl, String text, Type type, String postThumbnailUrl) {
        this.userPicUrl = userPicUrl;
        this.text = text;
        this.type = type;
        this.postThumbnailUrl = postThumbnailUrl;
    }

    public String getUserPicUrl() {
        return userPicUrl;
    }

    public String getText() {
        return text;
    }

    public Type getType() {
        return type;
    }

    public String getPostThumbnailUrl() {
        return postThumbnailUrl;
    }
}
