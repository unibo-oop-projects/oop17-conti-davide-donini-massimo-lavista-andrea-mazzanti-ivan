package model.entities;

/**
 * This interface is implemented by entity who can shoot.
 */
public interface Shooter {

    /**
     * @return new Bullet
     */
    Bullet shoot();

    /**
     * Getter for the rate of fire.
     * @return fire rate
     * 
     */
    double getFireRate();

}
