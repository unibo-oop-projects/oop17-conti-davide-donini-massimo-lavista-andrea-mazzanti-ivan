package model.entities;

import java.util.Arrays;
import java.util.List;

import model.entities.properties.IsoscelesTriangle;
import model.entities.properties.Position;
import model.entities.properties.PositionImpl;
import model.entities.properties.Shape;
import model.entities.properties.Velocity;
import model.entities.properties.VelocityImpl;

/**
 * 
 * An enemy that can shoot.
 *
 */
public class ActiveEnemyImpl extends PassiveEnemy implements ActiveEnemy {

    /**
     * Enemy's bullet damage.
     */
    public static final int DAMAGE = 1;
    /**
     * Enemy's bullet height.
     */
    public static final double BULLET_HEIGHT = 1;
    /**
     * Enemy's bullet base.
     */
    public static final int BULLET_BASE = 1;
    private final int fireRate;

    /**
     * 
     * @param position
     *            initial enemy's position.
     * @param velocity
     *            initial enemy's velocity.
     * @param shape
     *            initial enemy's shape.
     * @param life
     *            initial enemy's life.
     * @param maxLife
     *            maximum life that the enemy can take on.
     * @param collisionDamage
     *            damage issued from the collision with other entity.
     * @param fireRate
     *            of the enemy.
     */
    public ActiveEnemyImpl(final Position position, final Velocity velocity, final Shape shape, final double life, final double maxLife,
            final double collisionDamage, final int fireRate) {
        super(position, velocity, shape, life, maxLife, collisionDamage);
        this.fireRate = fireRate;
    }

    /**
     * 
     * @param position
     *            initial entity's position.
     * @param velocity
     *            initial entity's velocity.
     * @param shape
     *            initial entity's shape.
     * @param life
     *            initial entity's life.
     * @param fireRate
     *            of the enemy.
     */
    public ActiveEnemyImpl(final Position position, final Velocity velocity, final Shape shape, 
            final double life, final int fireRate) {
        this(position, velocity, shape, life, life, 1, fireRate);
    }

    @Override
    public List<Bullet> shoot() {
        super.setCounterElapsed(0);
        return Arrays.asList(new BulletImpl(new PositionImpl(super.getPosition().getX(), 
                super.getPosition().getY()), this.getBulletVelocity(), 
                new IsoscelesTriangle(BULLET_HEIGHT, BULLET_BASE), DAMAGE, BulletType.ENEMY));
    }

    @Override
    public int getFireRate() {
        return this.fireRate;
    }

    @Override
    public boolean canShoot() {
        return super.getCounterElapsed() >= this.fireRate;
    }

    @Override
    public void updatePosition(final int time) {
        super.updatePosition(time);
        if (super.getCounterElapsed() < this.fireRate) {
            super.setCounterElapsed(super.getCounterElapsed() + time);
        }
    }

    @Override
    public Velocity getBulletVelocity() {
        return new VelocityImpl(super.getVelocity().getX() / 2, -1);
    }

}
