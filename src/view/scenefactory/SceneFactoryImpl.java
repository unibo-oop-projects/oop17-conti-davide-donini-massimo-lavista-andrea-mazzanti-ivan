package view.scenefactory;

import javafx.stage.Stage;
import view.View;
import view.scenemanager.SceneManagerImpl;
import view.utilities.Screens;

/**
 * 
 * Implements a factory of the game scenes.
 *
 */
public final class SceneFactoryImpl implements SceneFactory {

    private Stage stage;
    private final View view;

    /**
     * 
     * @param view
     *            reference to the object that contains the entire view
     */
    public SceneFactoryImpl(final View view) {
        this.view = view;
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
        openNewPage(Screens.MENU);
    }

    @Override
    public void openSettingsScene() {
        openNewPage(Screens.SETTINGS);
    }

    @Override
    public void openAchievementsScene() {
        openNewPage(Screens.ACHIEVEMENTS);
    }

    @Override
    public void openHighScoresScene() {
        openNewPage(Screens.HIGH_SCORES);
    }

    @Override
    public void openManualScene() {
        openNewPage(Screens.MANUAL);
    }

    @Override
    public void openPauseScene() {
        openNewPage(Screens.PAUSE);
    }

    @Override
    public void openGameScene() {
        openNewPage(Screens.GAME);
    }

    @Override
    public void openSelectModeScene() {
        openNewPage(Screens.SELECTMODE);
    }

    @Override
    public void openGameOverScene() {
        openNewPage(Screens.GAME_OVER);
    }

    private void openNewPage(final Screens screen) {
        new SceneManagerImpl(view, this.stage, screen);
    }

}
