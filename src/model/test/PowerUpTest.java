package model.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.Assert;

import model.entities.Circle;
import model.entities.Position;
import model.entities.PositionImpl;
import model.entities.PowerUp;
import model.entities.PowerUpType;
import model.entities.Shape;
import model.entities.Velocity;
import model.entities.VelocityImpl;
import model.factories.PowerUpFactory;
import model.factories.PowerUpFactoryImpl;

/**
 * Test for power up.
 */
public class PowerUpTest {

    /**
     * Example position.
     */
    public static final Position POSITION = new PositionImpl(1.0, 1.0);
    /**
     * Example velocity.
     */
    public static final Velocity VELOCITY = new VelocityImpl(1.0, 1.0);
    /**
     * Example shape.
     */
    public static final Shape SHAPE = new Circle(1.0);

    /**
     * Test for unmodifiable power up.
     */
    @org.junit.Test
    public void testUnmodifiable() {
        final PowerUpFactory factory = new PowerUpFactoryImpl();
        final PowerUp p = factory.createRandomPowerUpWithSpecifiedPosition(POSITION).unmodifiablePowerUp();
        try {
            p.setPosition(POSITION);
            Assert.fail();
        } catch (UnsupportedOperationException e) { 
        } catch (Exception e) {
            Assert.fail();
        }
        try {
            p.setVelocity(VELOCITY);
            Assert.fail();
        } catch (UnsupportedOperationException e) { 
        } catch (Exception e) {
            Assert.fail();
        }
        try {
            p.setShape(SHAPE);
            Assert.fail();
        } catch (UnsupportedOperationException e) { 
        } catch (Exception e) {
            Assert.fail();
        }
        try {
            p.updatePosition(1);
            Assert.fail();
        } catch (UnsupportedOperationException e) { 
        } catch (Exception e) {
            Assert.fail();
        }
    }
    /*
    /**
     * Test for power up type.
     *
    @org.junit.Test
    public void testPowerUpType() {
        final PowerUpFactory factory = new PowerUpFactoryImpl();
        final int length = 10;
        PowerUp[] powerups = new PowerUp[length];
        for (int i = 0; i < length; i++) {
            powerups[i] = factory.createRandomPowerUpWithSpecifiedPosition(POSITION);
        }
        for (final PowerUp p : powerups) {
            assertTrue(Arrays.asList(PowerUpType.values()).contains(p.getType()), "Power up type valid");
        }
    }
    */
}
