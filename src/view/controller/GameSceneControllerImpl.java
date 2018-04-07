package view.controller;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import model.data.GameData;
import view.utilities.DataConversions;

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

    @FXML
    private Label life, attack, rateOfFire, shield, kills, score, time;

    @Override
    public Canvas getCanvas() {
        return this.canvas;
    }

    @Override
    public void setGameData(final GameData gameData) {
        this.life.setText(String.valueOf(gameData.getLife()));
        this.attack.setText(String.valueOf(gameData.getNumDamagePowerUp()));
        this.rateOfFire.setText(String.valueOf(gameData.getNumRateOfFirePowerUp()));
        this.shield.setText(gameData.isDefensePowerUpActive() ? "active" : "inactive");
        this.kills.setText(String.valueOf(gameData.getNumDeadEemies()));
        this.score.setText(String.valueOf(gameData.getScore()));
        this.time.setText(DataConversions.getTimeFromMilliseconds(gameData.getTimer()));
    }

}
