package model.data;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import model.utilities.Pair;

/**
 * Represent the information of all games played, including high scores.
 */
public interface GlobalData {

    /**
     * 
     * @return a pair: the number of games played and the relative achievements
     */
    Pair<Integer, Collection<Integer>> getGamesPlayed();

    /**
     * 
     * @return a pair: the number of dead enemies and the relative achievements
     */
    Pair<Integer, Collection<Integer>> getDeadEnemies();

    /**
     * 
     * @return a pair: the number of power ups taken and the relative achievements
     */
    Pair<Integer, Collection<Integer>> getLifePowerUp();

    /**
     * 
     * @return a pair: the number of attack power ups taken and the relative
     *         achievements
     */
    Pair<Integer, Collection<Integer>> getAttackPowerUp();

    /**
     * 
     * @return a pair: the number of rate of fire power ups taken and the relative
     *         achievements
     */
    Pair<Integer, Collection<Integer>> getRateOfFirePowerUp();

    /**
     * 
     * @return a pair: the number of defense power ups taken and the relative
     *         achievements
     */
    Pair<Integer, Collection<Integer>> getDefensePowerUp();

    /**
     * 
     * @return a pair: the time played and the relative achievements
     */
    Pair<Integer, Collection<Integer>> getTimePlayed();

    /**
     * 
     * @return a collection that contains high scores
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

    /**
     * 
     * @return an unmodifiable view of this global data. Attempts to modify the
     *         returned power up result in an UnsupportedOperationException.
     */
    GlobalData unmodifiableGlobalData();

}
