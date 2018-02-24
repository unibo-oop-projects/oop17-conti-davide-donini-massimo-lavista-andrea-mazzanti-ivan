package model.entities;

/**
 * Represent the player.
 */

public interface Spaceship extends Character, Shooter {

    /**
     * @param powerUp
     *          the power up that develop the spaceship.
     */
    void pickUpPowerUp(PowerUpType powerUp);

    /**
     * @return true if the spaceship is shooting, false otherwise.
     */
    boolean isShooting();

    /**
     * 
     * @param isShooting
     *          to set
     */
    void setIsShooting(boolean isShooting);

}
