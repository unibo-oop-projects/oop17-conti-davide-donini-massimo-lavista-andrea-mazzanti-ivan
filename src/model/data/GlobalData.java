package model.data;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;


/**
 * Represent the information of all games played, including high scores.
 */
public interface GlobalData extends Serializable {

    /**
     * 
     * @return the number of games played
     */
    int getGamesPlayed();

    /**
     * 
     * @return the number of dead enemies
     */
    int getDeadEnemies();

    /**
     * 
     * @return the number of life power ups taken
     */
    int getLifePowerUp();

    /**
     * 
     * @return the number of attack power ups taken
     */
    int getAttackPowerUp();

    /**
     * 
     * @return the number of rate of fire power ups taken
     */
    int getRateOfFirePowerUp();

    /**
     * 
     * @return the number of defense power ups taken
     */
    int getDefensePowerUp();

    /**
     * 
     * @return the time played
     */
    int getTimePlayed();

    /**
     * 
     * @return an unmodifiable list that contains achievements
     */
    List<Achievement> getAchievements();

    /**
     * 
     * @return an unmodifiable list that contains high scores
     */
    List<HighScore> getHighScores();

    /**
     * 
     * @param score
     *            game's score
     * @return true if this score will be in the high scores
     */
    boolean isHighscore(int score);

    /**
     * 
     * @param gameData
     *            game data necessary to update the global data
     * @param name
     *            the player's name only if he does a new high score
     */
    void addGameData(GameData gameData, Optional<String> name);

}
