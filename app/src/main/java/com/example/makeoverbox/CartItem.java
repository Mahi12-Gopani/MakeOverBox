package com.example.makeoverbox;

public class CartItem {
    private String name;
    private String price;
    private String duration;
    private int imageResource;

    public CartItem(String name, String price, String duration, int imageResource) {
        this.name = name;
        this.price = price;
        this.duration = duration;
        this.imageResource = imageResource;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public int getImageResource() {
        return imageResource;
    }

    public void setImageResource(int imageResource) {
        this.imageResource = imageResource;
    }
}