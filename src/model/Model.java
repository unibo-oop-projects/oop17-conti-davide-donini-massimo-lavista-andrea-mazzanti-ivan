package model;

import java.util.List;

import model.entities.ViewEntity;
import model.data.GameData;
import model.data.GlobalData;

/**
 * Model of the application.
 */
public interface Model {

    /**
     * 
     * @return the list of entities
     */
    List<ViewEntity> getEntities();

    /**
     * 
     * @return the game data
     */
    GameData getGameData();

    /**
     * 
     * @return the global data
     */
    GlobalData getGlobalData();

    /**
     * Initialize state of model to start the game.
     */
    void init();

    /**
     * Update the state of the application.
     * 
     * @param timeElapsed
     *            time elapsed from last update
     */
    void update(int timeElapsed);

    /**
     * 
     * @return true if game is over
     */
    boolean isGameOver();

    /**
     * Allow at the spaceship of shoot.
     */
    void spaceshipShoot();

    /**
     * set the velocity of the spaceship.
     * 
     * @param x
     *            velocity axis X
     * @param y
     *            velocity axis Y
     */
    void setSpaceshipVelocity(double x, double y);

    /**
     * Checks collisions between entities.
     */
    void checkEntitiesCollisions();

}
