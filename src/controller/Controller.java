package controller;

/**
 * Allows the game to run such as starting and stopping the game loop, initializing model,
 * handling inputs and closing the application.
 */
public interface Controller {

    /**
     * Stop the gameLoop.
     */
    void stopGameLoop();

    /**
     * Resume the gameLoop.
     */
    void resumeGameLoop();

    /**
     * Add the command at the commandList.
     */
    void notifyCommand();

    /**
     * Initializing the model e the view.
     */
    void initGame();

}
