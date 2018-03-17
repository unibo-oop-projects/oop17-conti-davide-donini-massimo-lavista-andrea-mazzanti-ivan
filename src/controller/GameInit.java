package controller;

import controller.container.ControllersContainerImpl;

/**
 * 
 * Provides methods to initialize the Game.
 *
 */
public final class GameInit {

    private GameInit() {
    }

    /**
     * 
     * The main of the application.
     * 
     * @param args
     *            arguments.
     */
    public static void main(final String[] args) {
        ControllersContainerImpl.getControllersContainerImpl().setController(new ControllerImpl());
    }

}
