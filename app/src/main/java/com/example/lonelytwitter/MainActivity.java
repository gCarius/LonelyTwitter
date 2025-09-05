package com.example.lonelytwitter;

import android.os.Bundle;
import java.util.ArrayList;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // --Tweets--
        // Make a Normal Tweet (empty string, then set message later)
        NormalTweet myTweet = new NormalTweet("");
        myTweet.setMessage("Hello LonelyTwitter!");
        // Make an Important Tweet
        ImportantTweet importantTweet = new ImportantTweet("This is an IMPORTANT tweet");

        ArrayList<Tweet> tweets = new ArrayList<>();
        tweets.add(myTweet);
        tweets.add(importantTweet);

        for (Tweet t : tweets) {
            System.out.println(t.toString() + " | Important? " + t.isImportant());
        }

        // --MOODS--
        // Make an example of each Mood childs
        HappyMood happy = new HappyMood();
        SadMood sad = new SadMood(new Date(0)); // Jan 1, 1970

        ArrayList<Mood> moods = new ArrayList<>();
        moods.add(happy);
        moods.add(sad);

        for (Mood m : moods) {
            System.out.println(m.getDate() + " | " + m.getMood());
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}