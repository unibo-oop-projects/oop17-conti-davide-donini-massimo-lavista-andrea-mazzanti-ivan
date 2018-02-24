package model.entities;

/**
 * Represent the player.
 */

public interface Spaceship extends Character, Shooter {

    /**
     * @param powerUp
     *          the power up that develop the spaceship.
     */
    void pickUpPowerUp(PowerUp powerUp);

    /**
     * @return true if the spaceship is shooting, false otherwise.
     */
    boolean getIsShooting();

    /**
     * 
     * @param isShooting
     *          to set
     */
    void setIsShooting(boolean isShooting);

}
