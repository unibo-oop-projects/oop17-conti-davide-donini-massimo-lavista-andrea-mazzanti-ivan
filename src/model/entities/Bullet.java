package model.entities;

/**
 * 
 * Represent the bullet.
 *
 */
public interface Bullet {

    /**
     * @return the damage of the bullet.
     */
    double getDamage();

    /**
     * @param damage
     *          the new damage of the bullet.
     */
    void setDamage(double damage);

    /**
     * @return the type of the bullet.
     */
    BulletType getBulletType();
}
