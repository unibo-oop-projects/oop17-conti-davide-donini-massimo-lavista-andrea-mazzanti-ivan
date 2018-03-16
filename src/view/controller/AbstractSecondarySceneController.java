package view.controller;

import javafx.fxml.FXML;
import view.scenefactory.SceneFactoryImpl;

/**
 * 
 * Factories the shared methods of the secondary menu scenes.
 *
 */
public class AbstractSecondarySceneController implements SecondarySceneController {

    @Override
    @FXML
    public void backtoMenu() {
        SceneFactoryImpl.getSceneFactoryImpl().openMenuScene();
    }

}
