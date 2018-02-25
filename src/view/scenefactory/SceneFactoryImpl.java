package view.scenefactory;

import javafx.scene.Scene;
import view.scenemanager.SceneManagerImpl;
import view.utilities.Scenes;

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
        new SceneManagerImpl(this.scene, Scenes.MENU);
    }

    @Override
    public void openSettingsScene() {
        new SceneManagerImpl(this.scene, Scenes.SETTINGS);
    }

    @Override
    public void openManualScene() {
        new SceneManagerImpl(this.scene, Scenes.MANUAL);
    }

    @Override
    public void openPauseScene() {
        new SceneManagerImpl(this.scene, Scenes.PAUSE);
    }

    @Override
    public void openGameScene() {
        new SceneManagerImpl(this.scene, Scenes.GAME);
    }

    @Override
    public void openSelectModeScene() {
        new SceneManagerImpl(this.scene, Scenes.SELECTMODE);
    }

}
