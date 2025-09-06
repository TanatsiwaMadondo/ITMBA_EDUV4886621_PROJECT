package com.example.trip_buddy_eduv4886621;

public class Memory {
    private long id;
    private String title;
    private String description;
    private String location;
    private String mood;
    private long date;
    private String imagePath;
    private String musicPath;
    
    public Memory() {}
    
    public Memory(String title, String description, String location, String mood, long date) {
        this.title = title;
        this.description = description;
        this.location = location;
        this.mood = mood;
        this.date = date;
    }
    
    // Getters and Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public String getMood() { return mood; }
    public void setMood(String mood) { this.mood = mood; }
    
    public long getDate() { return date; }
    public void setDate(long date) { this.date = date; }
    
    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
    
    public String getMusicPath() { return musicPath; }
    public void setMusicPath(String musicPath) { this.musicPath = musicPath; }
}
