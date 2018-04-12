package model.shootstate;

import java.util.Arrays;
import java.util.List;

import javafx.scene.shape.Circle;
import model.entities.Bullet;
import model.entities.BulletImpl;
import model.entities.BulletType;
import model.entities.properties.Position;
import model.entities.properties.Velocity;
import model.entities.properties.VelocityImpl;
import model.utilities.StaticVelocity;

/**
 * 
 * Implements behavior associated with a state: this behavior consists in firing three bullets spaced 25 degrees.
 *
 */
public class ThreeBulletsShoot implements ShootState {

    private static final int DEGREE_DISTANCE = 25;
    private static final int SPEED = -1350;
    private static final double RADIUS_SHAPE = 7.0;

    @Override
    public final List<Bullet> shoot(final Position spaceshipPosition, final double bulletDamage) {
        final Velocity bulletSpeed = new VelocityImpl(0, SPEED);
        final Velocity lowerBullet = StaticVelocity.velocityByDegree(bulletSpeed, -DEGREE_DISTANCE);
        final Velocity upperBullet = StaticVelocity.velocityByDegree(bulletSpeed, DEGREE_DISTANCE);
        return Arrays.asList(new BulletImpl(new Circle(spaceshipPosition.getX(), spaceshipPosition.getY(), 
                RADIUS_SHAPE), bulletSpeed, bulletDamage, BulletType.FRIENDLY), 
                new BulletImpl(new Circle(spaceshipPosition.getX(), spaceshipPosition.getY(), RADIUS_SHAPE),
                lowerBullet, bulletDamage, BulletType.FRIENDLY), 
                new BulletImpl(new Circle(spaceshipPosition.getX(), spaceshipPosition.getY(), RADIUS_SHAPE),
                upperBullet, bulletDamage, BulletType.FRIENDLY));
    }

}
