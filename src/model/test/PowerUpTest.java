package model.test;

import static org.junit.Assert.fail;

import org.junit.Test;

import model.entities.Circle;
import model.entities.Position;
import model.entities.PositionImpl;
import model.entities.PowerUp;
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

    private void testUnsupperted(final Runnable inc) {
        try {
            inc.run();
            fail();
        } catch (UnsupportedOperationException exp) {
        } catch (Exception e) {
            fail();
        }
    }

    /**
     * Test for unmodifiable power up.
     */
    @Test
    public void testUnmodifiable() {
        final PowerUpFactory factory = new PowerUpFactoryImpl();
        final PowerUp p = factory.createRandomPowerUpWithSpecifiedPosition(POSITION).unmodifiablePowerUp();
        testUnsupperted(() -> p.setPosition(POSITION));
        testUnsupperted(() -> p.setVelocity(VELOCITY));
        testUnsupperted(() -> p.setShape(SHAPE));
        testUnsupperted(() -> p.updatePosition(1));
        testUnsupperted(() -> p.setPosition(POSITION));
    }
}
