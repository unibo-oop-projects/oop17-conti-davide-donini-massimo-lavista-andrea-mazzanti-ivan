package model.entities;

import java.util.Collection;

/**
 * This interface is implemented by entity who can shoot.
 */
public interface Shooter {

    /**
     * @return new Bullet
     */
    Collection<Bullet> shoot();

    /**
     * Getter for the rate of fire.
     * @return fire rate
     * 
     */
    int getFireRate();

    /**
     * @return true if the entity can shoot, otherwise false.
     */
    boolean canShoot();

}
