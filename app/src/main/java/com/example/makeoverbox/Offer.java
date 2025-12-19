package com.example.makeoverbox;

public class Offer {
    private String code;
    private String title;
    private String description;
    private String validity;

    public Offer(String code, String title, String description, String validity) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.validity = validity;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getValidity() {
        return validity;
    }

    public void setValidity(String validity) {
        this.validity = validity;
    }
}