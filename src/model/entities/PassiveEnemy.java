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

    private static final double MILLIS = 0.001;
    private Optional<PowerUpType> powerUp;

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
        this.createRandomPowerUp();
    }

    @Override
    public void updateState(final int elapsed) {
        this.setPosition(this.getPosition().sum(this.getVelocity().mul(elapsed * MILLIS)));
    }

    @Override
    public void createRandomPowerUp() {

        final int i = new Random().nextInt(1000);
        if (i < 50) {
            this.powerUp = Optional.of(PowerUpType.LIFE);
        } else if (i < 100) {
            this.powerUp = Optional.of(PowerUpType.DEFENCE);
        } else if (i < 250) {
            this.powerUp = Optional.of(PowerUpType.ATTACK_DAMAGE);
        } else if (i < 400) {
            this.powerUp = Optional.of(PowerUpType.RATE_OF_FIRE);
        } else {
            this.powerUp = Optional.empty();
        }

    }

}
