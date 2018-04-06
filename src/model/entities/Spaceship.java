package model.entities;

import model.entities.properties.DirectionX;
import model.entities.properties.DirectionY;

import org.apache.commons.lang3.tuple.Pair;

import model.entities.powerup.PowerUpType;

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

    /**
     * 
     * @param shoot
     *          indicates if the spaceship can shoot.
     */
    void setIsShooting(boolean shoot);

    /**
     * 
     * @return true if the spaceship is shooting, false otherwise.
     */
    boolean isShooting();

    /**
     * 
     * @return the direction.
     */
    Pair<DirectionX, DirectionY> getDirection();

    /**
     * Set the direction of the spaceship on the X axis.
     * 
     * @param direction
     *            velocity axis X
     */
    void setDirectionX(DirectionX direction);

    /**
     * Set the direction of the spaceship on the Y axis.
     * 
     * @param direction
     *            velocity axis Y
     */
    void setDirectionY(DirectionY direction);

}
