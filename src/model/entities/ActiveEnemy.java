package model.entities;

/**
 * 
 * Interface for enemies that can shoot.
 *
 */
public interface ActiveEnemy extends Shooter, Character {

    /**
     * 
     * @return the bullet's velocity.
     */
    Velocity getBulletVelocity();
}
