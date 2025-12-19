package com.example.makeoverbox;

public class Booking {
    private String serviceName;
    private String parlourName;
    private String dateTime;
    private String bookingId;
    private String price;
    private String status; // New field for booking status
    private String userName; // Field for user name

    public Booking(String serviceName, String parlourName, String dateTime, String bookingId, String price) {
        this.serviceName = serviceName;
        this.parlourName = parlourName;
        this.dateTime = dateTime;
        this.bookingId = bookingId;
        this.price = price;
        this.status = "Upcoming"; // Default status
        this.userName = "John Doe"; // Default user name
    }

    public Booking(String serviceName, String parlourName, String dateTime, String bookingId, String price, String status) {
        this.serviceName = serviceName;
        this.parlourName = parlourName;
        this.dateTime = dateTime;
        this.bookingId = bookingId;
        this.price = price;
        this.status = status;
        this.userName = "John Doe"; // Default user name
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

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}