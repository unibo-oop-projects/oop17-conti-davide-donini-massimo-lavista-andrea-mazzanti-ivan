package controller;

import controller.input.CommandPressure;
import controller.input.CommandType;

/**
 * Allows the game to run such as starting and stopping the game loop,
 * initializing model, handling inputs and closing the application.
 */
public interface Controller {

    /**
     * Initialize game's model.
     */
    void initGame();

    /**
     * Start game loop that update model and give to view data.
     */
    void startGame();

    /**
     * Stop the game.
     */
    void stopGame();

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
