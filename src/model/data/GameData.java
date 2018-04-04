package model.data;

/**
 * Represent the information of the current game.
 */
public interface GameData {

    /**
     * 
     * @return the life of the spaceship
     */
    double getLife();

    /**
     * 
     * @return the score of the spaceship
     */
    int getScore();

    /**
     * 
     * @return the number of enemies died
     */
    int getNumDeadEemies();

    /**
     * 
     * @return the time (in milliseconds) elapsed from the start
     */
    int getTimer();

    /**
     * 
     * @return the number of life power up taken
     */
    int getNumLifePowerUp();

    /**
     * 
     * @return the number of attack power up taken
     */
    int getNumDamagePowerUp();

    /**
     * 
     * @return the number of rate of fire power up taken
     */
    int getNumRateOfFirePowerUp();

    /**
     * 
     * @return the number of defense power up taken
     */
    int getNumDefensePowerUp();

    /**
     * 
     * @return true if the defense power up is actine on spaceship
     */
    boolean isDefensePowerUpActive();

    /**
     * 
     * @param life
     *            spaceship's life
     */
    void setLife(double life);

    /**
     * 
     * @param score
     *            score
     */
    void addScore(int score);

    /**
     * Increase 1 to the number of enemies dead.
     */
    void increaseNumDeadEemies();

    /**
     * 
     * @param timeElapsed
     *            time elapsed (in milliseconds)
     */
    void addTime(int timeElapsed);

    /**
     * Increase 1 to the number of life power up taken.
     */
    void increaseLifePowerUp();

    /**
     * Increase 1 to the number of attack power up taken.
     */
    void increaseNumAttackPowerUp();

    /**
     * 
     * Increase 1 to the number of rate of fire power up taken.
     */
    void increaseNumRateOfFirePowerUp();

    /**
     * Active defense power up.
     */
    void turnOnDefensePowerUp();

    /**
     * Deactivate defense power up.
     */
    void turnOffDefensePowerUp();

    /**
     * 
     * @return an unmodifiable view of this game data. Attempts to modify the
     *         returned power up result in an UnsupportedOperationException.
     */
    GameData unmodifiableGameData();

}
