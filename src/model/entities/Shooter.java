package model.entities;

import java.util.Optional;

/**
 * This interface is implemented by entity who can shoot.
 */
public interface Shooter {

    /**
     * @return new Bullet
     */
    Optional<Bullet> shoot();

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
