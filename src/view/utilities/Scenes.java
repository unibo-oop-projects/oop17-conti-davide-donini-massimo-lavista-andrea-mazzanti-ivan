package view.utilities;

/**
 * 
 * Enumeration that contains the Game Scenes.
 * 
 *
 */
public enum Scenes {
    /**
     * The Game scene.
     */
    GAME("/view/scenes/Game.fxml"),
    /**
     * The Pause scene.
     */
    PAUSE("/view/scenes/Pause.fxml"),
    /**
     * The game mode selection scene.
     */
    SELECTMODE("/view/scenes/SelectMode.fxml"),
    /**
     * The Main Menu scene.
     */
    MENU("/view/scenes/Menu.fxml"),
    /**
     * The Settings scene.
     */
    SETTINGS("/view/scenes/Settings.fxml"),
    /**
     * The Manual scene.
     */
    MANUAL("/view/scenes/Manual.fxml");

    private final String sceneName;

    Scenes(final String sceneName) {
        this.sceneName = sceneName;
    }

    /**
     * Provides the scene names.
     * @return the string of the scenes.
     */
    public String toString() {
        return this.sceneName;
    }
}
