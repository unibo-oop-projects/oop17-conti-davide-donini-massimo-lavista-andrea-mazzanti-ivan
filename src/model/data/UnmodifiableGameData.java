package model.data;

/**
 * This class is a wrapper of a game data. Game data can be read, but not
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
    public final int getNumDeadEemies() {
        return this.gameData.getNumDeadEemies();
    }

    @Override
    public final int getTimer() {
        return this.gameData.getTimer();
    }

    @Override
    public final int getNumLifePowerUp() {
        return this.gameData.getNumLifePowerUp();
    }

    @Override
    public final int getNumDamagePowerUp() {
        return this.gameData.getNumDamagePowerUp();
    }

    @Override
    public final int getNumRateOfFirePowerUp() {
        return this.gameData.getNumRateOfFirePowerUp();
    }

    @Override
    public final int getNumDefensePowerUp() {
        return this.gameData.getNumDefensePowerUp();
    }

    @Override
    public final boolean isDefensePowerUpActive() {
        return this.gameData.isDefensePowerUpActive();
    }

    /**
     * UnomodifiableGameData doesn't support set operation.
     * 
     * @param life
     *            ignored
     */
    public void setLife(final double life) {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support set operation.
     * 
     * @param score
     *            ignored
     */
    public void addScore(final int score) {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support set operation.
     * 
     */
    public void increaseNumDeadEemies() {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support set operation.
     * 
     * @param timeElapsed
     *            ignored
     */
    public void addTime(final int timeElapsed) {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support set operation.
     * 
     */
    @Override
    public void increaseLifePowerUp() {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support set operation.
     *
     */
    public void increaseNumAttackPowerUp() {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support set operation.
     * 
     */
    public void increaseNumRateOfFirePowerUp() {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support set operation.
     * 
     */
    public void turnOnDefensePowerUp() {
        throw new UnsupportedOperationException();
    }

    /**
     * UnomodifiableGameData doesn't support set operation.
     * 
     */
    public void turnOffDefensePowerUp() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final GameData unmodifiableGameData() {
        return this;
    }

    @Override
    public final String toString() {
        return "UnmodifiableGameData [gameData=" + gameData + "]";
    }

}
