package model.data;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import model.utilities.Pair;

/**
 * This class is a wrapper of a global data. Global data can be read, but not
 * modified.
 */
public class UnmodifiableGlobalData implements GlobalData {

    private final GlobalData globalData;

    /**
     * 
     * @param globalData
     *            game data to wrap into this class
     */
    public UnmodifiableGlobalData(final GlobalData globalData) {
        this.globalData = globalData;
    }

    @Override
    public final Pair<Integer, Collection<Integer>> getGamesPlayed() {
        return this.globalData.getGamesPlayed();
    }

    @Override
    public final Pair<Integer, Collection<Integer>> getDeadEnemies() {
        return this.globalData.getDeadEnemies();
    }

    @Override
    public final Pair<Integer, Collection<Integer>> getLifePowerUp() {
        return this.globalData.getLifePowerUp();
    }

    @Override
    public final Pair<Integer, Collection<Integer>> getAttackPowerUp() {
        return this.globalData.getAttackPowerUp();
    }

    @Override
    public final Pair<Integer, Collection<Integer>> getRateOfFirePowerUp() {
        return this.globalData.getRateOfFirePowerUp();
    }

    @Override
    public final Pair<Integer, Collection<Integer>> getDefensePowerUp() {
        return this.globalData.getDefensePowerUp();
    }

    @Override
    public final Pair<Integer, Collection<Integer>> getTimePlayed() {
        return this.globalData.getTimePlayed();
    }

    @Override
    public final List<HighScore> getHighScores() {
        return this.globalData.getHighScores();
    }

    @Override
    public final boolean isHighscore(final int score) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void addGameData(final GameData gameData, final Optional<String> name) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final GlobalData unmodifiableGlobalData() {
        return this;
    }

    @Override
    public final String toString() {
        return "UnmodifiableGlobalData [globalData=" + globalData + "]";
    }

}
