package view.controller;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.GridPane;
import model.data.GameData;

/**
 * 
 * Implements the game scene.
 *
 */
public final class GameSceneControllerImpl extends AbstractSecondarySceneController implements GameSceneController {

    @FXML
    private Canvas canvas;

    @FXML
    private GridPane gridpane;

    @Override
    public Canvas getCanvas() {
        return this.canvas;
    }

    @Override
    public void setGameData(final GameData gameData) {
     // TODO Auto-generated method stub
        System.out.println(gameData);
    }

}
