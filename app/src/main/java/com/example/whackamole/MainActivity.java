package com.example.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity: the home screen of the Whack-a-Mole app.
 * Shows the banner image and two buttons: "Play Game" and "Leaderboard".
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /**
     * Called when the "Play Game" button is clicked.
     * Navigates to the GameActivity (see XML: android:onClick="onClickPlay").
     */
    public void onClickPlay(View view) {
        Intent intent = new Intent(this, GameActivity.class);
        startActivity(intent);
    }

    /**
     * Called when the "Leaderboard" button is clicked.
     * Navigates to the LeaderboardActivity (see XML: android:onClick="onClickLeaderboard").
     */
    public void onClickLeaderboard(View view) {
        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);
    }
}
