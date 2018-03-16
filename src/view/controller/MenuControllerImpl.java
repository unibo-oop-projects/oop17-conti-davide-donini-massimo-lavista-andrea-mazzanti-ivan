package view.controller;

import javafx.fxml.FXML;
import view.scenefactory.SceneFactoryImpl;

/**
 * 
 * Implements the main menu of the game.
 *
 */
public class MenuControllerImpl implements MenuController {

    @Override
    @FXML
    public void newGame() {
        SceneFactoryImpl.getSceneFactoryImpl().openSelectModeScene();
    }

    @Override
    @FXML
    public void openSettings() {
        SceneFactoryImpl.getSceneFactoryImpl().openSettingsScene();
    }

    @Override
    @FXML
    public void openAchievements() {
        SceneFactoryImpl.getSceneFactoryImpl().openAchievementsScene();
    }

    @Override
    @FXML
    public void openHighScores() {
        SceneFactoryImpl.getSceneFactoryImpl().openHighScoresScene();
    }

    @Override
    @FXML
    public void openManual() {
        SceneFactoryImpl.getSceneFactoryImpl().openManualScene();
    }

    @Override
    @FXML
    public void quitGame() {
        Runtime.getRuntime().exit(0);
    }

}
