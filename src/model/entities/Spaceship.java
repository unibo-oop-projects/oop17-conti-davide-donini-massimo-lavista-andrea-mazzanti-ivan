package model.entities;

/**
 * Represent the player.
 */

public interface Spaceship extends Character {

    /**
     * @param powerUp
     *          the power up that develop the spaceship.
     */
    void pickUpPowerUp(PowerUp powerUp);

}
