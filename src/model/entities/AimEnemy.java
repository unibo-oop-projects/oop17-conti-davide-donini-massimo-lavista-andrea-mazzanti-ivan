package model.entities;

import model.entities.properties.Position;
import model.entities.properties.Shape;
import model.entities.properties.Velocity;

/**
 * 
 * An enemy that shoot towards the spaceship.
 *
 */
public class AimEnemy extends ActiveEnemyImpl {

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
     * @param spaceship
     *            that the enemy will try to destroy.
     */
    public AimEnemy(final Position position, final Velocity velocity, final Shape shape, 
            final double life, final int fireRate, final Spaceship spaceship) {
        this(position, velocity, shape, life, life, 1, fireRate, spaceship);
    }

    @Override
    public Velocity getBulletVelocity() {
        return this.spaceship.getPosition().sub(super.getPosition());
    }

}
