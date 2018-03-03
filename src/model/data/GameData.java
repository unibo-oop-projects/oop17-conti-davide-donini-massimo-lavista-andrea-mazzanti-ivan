package model.data;

/**
 * Represent the information of the current game.
 */
public interface GameData {

    /**
     * 
     * @return the life of the spaceship
     */
    double getLives();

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
     * @return the time (in ms) elapsed from the start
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
    int getNumAttackPowerUp();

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
     * @return true if spaceship has got defense power up
     */
    boolean isDefensePowerUpActive();

    /**
     * 
     * @param life
     *            set spaceship's life
     * @param byPowerUp is true if lives changing is due to a power up
     */
    void setLife(double life, boolean byPowerUp);

    /**
     * 
     * @param score
     *            add score
     */
    void addScore(int score);

    /**
     * Increase 1 to the number of enemies dead.
     */
    void increaseNumDeadEemies();

    /**
     * 
     * @param time
     *            add time (in ms)
     */
    void addTime(int time);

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
     * Defense power up is active.
     */
    void turnOnDefensePowerUp();

    /**
     * Defense power up isn't active.
     */
    void turnOffDefensePowerUp();

    /**
     * 
     * @return an unmodifiable view of this game data. Attempts to modify the
     *         returned power up result in an UnsupportedOperationException.
     */
    GameData unmodifiableGameData();

}
