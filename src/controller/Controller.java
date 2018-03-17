package controller;

/**
 * Allows the game to run such as starting and stopping the game loop,
 * initializing model, handling inputs and closing the application.
 */
public interface Controller {

    /**
     * Stop the gameLoop.
     */
    void stopGameLoop();

    /**
     * Resume the gameLoop.
     */
    void startGameLoop();

    /**
     * Add the command at the commandList.
     */
    void notifyCommand();

    /**
     * Opens the main menu of the game.
     */
    void openMenu();

    /**
     * Initializes the Class for Rendering.
     */
    void initRender();

}
