package com.example.nasaapp;

public class NasaItem {
    private long id;
    private String title;
    private String date;
    private String explanation;
    private String imageUrl;
    private String hdImageUrl;

    public NasaItem() {
    }

    public NasaItem(String title, String date, String explanation, String imageUrl, String hdImageUrl) {
        this.title = title;
        this.date = date;
        this.explanation = explanation;
        this.imageUrl = imageUrl;
        this.hdImageUrl = hdImageUrl;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getHdImageUrl() {
        return hdImageUrl;
    }

    public void setHdImageUrl(String hdImageUrl) {
        this.hdImageUrl = hdImageUrl;
    }
}
