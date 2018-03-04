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
        SceneFactoryImpl.getClasse().openSelectModeScene();
    }

    @Override
    @FXML
    public void openSettings() {
        SceneFactoryImpl.getClasse().openSettingsScene();
    }

    @Override
    @FXML
    public void openAchievements() {
        SceneFactoryImpl.getClasse().openAchievementsScene();
    }

    @Override
    @FXML
    public void openHighScores() {
        SceneFactoryImpl.getClasse().openHighScoresScene();
    }

    @Override
    @FXML
    public void openManual() {
        SceneFactoryImpl.getClasse().openManualScene();
    }

    @Override
    @FXML
    public void quitGame() {
        Runtime.getRuntime().exit(0);
    }

}
