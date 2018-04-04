package view.utilities;

/**
 * 
 * Enumeration that contains the Game Scenes.
 * 
 *
 */
public enum Screens {
    /**
     * The Game scene.
     */
    GAME("Game.fxml"),
    /**
     * The Pause scene.
     */
    PAUSE("Pause.fxml"),
    /**
     * The game mode selection scene.
     */
    SELECTMODE("ModeSelection.fxml"),
    /**
     * The Main Menu scene.
     */
    MENU("Menu.fxml"),
    /**
     * The Settings scene.
     */
    SETTINGS("Settings.fxml"),
    /**
     * The Manual scene.
     */
    MANUAL("Manual.fxml"),
    /**
     * The Achievements scene.
     */
    ACHIEVEMENTS("Achievements.fxml"),
    /**
     * The High scores scene.
     */
    HIGH_SCORES("HighScores.fxml"),
    /**
     * The Game Over scene.
     */
    GAME_OVER("GameOver.fxml");

    private static final String PATH = "/view/scenes/";
    private final String sceneName;

    Screens(final String sceneName) {
        this.sceneName = sceneName;
    }

    /**
     * Provides the scene names.
     * 
     * @return the scenes name string.
     */
    public String toString() {
        return Screens.PATH + this.sceneName;
    }
}
