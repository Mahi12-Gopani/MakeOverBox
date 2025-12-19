package com.example.makeoverbox;

public class Favorite {
    private String serviceName;
    private String parlourName;
    private String price;
    private int imageResource;

    public Favorite(String serviceName, String parlourName, String price, int imageResource) {
        this.serviceName = serviceName;
        this.parlourName = parlourName;
        this.price = price;
        this.imageResource = imageResource;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getParlourName() {
        return parlourName;
    }

    public void setParlourName(String parlourName) {
        this.parlourName = parlourName;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public int getImageResource() {
        return imageResource;
    }

    public void setImageResource(int imageResource) {
        this.imageResource = imageResource;
    }
}