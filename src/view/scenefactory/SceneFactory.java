package view.scenefactory;

import javafx.scene.Scene;

/**
 * 
 * Represents a factory of the game scenes.
 *
 */
public interface SceneFactory {

    /**
     * Sets a new game scene.
     * 
     * @param scene
     *            the scene that must to be loaded.
     */
    void setScene(Scene scene);

    /**
     * Opens the main menu scene.
     */
    void openMenuScene();

    /**
     * Opens the main menu settings scene.
     */
    void openSettingsScene();

    /**
     * Opens the main menu achievements scene.
     */
    void openAchievementsScene();

    /**
     * Opens the main menu high scores scene.
     */
    void openHighScoresScene();

    /**
     * Opens the main menu manual scene.
     */
    void openManualScene();

    /**
     * Opens the pause scene.
     */
    void openPauseScene();

    /**
     * Opens the game scene.
     */
    void openGameScene();

    /**
     * Opens the game mode selection scene.
     */
    void openSelectModeScene();

}
