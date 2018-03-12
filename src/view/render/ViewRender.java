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

}
