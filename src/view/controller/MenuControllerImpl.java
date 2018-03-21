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
        this.getView().getSceneFactory().openSelectModeScene();
    }

    @Override
    @FXML
    public final void openSettings() {
        this.getView().getSceneFactory().openSettingsScene();
    }

    @Override
    @FXML
    public final void openAchievements() {
        this.getView().getSceneFactory().openAchievementsScene();
    }

    @Override
    @FXML
    public final void openHighScores() {
        this.getView().getSceneFactory().openHighScoresScene();
    }

    @Override
    @FXML
    public final void openManual() {
        this.getView().getSceneFactory().openManualScene();
    }

    @Override
    @FXML
    public final void quitGame() {
        Runtime.getRuntime().exit(0);
    }

}
