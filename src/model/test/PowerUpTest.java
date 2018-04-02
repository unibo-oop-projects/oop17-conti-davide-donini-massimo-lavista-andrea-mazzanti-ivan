package model.test;

import static org.junit.Assert.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;

import model.entities.properties.Position;
import model.entities.properties.PositionImpl;
import model.entities.PowerUp;
import model.entities.PowerUpType;
import model.entities.properties.Velocity;
import model.entities.properties.VelocityImpl;
import model.entities.ViewEntity;
import model.factories.PowerUpFactory;
import model.factories.PowerUpFactoryImpl;

/**
 * Test for power up.
 */
public class PowerUpTest {

    /**
     * Example position.
     */
    public static final Position POSITION = new PositionImpl(10.0, 10.0);
    /**
     * Example velocity.
     */
    public static final Velocity VELOCITY_1 = new VelocityImpl(1.0, 1.0);
    /**
     * Example velocity.
     */
    public static final Velocity VELOCITY_2 = new VelocityImpl(2.0, 2.0);

    /**
     * Test for unmodifiable power up.
     */
    @Test
    public void testUnmodifiable() {
        final PowerUpFactory factory = new PowerUpFactoryImpl();
        final PowerUp pu = factory.createPowerUp(PowerUpType.LIFE, POSITION);
        final ViewEntity v = pu.getEntityForView();
        assertEquals(v.getShape(), pu.getShape());
        assertEquals(v.getPosition(), pu.getPosition());
        pu.update(1000);
        assertNotEquals(v.getPosition(), pu.getPosition());
    }
}
