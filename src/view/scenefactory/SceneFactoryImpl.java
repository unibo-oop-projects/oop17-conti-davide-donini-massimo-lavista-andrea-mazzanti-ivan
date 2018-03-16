package view.scenefactory;

import javafx.stage.Stage;
import view.scenemanager.SceneManagerImpl;
import view.utilities.Screens;

/**
 * 
 * Implements a factory of the game scenes.
 *
 */
public final class SceneFactoryImpl implements SceneFactory {
    private static final SceneFactoryImpl SINGLETON = new SceneFactoryImpl();
    private Stage stage;

    private SceneFactoryImpl() {
    }

    /**
     * Gets the singleton of this class.
     * 
     * @return a StateFactoryImpl Object.
     */
    public static SceneFactoryImpl getSceneFactoryImpl() {
        return SINGLETON;
    }

    @Override
    public void setStage(final Stage stage) {
        this.stage = stage;
    }

    @Override
    public Stage getStage() {
        return this.stage;
    }

    @Override
    public void openMenuScene() {
        new SceneManagerImpl(this.stage, Screens.MENU);
    }

    @Override
    public void openSettingsScene() {
        new SceneManagerImpl(this.stage, Screens.SETTINGS);
    }

    @Override
    public void openAchievementsScene() {
        new SceneManagerImpl(this.stage, Screens.ACHIEVEMENTS);
    }

    @Override
    public void openHighScoresScene() {
        new SceneManagerImpl(this.stage, Screens.HIGH_SCORES);
    }

    @Override
    public void openManualScene() {
        new SceneManagerImpl(this.stage, Screens.MANUAL);
    }

    @Override
    public void openPauseScene() {
        new SceneManagerImpl(this.stage, Screens.PAUSE);
    }

    @Override
    public void openGameScene() {
        new SceneManagerImpl(this.stage, Screens.GAME);
    }

    @Override
    public void openSelectModeScene() {
        new SceneManagerImpl(this.stage, Screens.SELECTMODE);
    }

}
