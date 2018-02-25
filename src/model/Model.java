package model;

import java.util.List;

import model.entities.Spaceship;
import model.data.GameData;
import model.entities.Bullet;
import model.entities.Enemy;
import model.entities.PowerUp;

/**
 * Model of the application.
 */
public interface Model {

    /**
     * 
     * @return the spaceship
     */
    Spaceship getSpaceship();

    /**
     * 
     * @return the list of the enemies
     */
    List<Enemy> getEnemies();

    /**
     * 
     * @return the list of the bullets
     */
    List<Bullet> getBullets();

    /**
     * 
     * @return the list of the power up
     */
    List<PowerUp> getPowerUp();

    /**
     * 
     * @return the game data
     */
    GameData getGameData();

    /**
     * Initialize the logic of the application.
     */
    void init();

    /**
     * Process the input.
     * 
     * @param inputs
     *            a list of input given by the users
     */
    void processInput(List<Input> inputs);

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

}
