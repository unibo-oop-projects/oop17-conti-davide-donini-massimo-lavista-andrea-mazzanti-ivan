package view;

import java.util.List;

import model.data.GameData;
import model.data.GlobalData;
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
     * Launches the game view.
     */
    void viewLauncher();

    /**
     * 
     * @param gameSceneController
     *            javaFX controller of game scene
     */
    void startGame(GameSceneController gameSceneController);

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
     * @param gameEntities
     *            games entities
     * 
     * @param gameData
     *            game data
     */
    void setStateGame(List<ViewEntity> gameEntities, GameData gameData);

    /**
     * 
     * @param globalData
     *            globalData to set
     */
    void setGlobalData(GlobalData globalData);

    /**
     * 
     * @return the factory used to change page into view
     */
    SceneFactory getSceneFactory();

    /**
     * 
     * @return the global data (statistics, achievements, high scores)
     */
    GlobalData getGlobalData();

}
