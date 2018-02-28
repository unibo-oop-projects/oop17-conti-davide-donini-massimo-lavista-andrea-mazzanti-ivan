package model.data;

import java.time.Duration;
import java.time.temporal.Temporal;

/**
 * This class is a wrapper of a game data. The power up can be read, but not
 * modified.
 */
public class UnmodifiableGameData implements GameData {

    private final GameData gameData;

    /**
     * 
     * @param gameData
     *            game data to wrap into this class
     */
    public UnmodifiableGameData(final GameData gameData) {
        this.gameData = gameData;
    }

    @Override
    public final double getLife() {
        return this.gameData.getLife();
    }

    @Override
    public final int getScore() {
        return this.gameData.getScore();
    }

    @Override
    public final int getNumEnemiesDied() {
        return this.gameData.getNumEnemiesDied();
    }

    @Override
    public final Duration getTimer() {
        return this.gameData.getTimer();
    }

    @Override
    public final int getNumAttackPowerUp() {
        return this.gameData.getNumAttackPowerUp();
    }

    @Override
    public final int getNumRateOfFirePowerUp() {
        return this.gameData.getNumAttackPowerUp();
    }

    @Override
    public final boolean isDefensePowerUpActive() {
        return this.gameData.isDefensePowerUpActive();
    }

    /**
     * UnomodifiableGameData doesn't support setPosition operation.
     * 
     * @param life
     *            ignored
     */
    public void updateLife(final double life) {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support setPosition operation.
     * 
     * @param score
     *            ignored
     */
    public void addScore(final int score) {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support setPosition operation.
     * 
     */
    public void increaseNumEnemiesDead() {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support setPosition operation.
     * 
     * @param timer
     *            ignored
     */
    public void addTime(final Temporal timer) {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support setPosition operation.
     * 
     */
    public void increaseNumAttackPowerUp() {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support setPosition operation.
     * 
     */
    public void increaseNumRateOfFirePowerUp() {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support setPosition operation.
     * 
     */
    public void turnOnDefensePowerUp() {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support setPosition operation.
     * 
     */
    public void turnOffDefensePowerUp() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final GameData unmodifiableGameData() {
        return this;
    }

}
