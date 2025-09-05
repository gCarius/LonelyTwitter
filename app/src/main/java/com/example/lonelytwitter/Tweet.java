package com.example.lonelytwitter;

import java.util.Date;

public abstract class Tweet {
    private Date date;
    private String message;

    // Constructors
    public Tweet(String message) {
        this.date = new Date(); // current date/time
        this.message = message;
    }
    public Tweet(Date date, String message) {
        this.date = date;
        this.message = message;
    }
    // Getters and setters
    public Date getDate() {
        return date;
    }
    public String getMessage() {
        return message;
    }
    public void setDate(Date date) {
        this.date = date;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    // Abstract method
    public abstract Boolean isImportant();

    @Override
    public String toString() {
        return date.toString() + " | " + message;
    }
}
