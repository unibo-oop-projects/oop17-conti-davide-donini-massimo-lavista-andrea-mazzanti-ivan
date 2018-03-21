package view.controller;

import javafx.fxml.FXML;

/**
 * 
 * Factories the shared methods of the secondary menu scenes.
 *
 */
public class AbstractSecondarySceneController extends AbstractSceneController implements SecondarySceneController {

    @Override
    @FXML
    public final void backtoMenu() {
        super.getView().getSceneFactory().openMenuScene();
    }

}
