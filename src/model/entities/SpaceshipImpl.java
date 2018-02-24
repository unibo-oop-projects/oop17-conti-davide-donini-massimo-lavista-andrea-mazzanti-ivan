package model.entities;

import java.util.Optional;

/**
 * Represent the player.
 */
public class SpaceshipImpl extends AbstractCharacter implements Spaceship {

    private static final double INITIAL_BULLET_DAMAGE = 25.0;
    private static final int INITIAL_FIRE_RATE = 100;
    private static final double RADIUS_BULLET_SHAPE = 1.0;

    private double bulletDamage;
    private int fireRate;
    private boolean isShooting;

    /**
     * The constructor of the class SpaceshipImpl.
     *
     * @param position
     *            initial entity's position.
     * @param velocity
     *            initial entity's velocity.
     * @param shape
     *            initial entity's shape.
     * @param life
     *            initial entity's life.
     * @param maxLife
     *            maximum life that the entity can take on.
     * @param collisionDamage
     *            damage issued from the collision with other entity.
     */
    public SpaceshipImpl(final Position position, final Velocity velocity, final Shape shape, 
            final double life, final double maxLife, final double collisionDamage) {
        super(position, velocity, shape, life, maxLife, collisionDamage);
        this.bulletDamage = INITIAL_BULLET_DAMAGE;
        this.fireRate = INITIAL_FIRE_RATE;
        this.isShooting = false;
    }

    @Override
    public Optional<Bullet> shoot() {
        if (this.isShooting && super.getCounterElapsed() >= this.fireRate) {
            super.setCounterElapsed(0);
            return Optional.of(new BulletImpl(new PositionImpl(super.getPosition().getX(), 
                    super.getPosition().getY()), new VelocityImpl(0, 1), new Circle(RADIUS_BULLET_SHAPE), 
                    this.bulletDamage, BulletType.FRIENDLY));
        }
        return Optional.empty();
    }

    @Override
    public int getFireRate() {
        return this.fireRate;
    }

    @Override
    public void pickUpPowerUp(final PowerUp powerUp) {
        // TODO Auto-generated method stub

    }

    @Override
    public void updatePosition(final int elapsed) {
        super.updatePosition(elapsed);
        if (this.isShooting) {
            super.setCounterElapsed(super.getCounterElapsed() + elapsed);
        }
    }

    @Override
    public boolean isShooting() {
        return this.isShooting;
    }

    @Override
    public void setIsShooting(final boolean isShooting) {
        this.isShooting = isShooting;
    }

    @Override
    public boolean canShoot() {
        return this.isShooting;
    }

}
