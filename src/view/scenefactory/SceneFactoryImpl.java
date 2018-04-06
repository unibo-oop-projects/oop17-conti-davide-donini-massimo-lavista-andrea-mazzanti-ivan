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
        this.openNewPage(Screens.MENU);
    }

    @Override
    public void openSettingsScene() {
        this.openNewPage(Screens.SETTINGS);
    }

    @Override
    public void openAchievementsScene() {
        this.openNewPage(Screens.ACHIEVEMENTS);
    }

    @Override
    public void openHighScoresScene() {
        this.openNewPage(Screens.HIGH_SCORES);
    }

    @Override
    public void openManualScene() {
        this.openNewPage(Screens.MANUAL);
    }

    @Override
    public void openPauseScene() {
        this.openNewPage(Screens.PAUSE);
    }

    @Override
    public void openGameScene() {
        this.openNewPage(Screens.GAME);
    }

    @Override
    public void openSelectModeScene() {
        this.openNewPage(Screens.SELECTMODE);
    }

    @Override
    public void openGameOverScene() {
        this.openNewPage(Screens.GAME_OVER);
    }

    private void openNewPage(final Screens screen) {
        new SceneManagerImpl(view, this.stage, screen);
    }

}
