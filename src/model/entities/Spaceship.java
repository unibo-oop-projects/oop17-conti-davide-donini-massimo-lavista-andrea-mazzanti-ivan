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
     * 
     * @return true if the shield is active, otherwise false.
     */
    boolean isActiveShield();

}
