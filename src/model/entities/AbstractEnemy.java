package model.entities;

import java.util.Optional;

/**
 * This abstract class factories the common methods between different types of enemies.
 * 
 */

public abstract class AbstractEnemy extends AbstractCharacter implements Enemy {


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
     */

    public AbstractEnemy(final Position position, final Velocity velocity, final Shape shape, final double life, final double maxLife,
            final double collisionDamage) {
        super(position, velocity, shape, life, maxLife, collisionDamage);
    }

    /**
     * Method that updates the enemy's state.
     */
    abstract void updateState(int elapsed);

    /**
     * @return the power up that may spawn after the enemy death.
     */
    abstract Optional<PowerUpType> getPowerUp();
}
