package view.controller;

import java.util.Random;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import model.data.GameData;

/**
 * 
 * Implements the game scene.
 *
 */
public final class GameSceneControllerImpl extends AbstractSecondarySceneController implements GameSceneController {

    private static final int MILLISECONDS_IN_SECOND = 1000;
    private static final int SECOND_IN_MINUTE = 60;
    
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
        this.life.setText(String.valueOf(gameData.getLives()));
        this.attack.setText(String.valueOf(gameData.getNumAttackPowerUp()));
        this.rateOfFire.setText(String.valueOf(gameData.getNumRateOfFirePowerUp()));
        this.shield.setText(gameData.isDefensePowerUpActive() ? "active" : "inactive");
        this.kills.setText(String.valueOf(gameData.getNumDeadEemies()));
        this.score.setText(String.valueOf(gameData.getScore()));
        final int timer = gameData.getTimer();
        final int m = timer / (MILLISECONDS_IN_SECOND * SECOND_IN_MINUTE);
        final int s = (timer / MILLISECONDS_IN_SECOND) % SECOND_IN_MINUTE;
        final int ms = timer % MILLISECONDS_IN_SECOND;
        this.time.setText(String.format("%d", m) 
                + ":" + String.format("%02d", s) 
                + ":" + String.format("%03d", ms));
    }

}
