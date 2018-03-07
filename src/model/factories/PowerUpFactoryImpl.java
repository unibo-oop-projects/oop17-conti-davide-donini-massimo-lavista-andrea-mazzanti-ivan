package model.factories;

import java.util.Random;

import model.entities.properties.Circle;
import model.entities.properties.Position;
import model.entities.PowerUp;
import model.entities.PowerUpImpl;
import model.entities.PowerUpType;
import model.entities.properties.Shape;
import model.entities.properties.Velocity;
import model.entities.properties.VelocityImpl;

/**
 * Implementation of PowerUpFactory.
 */
public class PowerUpFactoryImpl implements PowerUpFactory {

    private static final double RADIUS_POWER_UP_SHAPE = 1;
    private static final Velocity POWER_UP_VELOCITY = new VelocityImpl(0.0, -1.0);
    private static final Shape POWER_UP_SHAPE = new Circle(RADIUS_POWER_UP_SHAPE);

    @Override
    public final PowerUp createRandomPowerUpWithSpecifiedPosition(final Position position) {
        final int random = new Random().nextInt(PowerUpType.values().length);
        final PowerUpType randomType = PowerUpType.values()[random];
        return new PowerUpImpl(randomType, position, POWER_UP_VELOCITY, POWER_UP_SHAPE);
    }

}
