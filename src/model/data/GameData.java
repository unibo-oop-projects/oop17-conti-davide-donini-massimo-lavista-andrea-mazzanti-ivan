package model.data;

import java.time.Duration;
import java.time.temporal.Temporal;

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
    int getNumEnemiesDied();

    /**
     * 
     * @return the time elapsed from the start
     */
    Duration getTimer();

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
     * @return true if spaceship has got defense power up
     */
    boolean isDefensePowerUpActive();

    /**
     * 
     * @param life
     *            set spaceship's life
     */
    void updateLife(double life);

    /**
     * 
     * @param score
     *            add score
     */
    void addScore(int score);

    /**
     * Increase 1 to the number of enemies dead.
     */
    void increaseNumEnemiesDead();

    /**
     * 
     * @param timer
     *            update the timer of the game
     */
    void addTime(Temporal timer);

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
     * @throws CloneNotSupportedException
     */
    GameData unmodifiableGameData();

}
