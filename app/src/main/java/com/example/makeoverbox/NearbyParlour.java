package com.example.makeoverbox;

public class NearbyParlour {
    private String name;
    private String rating;
    private String distance;
    private int imageResource;

    public NearbyParlour(String name, String rating, String distance, int imageResource) {
        this.name = name;
        this.rating = rating;
        this.distance = distance;
        this.imageResource = imageResource;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getDistance() {
        return distance;
    }

    public void setDistance(String distance) {
        this.distance = distance;
    }

    public int getImageResource() {
        return imageResource;
    }

    public void setImageResource(int imageResource) {
        this.imageResource = imageResource;
    }
}