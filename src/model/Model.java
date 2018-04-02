package model;

import java.util.List;
import java.util.Optional;

import model.entities.ViewEntity;
import model.data.Achievement;
import model.data.GameData;
import model.data.HighScore;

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
     * @return a collection that contains high scores
     */
    List<Achievement> getAchievements();

    /**
     * 
     * @return a collection that contains high scores
     */
    List<HighScore> getHighScores();

    /**
     * Initialize state of model to start the game.
     */
    void initGame();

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
     * 
     * @return true if the player's score is a new high scores
     */
    boolean isHighscore();

    /**
     * End the game, update global data and delete entities.
     * 
     * @param name
     *            player's name
     */
    void endGame(Optional<String> name);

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

}
