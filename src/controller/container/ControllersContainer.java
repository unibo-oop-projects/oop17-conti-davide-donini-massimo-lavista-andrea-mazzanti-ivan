package controller.container;

import controller.Controller;

/**
 * 
 * Represents a container of the Game's Controllers.
 *
 */
public interface ControllersContainer {

    /**
     * Sets the game controller.
     * 
     * @param controller
     *            the game controller.
     */
    void setController(Controller controller);

    /**
     * Provides the instance of the game controller.
     * 
     * @return the instance of the game controller.
     */
    Controller getController();

}
