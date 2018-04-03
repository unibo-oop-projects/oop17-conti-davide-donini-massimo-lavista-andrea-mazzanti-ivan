package controller;

import controller.input.CommandPressure;
import controller.input.CommandType;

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
     * Resume the game.
     */
    void resumeGame();

    /**
     * Add the command at the commandList.
     * 
     * @param commandType
     *            the type of the command.
     * @param pressure
     *            to determine the pressure of the key.
     */
    void notifyCommand(CommandType commandType, CommandPressure pressure);

}
