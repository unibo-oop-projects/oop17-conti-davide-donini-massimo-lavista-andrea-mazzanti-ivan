package model.data;

import java.time.Duration;
import java.time.temporal.Temporal;

/**
 * This class is a wrapper of a game data. The power up can be read, but not
 * modified.
 */
public class UnmodifiableGameData implements GameData {

    private final GameData gameData;

    public UnmodifiableGameData(GameData gameData) {
        this.gameData = gameData;
    }

    @Override
    public int getLife() {
        return this.gameData.getLife();
    }

    @Override
    public int getScore() {
        return this.gameData.getScore();
    }

    @Override
    public int getNumEnemiesDied() {
        return this.gameData.getNumEnemiesDied();
    }

    @Override
    public Duration getTimer() {
        return this.gameData.getTimer();
    }

    @Override
    public int getNumAttackPowerUp() {
        return this.gameData.getNumAttackPowerUp();
    }

    @Override
    public int getNumRateOfFirePowerUp() {
        return this.gameData.getNumAttackPowerUp();
    }

    @Override
    public void updateLife(final int life) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void addScore(final int score) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void increaseNumEnemiesDead() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void addTime(final Temporal timer) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void increaseNumAttackPowerUp() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void increaseNumRateOfFirePowerUp() {
        throw new UnsupportedOperationException();
    }

    @Override
    public GameData unmodifiableGameData() {
        return this;
    }

}
