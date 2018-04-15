package view.controller;

import model.data.GameData;

/**
 * Representation of the scene that appears after the end of the game.
 */
public interface GameOverSceneController {

    /**
     * Opens the Game mode Selection page.
     */
    void newGame();

    /**
     * 
     * @param gameData
     *            game data received
     */
    void setGameData(GameData gameData);

}
