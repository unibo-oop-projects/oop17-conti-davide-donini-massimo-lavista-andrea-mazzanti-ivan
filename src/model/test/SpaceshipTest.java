package model.test;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

import model.entities.Bullet;
import model.entities.BulletType;
import model.entities.Spaceship;
import model.entities.SpaceshipImpl;
import model.entities.powerup.PowerUpType;
import javafx.scene.shape.Shape;
import javafx.scene.shape.Circle;
import model.entities.properties.Position;
import model.entities.properties.Velocity;
import model.entities.properties.VelocityImpl;

/**
 * Test for spaceship.
 */
public class SpaceshipTest {

    private static final double INITIAL_POSITION_AXIS_X = 2.0;
    private static final double INITIAL_POSITION_AXIS_Y = 2.0;
    private static final double INITIAL_VELOCITY_AXIS_X = 0.0;
    private static final double INITIAL_VELOCITY_AXIS_Y = 0.0;
    private static final double POSITION_AXIS_X = 2.1;
    private static final double POSITION_AXIS_Y = 2.1;
    private static final double RADIUS = 2.0;
    private static final int INITIAL_FIRE_RATE = 450;
    private static final int FINAL_FIRE_RATE = 200;
    private static final int FIRE_RATE_POWER_UP = 50;
    private static final double BULLET_DAMAGE1 = 25.0;
    private static final double BULLET_DAMAGE2 = 37.5;
    private static final double BULLET_DAMAGE3 = 56.25;
    private static final double BULLET_DAMAGE4 = 84.375;
    private static final double BULLET_DAMAGE5 = 126.5625;
    private static final int ELAPSED1 = 100;
    private static final int ELAPSED2 = 450;
    private static final int ELAPSED3 = 1100;
    private static final double MARGIN_0F_ERROR1 = 0.0;
    private static final double MARGIN_0F_ERROR2 = 0.1;

    /**
     * Example velocity.
     */
    private static final Velocity INITIAL_VELOCITY = new VelocityImpl(INITIAL_VELOCITY_AXIS_X, 
            INITIAL_VELOCITY_AXIS_Y);
    /**
     * Example shape.
     */
    private static final Shape SHAPE = new Circle(INITIAL_POSITION_AXIS_X, INITIAL_POSITION_AXIS_Y, RADIUS);
    /**
     * Example life.
     */
    private static final double INITIAL_LIFE = 3.0;
    /**
     * Example max life.
     */
    private static final double MAX_LIFE = 3.0;
    /**
     * Example collision damage.
     */
    private static final double COLLISION_DAMAGE = 100.0;

    private Spaceship spacehip;

    /**
     * Used for to initialize the spaceship.
     */
    @Before
    public void initialise() {
        this.spacehip = new SpaceshipImpl(SHAPE, INITIAL_VELOCITY, INITIAL_LIFE, MAX_LIFE, 
                COLLISION_DAMAGE);
    }

    /**
     * Test velocity.
     */
    @Test
    public void testVelocity() {
        this.checkVelocity(0.0, 0.0);
        this.spacehip.setVelocity(new VelocityImpl(1.0, 0.0));
        this.checkVelocity(1.0, 0.0);
        this.spacehip.setVelocity(new VelocityImpl(-1.0, 0.0));
        this.checkVelocity(-1.0, 0.0);
        this.spacehip.setVelocity(new VelocityImpl(0.0, 1.0));
        this.checkVelocity(0.0, 1.0);
        this.spacehip.setVelocity(new VelocityImpl(0.0, -1.0));
        this.checkVelocity(0.0, -1.0);
    }

    private void checkVelocity(final double x, final double y) {
        assertEquals(this.spacehip.getVelocity().getX(), x, MARGIN_0F_ERROR1);
        assertEquals(this.spacehip.getVelocity().getY(), y, MARGIN_0F_ERROR1);
    }

    /**
     * Test position.
     */
    @Test
    public void testPosition() {
        this.spacehip.update(ELAPSED1);
        this.checkPosition(INITIAL_POSITION_AXIS_X, INITIAL_POSITION_AXIS_Y);
        this.modifyPosition(new VelocityImpl(1.0, 0.0));
        this.checkPosition(POSITION_AXIS_X, INITIAL_POSITION_AXIS_Y);
        this.modifyPosition(new VelocityImpl(-1.0, 0.0));
        this.checkPosition(INITIAL_POSITION_AXIS_X, INITIAL_POSITION_AXIS_Y);
        this.modifyPosition(new VelocityImpl(0.0, 1.0));
        this.checkPosition(INITIAL_POSITION_AXIS_X, POSITION_AXIS_Y);
        this.modifyPosition(new VelocityImpl(0.0, -1.0));
        this.checkPosition(INITIAL_POSITION_AXIS_X, INITIAL_POSITION_AXIS_Y);
    }

    private void checkPosition(final double x, final double y) {
        final Position spaceshipPosition = this.spacehip.getPosition();
        assertEquals(spaceshipPosition.getX(), x, MARGIN_0F_ERROR1);
        assertEquals(spaceshipPosition.getY(), y, MARGIN_0F_ERROR1);
    }

    private void modifyPosition(final Velocity velocity) {
        this.spacehip.setVelocity(velocity);
        this.spacehip.update(ELAPSED1);
    }

    /**
     * Test shape.
     */
    @Test
    public void testShape() {
        if (this.spacehip.getShape() instanceof Circle) {
            final Circle circle = (Circle) this.spacehip.getShape();
            assertEquals(circle.getRadius(), RADIUS, MARGIN_0F_ERROR1);
        } else {
            fail();
        }
    }

