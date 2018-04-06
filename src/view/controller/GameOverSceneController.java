package view.controller;

import model.data.GameData;

/**
 * Representation of the scene that appears after the end of the game.
 */
public interface GameOverSceneController extends SecondarySceneController {

    /**
     * Opens the Game mode Selection page.
     */
    void newGame();

    /**
     * 
     * @param gameData
     *            game data receive
     */
    void setGameData(GameData gameData);

}
