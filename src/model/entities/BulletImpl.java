package model.entities;

import model.entities.properties.Position;
import model.entities.properties.Shape;
import model.entities.properties.Velocity;
import view.utilities.EntityType;

/**
 * Represent the bullet of the entity shoot.
 */
public final class BulletImpl extends AbstractEntity implements Bullet {

    private final double damage;
    private final BulletType bulletType;

    /**
     * The constructor of the class BulletImpl.
     * 
     * @param position
     *            initial entity's position.
     * @param velocity
     *            initial entity's velocity.
     * @param shape
     *            initial entity's shape.
     * @param damage
     *          the damage of the bullet.
     * @param bulletType
     *          the type of the bullet.
     */
    public BulletImpl(final Position position, final Velocity velocity, final Shape shape, final double damage, 
            final BulletType bulletType) {
        super(position, velocity, shape);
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
    public ViewEntity getEntityForView() {
        return new ViewEntityImpl(this.getPosition(), this.getShape(), EntityType.BULLET);
    }

}
