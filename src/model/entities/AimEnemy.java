package model.entities;

import java.util.Arrays;
import java.util.Collection;

/**
 * 
 * An enemy that shoot towards the spaceship.
 *
 */
public class AimEnemy extends ActiveEnemy {

    private final Spaceship spaceship;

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
     * @param spaceship
     *            that the enemy will try to destroy.
     */
    public AimEnemy(final Position position, final Velocity velocity, final Shape shape, final double life, final double maxLife,
            final double collisionDamage, final int fireRate, final Spaceship spaceship) {
        super(position, velocity, shape, life, maxLife, collisionDamage, fireRate);
        this.spaceship = spaceship;
    }

    @Override
    public Collection<Bullet> shoot() {
        super.setCounterElapsed(0);
        return Arrays.asList(new BulletImpl(new PositionImpl(super.getPosition().getX(), 
                super.getPosition().getY()), this.spaceship.getPosition().sub(super.getPosition()), 
                new IsoscelesTriangle(ActiveEnemy.BULLET_HEIGHT, ActiveEnemy.BULLET_BASE), ActiveEnemy.DAMAGE, BulletType.ENEMY));
    }

}
