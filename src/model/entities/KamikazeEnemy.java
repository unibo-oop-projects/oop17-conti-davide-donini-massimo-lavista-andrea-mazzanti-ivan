package model.entities;

/**
 * 
 * A passive enemy who will try to collide with the spaceship.
 *
 */
public class KamikazeEnemy extends AbstractEnemy {

    private static final int TIME_BEFORE_STOP = 500;
    private static final int TIME_BEFORE_KAMIKAZE = 500;
    private boolean kamikazed;
    private final Spaceship spaceship;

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
     * @param spaceship
     *            used to get the position where the kamikaze will go.
     */

    public KamikazeEnemy(final Position position, final Velocity velocity, final Shape shape, final double life,
            final double maxLife, final double collisionDamage, final Spaceship spaceship) {
        super(position, velocity, shape, life, maxLife, collisionDamage);
        this.kamikazed = false;
        this.spaceship = spaceship;
    }

    @Override
    public void updatePosition(final int elapsed) {
        super.updatePosition(elapsed);

        if (!this.kamikazed) {
            this.setCounterElapsed(this.getCounterElapsed() + elapsed);
            if (super.getCounterElapsed() < TIME_BEFORE_STOP) {
                super.setVelocity(new VelocityImpl(0, 0));
            } else if (super.getCounterElapsed() < TIME_BEFORE_STOP + TIME_BEFORE_KAMIKAZE) {
                this.kamikazed = true;
                super.setVelocity(this.spaceship.getPosition().sub(super.getPosition()));
            }
        }
    }
}
