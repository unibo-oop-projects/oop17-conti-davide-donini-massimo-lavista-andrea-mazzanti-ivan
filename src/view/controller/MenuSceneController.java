package view.controller;

/**
 * 
 * Represents the main menu of the game.
 *
 */
public interface MenuSceneController {

    /**
     * Opens the Game mode Selection page.
     */
    void newGame();

    /**
     * Opens settings page.
     */
    void openSettings();

    /**
     * Opens Achievements page.
     */
    void openAchievements();

    /**
     * Opens High Scores page.
     */
    void openHighScores();

    /**
     * Opens Manual page.
     */
    void openManual();

    /**
     * Exit from the game.
     */
    void quitGame();
}
