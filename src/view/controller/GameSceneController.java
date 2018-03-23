package view.controller;

import javafx.scene.canvas.Canvas;
import model.data.GameData;

/**
 * 
 * Represents the game scene controller.
 *
 */
public interface GameSceneController {

    /**
     * 
     * @return canvas.
     */
    Canvas getCanvas();

    /**
     * 
     * @param gameData
     *            game data to display into labels
     */
    void setGameData(GameData gameData);

}
