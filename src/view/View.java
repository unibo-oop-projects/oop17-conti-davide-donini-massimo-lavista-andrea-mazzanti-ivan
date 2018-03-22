package view;

import java.util.List;

import model.entities.ViewEntity;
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
     * Start thread that renders view.
     */
    void startViewRender();

    /**
     * Stop thread that renders view.
     */
    void stopViewRender();

    /**
     * 
     * @param stateModel
     *            to set.
     */
    void setStateModel(List<ViewEntity> stateModel);

    /**
     * 
     * @return the factory used to change page into view
     */
    SceneFactory getSceneFactory();

}
