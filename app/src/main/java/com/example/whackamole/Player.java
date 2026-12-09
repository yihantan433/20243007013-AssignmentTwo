package com.example.whackamole;

import android.graphics.drawable.Drawable;

/**
 * Player: represents a player entry on the leaderboard.
 * Stores the player's name, chosen avatar colour and final score.
 */
public class Player {

    private String playerName;      // name entered by the player
    private Drawable playerAvatar;  // avatar image in the chosen colour
    private int playerScore;        // score achieved in the game

    /**
     * Constructor: creates a new player record.
     */
    public Player(String playerName, Drawable playerAvatar, int playerScore) {
        this.playerName = playerName;
        this.playerAvatar = playerAvatar;
        this.playerScore = playerScore;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}
