package view.controller;

import javafx.fxml.FXML;
import view.scenefactory.SceneFactoryImpl;

/**
 * 
 * Implements the main menu of the game.
 *
 */
public class MenuControllerImpl extends AbstractSceneController implements MenuController {

    @Override
    @FXML
    public final void newGame() {
        this.getSceneFactory().openSelectModeScene();
    }

    @Override
    @FXML
    public final void openSettings() {
        this.getSceneFactory().openSettingsScene();
    }

    @Override
    @FXML
    public final void openAchievements() {
        this.getSceneFactory().openAchievementsScene();
    }

    @Override
    @FXML
    public final void openHighScores() {
        this.getSceneFactory().openHighScoresScene();
    }

    @Override
    @FXML
    public final void openManual() {
        this.getSceneFactory().openManualScene();
    }

    @Override
    @FXML
    public final void quitGame() {
        Runtime.getRuntime().exit(0);
    }

}
