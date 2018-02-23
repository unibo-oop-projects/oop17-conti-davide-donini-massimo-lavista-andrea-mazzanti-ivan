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
    private static final int LIFE_POX = 50;
    private static final int DEFENCE_POX = 50;
    private static final int ATTACK_DAMAGE_POX = 150;
    private static final int RATE_OF_FIRE_POX = 150;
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

    /**
     * Set the power up that may spawn after the enemy death.
     */
    private void createRandomPowerUp() {

        final int i = new Random().nextInt(1000);
        if (i < LIFE_POX) {
            this.powerUp = Optional.of(PowerUpType.LIFE);
        } else if (i < LIFE_POX + DEFENCE_POX) {
            this.powerUp = Optional.of(PowerUpType.DEFENCE);
        } else if (i < LIFE_POX + DEFENCE_POX + ATTACK_DAMAGE_POX) {
            this.powerUp = Optional.of(PowerUpType.ATTACK_DAMAGE);
        } else if (i < LIFE_POX + DEFENCE_POX + ATTACK_DAMAGE_POX + RATE_OF_FIRE_POX) {
            this.powerUp = Optional.of(PowerUpType.RATE_OF_FIRE);
        } else {
            this.powerUp = Optional.empty();
        }

    }

    @Override
    public Optional<PowerUpType> getPowerUp() {
        return this.powerUp;
    }

}
