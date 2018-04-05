package model.entities;

import model.entities.powerup.PowerUpType;
import model.entities.properties.Direction;
import model.utilities.Pair;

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
    Pair<Direction, Direction> getDirection();

    /**
     * Set the direction of the spaceship on the X axis.
     * 
     * @param direction
     *            velocity axis X
     */
    void setDirectionX(Direction direction);

    /**
     * Set the direction of the spaceship on the Y axis.
     * 
     * @param direction
     *            velocity axis Y
     */
    void setDirectionY(Direction direction);

}
