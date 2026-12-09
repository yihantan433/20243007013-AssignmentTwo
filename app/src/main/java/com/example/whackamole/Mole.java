package com.example.whackamole;

import android.widget.ImageView;

/**
 * Mole: represents a single mole hole in the 3x3 grid.
 * Each Mole knows its index (0-8) and the ImageView it is displayed in.
 */
public class Mole {

    private int index;              // position of this mole in the grid (0-8)
    private ImageView imageView;    // the ImageView used to display this mole
    private boolean isVisible;      // whether the mole is currently showing

    /**
     * Constructor: a mole starts hidden (showing the empty hole image).
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Shows or hides the mole by swapping the ImageView's image.
     *
     * @param visible true to show the mole, false to show the empty hole
     */
    public void setVisible(boolean visible) {
        this.isVisible = visible;
        if (visible) {
            imageView.setImageResource(R.drawable.img_with_mole);
        } else {
            imageView.setImageResource(R.drawable.img_without_mole);
        }
    }
}
