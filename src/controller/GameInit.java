package controller;

/**
 * 
 * Provides methods to initialize the Game.
 *
 */
public class GameInit {

    /**
     * 
     * The main of the application.
     * 
     * @param args
     *            arguments.
     */
    public static void main(final String[] args) {
        final ViewInit viewinit = new ViewInitImpl();
        viewinit.viewLauncher();
    }

}