    /**
     * Test life.
     */
    @Test
    public void testLife() {
        assertEquals(this.spacehip.getLife(), INITIAL_LIFE, MARGIN_0F_ERROR1);
        this.spacehip.decreaseLife(1.0);
        assertEquals(this.spacehip.getLife(), 2.0, MARGIN_0F_ERROR2);
        this.spacehip.decreaseLife(1.0);
        assertEquals(this.spacehip.getLife(), 1.0, MARGIN_0F_ERROR2);
        this.spacehip.decreaseLife(2.0);
        assertEquals(this.spacehip.getLife(), 0.0, MARGIN_0F_ERROR2);
        this.spacehip.incrementLife(2.0);
        assertEquals(this.spacehip.getLife(), 2.0, MARGIN_0F_ERROR2);
        this.spacehip.incrementLife(4.0);
        assertEquals(this.spacehip.getLife(), INITIAL_LIFE, MARGIN_0F_ERROR2);
    }

    /**
     * Test shoot.
     */
    @Test
    public void testShoot() {
        assertEquals(this.spacehip.getFireRate(), INITIAL_FIRE_RATE);
        assertFalse(this.spacehip.canShoot());
        this.spacehip.setCounterElapsed(ELAPSED2);
        assertTrue(this.spacehip.canShoot());
        final List<Bullet> listBullets = this.spacehip.shoot();
        assertEquals(listBullets.size(), 1);
        final Bullet bullet = listBullets.get(0);
        assertEquals(bullet.getDamage(), BULLET_DAMAGE1, MARGIN_0F_ERROR1);
        assertSame(bullet.getBulletType(), BulletType.FRIENDLY);
    }

    /**
     * Test pick up powerUpLife.
     */
    @Test
    public void testPickUpPowerUpLife() {
        this.spacehip.pickUpPowerUp(PowerUpType.LIFE);
        assertEquals(this.spacehip.getLife(), INITIAL_LIFE, MARGIN_0F_ERROR1);
        this.spacehip.decreaseLife(2.0);
        this.spacehip.pickUpPowerUp(PowerUpType.LIFE);
        assertEquals(this.spacehip.getLife(), 2.0, MARGIN_0F_ERROR2);
    }

    /**
     * Test pick up powerUpDefence.
     */
    @Test
    public void testPickUpPowerUpDefence() {
        this.spacehip.pickUpPowerUp(PowerUpType.DEFENCE);
        this.spacehip.decreaseLife(1.0);
        assertEquals(this.spacehip.getLife(), INITIAL_LIFE, MARGIN_0F_ERROR2);
        this.spacehip.update(ELAPSED3);
        this.spacehip.decreaseLife(1.0);
        assertEquals(this.spacehip.getLife(), 2.0, MARGIN_0F_ERROR2);
    }

    /**
     * Test pick up powerUpAttack.
     */
    @Test
    public void testPickUpPowerUpAttack() {
        assertEquals(this.spacehip.shoot().get(0).getDamage(), BULLET_DAMAGE1, MARGIN_0F_ERROR2);
        this.spacehip.pickUpPowerUp(PowerUpType.DAMAGE);
        assertEquals(this.spacehip.shoot().get(0).getDamage(), BULLET_DAMAGE2, MARGIN_0F_ERROR2);
        this.spacehip.pickUpPowerUp(PowerUpType.DAMAGE);
        assertEquals(this.spacehip.shoot().get(0).getDamage(), BULLET_DAMAGE3, MARGIN_0F_ERROR2);
        this.spacehip.pickUpPowerUp(PowerUpType.DAMAGE);
        assertEquals(this.spacehip.shoot().get(0).getDamage(), BULLET_DAMAGE4, MARGIN_0F_ERROR2);
        this.spacehip.pickUpPowerUp(PowerUpType.DAMAGE);
        assertEquals(this.spacehip.shoot().get(0).getDamage(), BULLET_DAMAGE5, MARGIN_0F_ERROR2);
    }

    /**
     * Test pick up powerUpRateOfFire.
     */
    @Test
    public void testPickUpPowerUpRateOfFire() {
        assertEquals(this.spacehip.getFireRate(), INITIAL_FIRE_RATE, MARGIN_0F_ERROR1);
        this.spacehip.pickUpPowerUp(PowerUpType.RATE_OF_FIRE);
        assertEquals(this.spacehip.getFireRate(), INITIAL_FIRE_RATE - FIRE_RATE_POWER_UP, MARGIN_0F_ERROR2);
        this.spacehip.pickUpPowerUp(PowerUpType.RATE_OF_FIRE);
        this.spacehip.pickUpPowerUp(PowerUpType.RATE_OF_FIRE);
        this.spacehip.pickUpPowerUp(PowerUpType.RATE_OF_FIRE);
        this.spacehip.pickUpPowerUp(PowerUpType.RATE_OF_FIRE);
        this.spacehip.pickUpPowerUp(PowerUpType.RATE_OF_FIRE);
        this.spacehip.pickUpPowerUp(PowerUpType.RATE_OF_FIRE);
        assertEquals(this.spacehip.getFireRate(), FINAL_FIRE_RATE, MARGIN_0F_ERROR2);
        this.spacehip.pickUpPowerUp(PowerUpType.RATE_OF_FIRE);
        assertEquals(this.spacehip.getFireRate(), FINAL_FIRE_RATE, MARGIN_0F_ERROR2);
    }
}
