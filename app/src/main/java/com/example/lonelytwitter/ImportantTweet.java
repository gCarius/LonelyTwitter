package com.example.lonelytwitter;

import java.util.Date;
public class ImportantTweet extends Tweet {
    public ImportantTweet(String message) {
        super(message);  // call Tweet(String message)
    }
    public ImportantTweet(Date date, String message) {
        super(date, message);  // call Tweet(Date date, String message)
    }
    @Override
    public Boolean isImportant() {
        return Boolean.TRUE;  // Important tweets are always important
    }
}

