package com.example.whackamole;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * GameLogic: contains all the game-play logic for the Whack-a-Mole game.
 *
 * A Handler + Runnable loop makes a mole appear at a random hole every
 * MOLE_DISPLAY_TIME milliseconds. A CountDownTimer runs the 30 second game
 * and moves to the PlayerActivity when time is up.
 */
public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 1000;  // how long each mole stays up (ms)
    private static final long GAME_DURATION = 30000;     // total game length: 30 seconds (ms)

    private int currentScore;            // player's score so far
    private int timeRemaining;           // seconds left in the game
    private int currentMoleIndex;        // index of the mole currently showing (-1 = none)
    private Handler moleHandler;         // schedules the mole loop without blocking the UI
    private Runnable moleRunnable;       // the repeated "show a new mole" task
    private CountDownTimer gameTimer;    // the 30 second countdown
    private Random random;               // used to pick a random hole
    private ArrayList<Mole> moles;       // the 9 moles (one per hole)
    private TextView scoreTextView;      // "Score: X" text on screen
    private TextView timerTextView;      // "Timer: X" text on screen
    private boolean isGameRunning;       // true while the game is active
    private Context context;             // used to start the next Activity

    /**
     * Constructor: builds the 9 Mole objects from the grid ImageViews and
     * prepares the game (but does not start it - call startGame()).
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.random = new Random();
        this.moleHandler = new Handler(Looper.getMainLooper());
        this.currentScore = 0;
        this.currentMoleIndex = -1;
        this.isGameRunning = false;

        // Create one Mole per hole ImageView
        this.moles = new ArrayList<>();
        for (int i = 0; i < moleViews.size(); i++) {
            moles.add(new Mole(i, moleViews.get(i)));
        }

        // Tapping a visible mole scores a point
        for (final Mole mole : moles) {
            mole.getImageView().setOnClickListener(v -> {
                if (isGameRunning && mole.isVisible()) {
                    currentScore++;
                    updateScoreText();
                    mole.setVisible(false);   // mole is "whacked"
                }
            });
        }
    }

    /**
     * Starts a new game: resets the score, starts the mole loop and the timer.
     */
    public void startGame() {
        currentScore = 0;
        updateScoreText();
        isGameRunning = true;
        startMoleLoop();
        startTimer();
    }

    /**
     * Starts the 30 second countdown. Every second the timer text is updated;
     * when it finishes, the game stops and the PlayerActivity is launched
     * with the final score attached.
     */
    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000);
                timerTextView.setText("Timer: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                // End the game and move to the player details screen
                isGameRunning = false;
                stopMoleLoop();
                hideMole();
                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra("finalScore", currentScore);
                context.startActivity(intent);
            }
        };
        gameTimer.start();
    }

    /**
     * Starts the repeating mole loop: every MOLE_DISPLAY_TIME milliseconds
     * the old mole is hidden and a new one appears in a random hole.
     */
    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                hideMole();
                showMole(random.nextInt(moles.size()));
                // Schedule this task to run again after the display time
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);  // starts the loop
    }

    /**
     * Stops the mole loop so no more moles appear.
     */
    private void stopMoleLoop() {
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
    }

    /**
     * Shows the mole in the hole with the given index.
     */
    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    /**
     * Hides whichever mole is currently visible (if any).
     */
    private void hideMole() {
        if (currentMoleIndex >= 0) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = -1;
        }
    }

    /**
     * Updates the "Score: X" text on screen.
     */
    private void updateScoreText() {
        scoreTextView.setText("Score: " + currentScore);
    }
}
