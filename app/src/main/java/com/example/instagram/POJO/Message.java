package com.example.instagram.POJO;

public class Message {
    private String text;
    private boolean isSentByMe;

    public Message(String text, boolean isSentByMe) {
        this.text = text;
        this.isSentByMe = isSentByMe;
    }

    public String getText() {
        return text;
    }

    public boolean isSentByMe() {
        return isSentByMe;
    }
}
