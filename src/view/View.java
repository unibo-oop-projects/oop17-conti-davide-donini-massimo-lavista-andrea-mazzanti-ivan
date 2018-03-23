package view;

import java.util.List;
import java.util.Map;

import controller.Controller;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import model.entities.ViewEntity;
import view.controller.GameSceneController;
import view.scenefactory.SceneFactory;

/**
 * 
 * Represents the View initializer.
 *
 */
public interface View {

    /**
     * @param controller
     *            app's controller
     */
    void setController(Controller controller);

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
     * @param gameSceneController
     *            javaFX controller of game scene
     */
    void startGame(GameSceneController gameSceneController);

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
