package view.controller;

import javafx.fxml.FXML;

/**
 * 
 * Implements the methods to launch the game in different modes.
 *
 */
public final class SelectModeSceneControllerImpl extends AbstractSecondarySceneController
        implements SelectModeSceneController {

    @FXML
    private void storyMode() {
        this.getSceneFactory().openGameScene();
    }

    @FXML
    private void survivalMode() {
        this.getSceneFactory().openGameScene();
    }

}
