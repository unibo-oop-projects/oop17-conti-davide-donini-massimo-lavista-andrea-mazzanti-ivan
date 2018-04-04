package view.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import model.data.GameData;

/**
 * Implementation of the scene that appears after the end of the game.
 */
public class GameOverSceneControllerImpl extends AbstractSecondarySceneController implements GameOverSceneController {

    @FXML
    private Label score;

    @Override
    public final void setGameData(final GameData gameData) {
        System.out.println(gameData);
        this.score.setText(String.valueOf(gameData.getScore()));
    }

}
