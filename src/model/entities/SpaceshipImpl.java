package model.entities;

import java.util.Arrays;
import java.util.List;

import javafx.scene.shape.Shape;
import javafx.scene.shape.Circle;
import model.entities.properties.Position;
import model.entities.properties.PositionImpl;
import model.entities.properties.Velocity;
import model.entities.properties.VelocityImpl;
import view.utilities.EntityType;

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
    private static final double INIT_POSITION_AXIS_X = 2.0;
    private static final double INIT_POSITION_AXIS_Y = 2.0;
    private static final double INIT_VELOCITY_AXIS_X = 0.0;
    private static final double INIT_VELOCITY_AXIS_Y = 0.0;
    private static final double RADIUS_SHAPE = 2.0;
    private static final double INIT_LIFE = 3.0;
    private static final double MAX_LIFE = 3.0;
    private static final double DAMAGE_COLLISION_DAMAGE = 100.0;

    private double bulletDamage;
    private int fireRate;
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
        this.shield = false;
        this.shieldCounterElapsed = 0;
    }

    /**
     * The constructor of the class SpaceshipImpl does not take parameters . 
    */
    public SpaceshipImpl() {
        this(new PositionImpl(INIT_POSITION_AXIS_X, INIT_POSITION_AXIS_Y),
                new VelocityImpl(INIT_VELOCITY_AXIS_X, INIT_VELOCITY_AXIS_Y),
                new Circle(INIT_POSITION_AXIS_X, INIT_POSITION_AXIS_Y, RADIUS_SHAPE), INIT_LIFE, MAX_LIFE, 
                DAMAGE_COLLISION_DAMAGE);
    }

    @Override
    public final List<Bullet> shoot() {
        super.setCounterElapsed(0);
        final Circle spaceshipShape = (Circle) super.getShape();
        final double currentPosXSpaceship = spaceshipShape.getCenterX();
        final double currentPosYSpaceship = spaceshipShape.getCenterY();
        return Arrays.asList(new BulletImpl(new PositionImpl(super.getPosition().getX(), 
                super.getPosition().getY()), new VelocityImpl(0, 1), 
                new Circle(currentPosXSpaceship, currentPosYSpaceship, RADIUS_BULLET_SHAPE), 
                this.bulletDamage, BulletType.FRIENDLY));
    }

    @Override
    public final int getFireRate() {
        return this.fireRate;
    }

    @Override
    public final void pickUpPowerUp(final PowerUpType powerUp) {
        if (powerUp == PowerUpType.LIFE) {
            super.incrementLife(LIFE_POWER_UP);
        } else if (powerUp == PowerUpType.ATTACK) {
            this.bulletDamage += this.bulletDamage * ATTACK_DAMAGE_POWER_UP;
        } else if (powerUp == PowerUpType.DEFENCE) {
            this.shield = true;
            this.shieldCounterElapsed = 0;
        } else if (powerUp == PowerUpType.RATE_OF_FIRE) {
            /*To complete*/
        } 

    }

    @Override
    public final boolean canShoot() {
        return super.getCounterElapsed() >= this.fireRate;
    }

    @Override
    public final void update(final int time) {
        super.update(time);
        if (super.getCounterElapsed() < this.fireRate) {
            super.setCounterElapsed(super.getCounterElapsed() + time);
        }
        if (this.shield) {
            this.shieldCounterElapsed += time;
            if (this.shieldCounterElapsed >= DURATION_SHIELD) {
                this.shield = false;
            }
        }
    }

    @Override
    public final void decreaseLife(final double decrease) {
       if (!this.shield) {
           super.decreaseLife(decrease);
       }
    }

    @Override
    public final ViewEntity getEntityForView() {
        return new ViewEntityImpl(this.getPosition(), this.getShape(), EntityType.SPACESHIP);
    }

}
