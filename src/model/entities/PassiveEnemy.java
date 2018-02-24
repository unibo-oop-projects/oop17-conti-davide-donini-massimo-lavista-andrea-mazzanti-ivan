package model.entities;

import java.util.Optional;
import java.util.Random;

/**
 * 
 * Class which represents a passive enemy (that doesn't shoot).
 * This enemy doesn't change its direction and speed.
 *
 */

public class PassiveEnemy extends AbstractEnemy {


    /**
     * 
     * @param position
     *            initial enemy's position.
     * @param velocity
     *            enemy's velocity.
     * @param shape
     *            enemy's shape.
     * @param life
     *            initial enemy's life.
     * @param maxLife
     *            maximum life that the enemy can take on.
     * @param collisionDamage
     *            damage issued from the collision with other entity.
     */
    public PassiveEnemy(final Position position, final Velocity velocity, final Shape shape, final double life, final double maxLife,
            final double collisionDamage) {
        super(position, velocity, shape, life, maxLife, collisionDamage);
    }

    @Override
    public Optional<PowerUpType> getPowerUp() {
        return Optional.empty();
    }

}
