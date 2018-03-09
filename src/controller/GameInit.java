package controller;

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
        new ViewInitImpl().viewLauncher();
    }

}
