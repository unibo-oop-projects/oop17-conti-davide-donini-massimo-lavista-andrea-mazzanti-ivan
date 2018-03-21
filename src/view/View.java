package view;

import view.scenefactory.SceneFactory;

/**
 * 
 * Represents the View initializer.
 *
 */
public interface View {

    /**
     * Launches the game view.
     */
    void viewLauncher();

    /**
     * 
     * @return the factory used to change page into view
     */
    SceneFactory getSceneFactory();

}
