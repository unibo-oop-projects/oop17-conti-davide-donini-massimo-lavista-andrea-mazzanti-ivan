package model.factories;

import java.util.Arrays;

import model.entities.Circle;
import model.entities.Position;
import model.entities.PowerUp;
import model.entities.PowerUpImpl;
import model.entities.PowerUpType;
import model.entities.Shape;
import model.entities.Velocity;
import model.entities.VelocityImpl;

/**
 * Implementation of PowerUpFactory.
 */
public class PowerUpFactoryImpl implements PowerUpFactory {

    private static final int RADIUS_POWER_UP_SHAPE = 1;
    private static final Velocity POWER_UP_VELOCITY = new VelocityImpl(0, -1);
    private static final Shape POWER_UP_SHAPE = new Circle(RADIUS_POWER_UP_SHAPE);

    @Override
    public final PowerUp createRandomPowerUpWithSpecifiedPosition(final Position position) {
        final PowerUpType randomType = Arrays.asList(PowerUpType.values()).stream().findAny().get();
        return new PowerUpImpl(randomType, position, POWER_UP_VELOCITY, POWER_UP_SHAPE);
    }

}
