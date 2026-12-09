package com.example.whackamole;

import java.util.ArrayList;

/**
 * Leaderboard: stores the top scores of the game.
 *
 * This class uses the SINGLETON design pattern: only one instance of the
 * leaderboard can ever exist, so all Activities share the same data.
 * Access it anywhere with Leaderboard.getInstance().
 */
public class Leaderboard {

    private static Leaderboard leaderboardInstance;  // the single shared instance
    private ArrayList<Player> leaderboard;           // list of top players
    private final int MAX_LEADERBOARD_SIZE = 5;      // only the top 5 are kept

    /**
     * Private constructor so no other class can create a Leaderboard directly.
     */
    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    /**
     * Returns the single shared instance of the Leaderboard,
     * creating it the first time it is needed.
     */
    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a new player to the leaderboard, keeps the list sorted from
     * highest score to lowest, and trims it to the maximum size.
     */
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        // Sort descending by score (highest first)
        leaderboard.sort((p1, p2) -> p2.getPlayerScore() - p1.getPlayerScore());
        // Keep only the top MAX_LEADERBOARD_SIZE entries
        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}
