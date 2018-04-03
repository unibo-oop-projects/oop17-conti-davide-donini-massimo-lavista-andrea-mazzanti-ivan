package view.controller;

import view.View;

/**
 * 
 * Represents the pause scene of the game.
 *
 */
public interface PauseController {

    /**
     * @param view
     *            the view of the game.
     */
    void setView(View view);

    /**
     * Resumes the game.
     */
    void resumeGame();
}
