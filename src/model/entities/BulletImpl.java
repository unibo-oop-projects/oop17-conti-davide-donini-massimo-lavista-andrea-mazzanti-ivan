package model.entities;

/**
 * Represent the bullet of the entity shoot.
 */
public class BulletImpl implements Bullet {

    private double damage;
    private final BulletType bulletType;

    /**
     * The constructor of the class BulletImpl.
     * @param damage
     *          the damage of the bullet.
     * @param bulletType
     *          the type of the bullet.
     */
    public BulletImpl(final double damage, final BulletType bulletType) {
        this.damage = damage;
        this.bulletType = bulletType;
    }

    @Override
    public double getDamage() {
        return this.damage;
    }

    @Override
    public BulletType getBulletType() {
        return this.bulletType;
    }

    @Override
    public void setDamage(final double damage) {
        this.damage = damage;
    }

}
