package com.example.makeoverbox;

public class BookAgainItem {
    private String serviceName;
    private String price;
    private int imageResource;

    public BookAgainItem(String serviceName, String price, int imageResource) {
        this.serviceName = serviceName;
        this.price = price;
        this.imageResource = imageResource;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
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