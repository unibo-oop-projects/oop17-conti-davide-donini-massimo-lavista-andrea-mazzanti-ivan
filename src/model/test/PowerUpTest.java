package model.test;

import static org.junit.Assert.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;

import model.entities.properties.Position;
import model.entities.properties.PositionImpl;
import model.entities.ViewEntity;
import model.entities.powerup.PowerUp;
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
     * Test for unmodifiable power up.
     */
    @Test
    public void testUnmodifiable() {
        final PowerUpFactory factory = new PowerUpFactoryImpl();
        final PowerUp pu = factory.createRandomPowerUp(POSITION);
        final ViewEntity v = pu.getEntityForView();
        assertEquals(v.getShape(), pu.getShape());
        pu.update(1000);
        assertNotEquals(v.getPosition(), pu.getPosition());
    }
}
