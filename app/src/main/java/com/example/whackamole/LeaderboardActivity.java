package com.example.whackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * LeaderboardActivity: displays the top 5 players.
 * Reads the shared Leaderboard singleton and fills in the five rows
 * (avatar, name and score) defined in the layout.
 */
public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        // Get the shared leaderboard data
        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();

        // View IDs for the five rows, in order
        int[] avatarIds = {
                R.id.iv_leaderboard_avatar1, R.id.iv_leaderboard_avatar2,
                R.id.iv_leaderboard_avatar3, R.id.iv_leaderboard_avatar4,
                R.id.iv_leaderboard_avatar5};
        int[] nameIds = {
                R.id.tv_leaderboard_name1, R.id.tv_leaderboard_name2,
                R.id.tv_leaderboard_name3, R.id.tv_leaderboard_name4,
                R.id.tv_leaderboard_name5};
        int[] scoreIds = {
                R.id.tv_leaderboard_score1, R.id.tv_leaderboard_score2,
                R.id.tv_leaderboard_score3, R.id.tv_leaderboard_score4,
                R.id.tv_leaderboard_score5};

        // Fill in one row per player (at most 5)
        for (int i = 0; i < players.size() && i < avatarIds.length; i++) {
            Player player = players.get(i);
            ImageView avatarView = findViewById(avatarIds[i]);
            TextView nameView = findViewById(nameIds[i]);
            TextView scoreView = findViewById(scoreIds[i]);

            avatarView.setImageDrawable(player.getPlayerAvatar());
            nameView.setText(player.getPlayerName() + " scored:");
            scoreView.setText(String.valueOf(player.getPlayerScore()));
        }
    }
}
