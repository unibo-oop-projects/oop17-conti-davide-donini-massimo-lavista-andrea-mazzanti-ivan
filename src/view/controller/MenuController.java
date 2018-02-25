package view.controller;

/**
 * 
 * Represents the main menu of the game.
 *
 */
public interface MenuController {

    /**
     * Starts a new game.
     */
    void newGame();

    /**
     * Opens settings page.
     */
    void openSettings();

    /**
     * Opens manual page.
     */
    void openManual();

    /**
     * Exit from the game.
     */
    void quitGame();
}
