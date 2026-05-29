package com.oe.entity;
import java.util.Date;
public class Video {
    private String id;
    private String title;
    private String poster;
    private int views;
    private String description;
    private String videoUrl;
    private boolean isActive;
    private Date createdAt;
    public Video() {}
    public Video(String id, String title, String poster, String videoUrl, String description) {
        this.id = id;
        this.title = title;
        this.poster = poster;
        this.videoUrl = videoUrl;
        this.description = description;
        this.views = 0;
        this.isActive = true;
        this.createdAt = new Date();
    }
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getPoster() { return poster; }
    public int getViews() { return views; }
    public String getDescription() { return description; }
    public String getVideoUrl() { return videoUrl; }
    public boolean isActive() { return isActive; }
    public Date getCreatedAt() { return createdAt; }
    public void setId(String id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setPoster(String poster) { this.poster = poster; }
    public void setViews(int views) { this.views = views; }
    public void setDescription(String description) { this.description = description; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
    public void setActive(boolean isActive) { this.isActive = isActive; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}