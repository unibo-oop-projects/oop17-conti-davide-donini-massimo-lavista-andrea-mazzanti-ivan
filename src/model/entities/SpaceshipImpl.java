package model.entities;

/**
 * Represent the player.
 */
public class SpaceshipImpl extends AbstractCharacter implements Spaceship {

    private static final double INITIAL_BULLET_DAMAGE = 25.0;
    private static final int INITIAL_FIRE_RATE = 100;
    private static final double RADIUS_BULLET_SHAPE = 1.0;
    private static final double LIFE_POWER_UP = 1.0;
    private static final double ATTACK_DAMAGE_POWER_UP = 0.50;
    private static final int DURATION_SHIELD = 1000;

    private double bulletDamage;
    private int fireRate;
    private boolean isShooting;
    private boolean shield;
    private int shieldCounterElapsed;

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
        this.shield = false;
        this.shieldCounterElapsed = 0;
    }

    @Override
    public Bullet shoot() {
        super.setCounterElapsed(0);
        return new BulletImpl(new PositionImpl(super.getPosition().getX(), 
                super.getPosition().getY()), new VelocityImpl(0, 1), new Circle(RADIUS_BULLET_SHAPE), 
                this.bulletDamage, BulletType.FRIENDLY);
    }

    @Override
    public int getFireRate() {
        return this.fireRate;
    }

    @Override
    public void pickUpPowerUp(final PowerUpType powerUp) {
        if (powerUp == PowerUpType.LIFE) {
            super.incrementLife(LIFE_POWER_UP);
        } else if (powerUp == PowerUpType.ATTACK_DAMAGE) {
            this.bulletDamage += this.bulletDamage * ATTACK_DAMAGE_POWER_UP;
        } else if (powerUp == PowerUpType.DEFENCE) {
            this.shield = true;
            this.shieldCounterElapsed = 0;
        } else if (powerUp == PowerUpType.RATE_OF_FIRE) {
            /*To complete*/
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
        return this.isShooting && super.getCounterElapsed() == this.fireRate;
    }

    @Override
    public void updatePosition(final int time) {
        super.updatePosition(time);
        if (super.getCounterElapsed() < this.fireRate) {
            super.setCounterElapsed(super.getCounterElapsed() + time);
        } else if (super.getCollisionDamage() > this.fireRate) {
           super.setCounterElapsed(this.fireRate); 
        }
        if (this.shield) {
            this.shieldCounterElapsed += time;
            if (this.shieldCounterElapsed >= DURATION_SHIELD) {
                this.shield = false;
            }
        }
    }

    @Override
    public void decreaseLife(final double decrease) {
       if (!this.shield) {
           super.decreaseLife(decrease);
       }
    }

}
