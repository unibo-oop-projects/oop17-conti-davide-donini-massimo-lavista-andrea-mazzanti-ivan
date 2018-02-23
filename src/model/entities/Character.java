package model.entities;

/**
 * Represent the player and enemy characters.
 * 
 *
 */

public interface Character extends Living {

    /**
     * 
     * @return the damage issued from the collision with other entity.
     */

    double getCollisionDamage();

    /**
     * @return the sum of the elapsed.
     */
    double getCounterElapsed();

    /**
     * Reset the variable 'counterElapsed'.
     */
    void resetCounterElapsed();

}
