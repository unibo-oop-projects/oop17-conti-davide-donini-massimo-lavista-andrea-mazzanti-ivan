package model.entities;

public class KamikazeEnemy extends PassiveEnemy {

    private static final int TIME_BEFORE_STOP = 500;
    private static final int TIME_BEFORE_KAMIKAZE = 500;
    private final Position spaceshipPosition;
    private boolean kamikazed;

    public KamikazeEnemy(final Position position, final Velocity velocity, final Shape shape, final double life,
            final double maxLife, final double collisionDamage, final Position spaceshipPosition) {
        super(position, velocity, shape, life, maxLife, collisionDamage);
        this.spaceshipPosition = spaceshipPosition;
        this.kamikazed = false;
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
            }
        }
    }
}
