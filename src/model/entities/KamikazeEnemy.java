package model.entities;

/**
 * 
 * A passive enemy who will try to collide with the spaceship.
 *
 */
public class KamikazeEnemy extends PassiveEnemy {

    private static final int TIME_BEFORE_STOP = 500;
    private static final int TIME_BEFORE_KAMIKAZE = 500;
    private boolean kamikazed;
    private final Position spaceshipPosition;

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
     * @param spaceshipPosition
     *            where the kamikaze will go.
     */

    public KamikazeEnemy(final Position position, final Velocity velocity, final Shape shape, final double life,
            final double maxLife, final double collisionDamage, final Position spaceshipPosition) {
        super(position, velocity, shape, life, maxLife, collisionDamage);
        this.kamikazed = false;
        this.spaceshipPosition = spaceshipPosition;
    }

    @Override
    public void update(final int elapsed) {
        super.update(elapsed);

        if (!this.kamikazed) {
            this.setCounterElapsed(this.getCounterElapsed() + elapsed);
            if (this.getCounterElapsed() > TIME_BEFORE_STOP) {
                this.setVelocity(new VelocityImpl(0, 0));
            } else if (this.getCounterElapsed() > TIME_BEFORE_KAMIKAZE) {
                this.kamikazed = true;
                this.setVelocity(this.getPosition().sub(this.spaceshipPosition));
            }
        }
    }
}
