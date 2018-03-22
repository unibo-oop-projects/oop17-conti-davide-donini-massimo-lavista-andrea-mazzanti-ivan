package controller;

/**
 * Allows the game to run such as starting and stopping the game loop,
 * initializing model, handling inputs and closing the application.
 */
public interface Controller {

    /**
     * Start or resume the game.
     */
    void startGame();

    /**
     * Stop the game.
     */
    void stopGame();

    /**
     * Add the command at the commandList.
     */
    void notifyCommand();

}
