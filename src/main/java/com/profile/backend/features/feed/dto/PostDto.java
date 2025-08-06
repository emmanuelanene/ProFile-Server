package com.profile.backend.features.feed.dto;

public class PostDto {
    private String content;
    private String picture = null;

    public PostDto() {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }
}
