package com.example.whackamole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * PlayerActivity: shown when the 30 second game ends.
 * Displays the final score and lets the player enter their name and
 * choose an avatar colour before submitting to the leaderboard.
 */
public class PlayerActivity extends AppCompatActivity {

    private TextView tv_playerscore;              // shows the final score
    private EditText et_playername;               // name input field
    private RadioGroup rg_avator;                 // avatar colour radio group
    private int finalScore;                       // score passed in from the game
    private Leaderboard leaderboardInstance;      // shared leaderboard (singleton)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avator = findViewById(R.id.rg_avator);
        leaderboardInstance = Leaderboard.getInstance();

        // Read the final score sent by the game and display it
        finalScore = getIntent().getIntExtra("finalScore", 0);
        tv_playerscore.setText("Score: " + finalScore);
    }

    /**
     * Called when the "Submit" button is clicked
     * (see XML: android:onClick="onclickSubmit").
     * Saves the player to the leaderboard and opens the LeaderboardActivity.
     */
    public void onclickSubmit(View view) {
        // Read the player name, using a default if left blank
        String name = et_playername.getText().toString().trim();
        if (name.isEmpty()) {
            name = "Player";
        }

        // Work out which avatar colour was selected (Grey is the default)
        int avatarResId = R.drawable.img_grey_mole;
        int checkedId = rg_avator.getCheckedRadioButtonId();
        if (checkedId == R.id.rb_blue) {
            avatarResId = R.drawable.img_blue_mole;
        } else if (checkedId == R.id.rb_orange) {
            avatarResId = R.drawable.img_orange_mole;
        } else if (checkedId == R.id.rb_green) {
            avatarResId = R.drawable.img_green_mole;
        } else if (checkedId == R.id.rb_purple) {
            avatarResId = R.drawable.img_purple_mole;
        } else if (checkedId == R.id.rb_pink) {
            avatarResId = R.drawable.img_pink_mole;
        }

        // Create the player record and add it to the shared leaderboard
        Drawable avatar = ContextCompat.getDrawable(getApplicationContext(), avatarResId);
        Player newPlayer = new Player(name, avatar, finalScore);
        leaderboardInstance.updateLeaderboard(newPlayer);

        // Move on to the leaderboard screen
        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);
    }
}
