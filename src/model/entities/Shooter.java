package model.entities;

/**
 * This interface is implemented by entity who can shoot.
 */
public interface Shooter {

    /**
     * Method that create a bullet.
     * 
     */
    void shoot();

    /**
     * Getter for the rate of fire.
     * @return fire rate
     * 
     */
    double getFireRate();

    /**
     * Getter for the type of bullet.
     * @return bullet type
     * 
     */
    BulletType getBulletType();

    /**
     * Getter for the bullet.
     * @return bullet type
     */
    Bullet getBullet();
}
