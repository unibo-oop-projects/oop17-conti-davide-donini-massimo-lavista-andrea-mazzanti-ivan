package model.entities;

/**
 * Represent the player.
 */
public class SpaceshipImpl extends AbstractCharacter implements Spaceship {

    private static final double INITIAL_BULLET_DAMAGE = 25;
    private static final double INITIAL_FIRE_RATE = 15;

    private final Bullet bullet;
    private double fireRate;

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
        this.bullet = new BulletImpl(INITIAL_BULLET_DAMAGE, BulletType.FRIENDLY);
        this.fireRate = INITIAL_FIRE_RATE;
    }

    @Override
    public void shoot() {
        // TODO Auto-generated method stub
    }

    @Override
    public double getFireRate() {
        return this.fireRate;
    }

    @Override
    public BulletType getBulletType() {
        return this.bullet.getBulletType();
    }

    @Override
    public void pickUpPowerUp(final PowerUp powerUp) {
        // TODO Auto-generated method stub

    }

    @Override
    public Bullet getBullet() {
        return this.bullet;
    }

}
