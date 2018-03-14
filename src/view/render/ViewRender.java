package view.render;

import java.util.List;

import model.entities.ViewEntity;

/**
 * 
 * Provides the necessaries methods for rendering.
 *
 */
public interface ViewRender {

    /**
     * Renders the game entities and data.
     */
    void render();

    /**
     * 
     * @param stateModel
     *                  to set.
     */
    void setStateModel(List<ViewEntity> stateModel);

    /**
     * Check if the render is running.
     * @return true if the render is running, false otherwise.
     */
    boolean isRunning();

    /**
     * 
     * @param running
     *          to set.
     */
    void setRunning(boolean running);

}
