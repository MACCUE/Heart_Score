package com.example.myvalentiono;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    // 1. Declare variables at the top
    MediaPlayer musicPlayer;
    EditText editName1, editName2;
    Button btnCalculate,btnShare;
    TextView txtResult, txtQuote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Initialize Music (Make sure you have love_song.mp3 in res/raw)
        musicPlayer = MediaPlayer.create(this, R.raw.love_song);
        if (musicPlayer != null) {
            musicPlayer.setLooping(true);
            musicPlayer.start();
        }

        // 3. Connect Java variables to XML IDs
        editName1 = findViewById(R.id.editName1);
        editName2 = findViewById(R.id.editName2);
        btnCalculate = findViewById(R.id.btnCalculate);
        txtResult = findViewById(R.id.txtResult);
        txtQuote = findViewById(R.id.txtQuote);
        btnShare = findViewById(R.id.btnShare);

        // 4. List of Valentine Quotes
        String[] quotes = {
                "You are the one i meet ! ❤️but insecure",
                "what do you think ?",
                "My heart belongs to you (and coding too😁❤️).",
                "You are my favorite as per now ,hence am loyal .",
                "i dont know if youre loayal too because you might be the father to my kids ."
        };

        // 5. Button Logic - Calculate (YOUR ORIGINAL CODE)
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String person1 = editName1.getText().toString();
                String person2 = editName2.getText().toString();

                if (!person1.isEmpty() && !person2.isEmpty()) {
                    int loveScore = new Random().nextInt(101);
                    txtResult.setText(person1 + " + " + person2 + " = " + loveScore + "% Love!");

                    String randomQuote = quotes[new Random().nextInt(quotes.length)];
                    txtQuote.setText(randomQuote);
                } else {
                    txtResult.setText("Please enter both names!");
                }
            }
        });

        // 6. NEW Share Button Logic (ADDED HERE - after quotes & calculate)
        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String shareText = txtResult.getText().toString() + "\n" + txtQuote.getText().toString();
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
                startActivity(Intent.createChooser(shareIntent, "Share Love Score! 💕"));
            }
        });
    }

    // 7. Stop music when app is closed to save your 97% CPU
    @Override
    protected void onPause() {
        super.onPause();
        if (musicPlayer != null) {
            musicPlayer.release();
            musicPlayer = null;
        }
    }
}
