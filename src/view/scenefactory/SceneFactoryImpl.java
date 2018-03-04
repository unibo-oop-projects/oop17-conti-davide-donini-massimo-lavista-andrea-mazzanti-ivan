package view.scenefactory;

import javafx.scene.Scene;
import view.scenemanager.SceneManagerImpl;
import view.utilities.Screens;

/**
 * 
 * Implements a factory of the game scenes.
 *
 */
public final class SceneFactoryImpl implements SceneFactory {
    private static final SceneFactoryImpl SINGLETON = new SceneFactoryImpl();
    private Scene scene;

    private SceneFactoryImpl() {
    }

    /**
     * Gets the singleton of this class.
     * 
     * @return a StateFactoryImpl Object.
     */
    public static SceneFactoryImpl getClasse() {
        return SINGLETON;
    }

    @Override
    public void setScene(final Scene scene) {
        this.scene = scene;
    }

    @Override
    public void openMenuScene() {
        new SceneManagerImpl(this.scene, Screens.MENU);
    }

    @Override
    public void openSettingsScene() {
        new SceneManagerImpl(this.scene, Screens.SETTINGS);
    }

    @Override
    public void openAchievementsScene() {
        new SceneManagerImpl(this.scene, Screens.ACHIEVEMENTS);
    }

    @Override
    public void openHighScoresScene() {
        new SceneManagerImpl(this.scene, Screens.HIGH_SCORES);
    }

    @Override
    public void openManualScene() {
        new SceneManagerImpl(this.scene, Screens.MANUAL);
    }

    @Override
    public void openPauseScene() {
        new SceneManagerImpl(this.scene, Screens.PAUSE);
    }

    @Override
    public void openGameScene() {
        new SceneManagerImpl(this.scene, Screens.GAME);
    }

    @Override
    public void openSelectModeScene() {
        new SceneManagerImpl(this.scene, Screens.SELECTMODE);
    }

}
