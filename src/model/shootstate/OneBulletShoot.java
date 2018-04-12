package model.shootstate;

import java.util.Arrays;
import java.util.List;

import javafx.scene.shape.Circle;
import model.entities.Bullet;
import model.entities.BulletImpl;
import model.entities.BulletType;
import model.entities.properties.Position;
import model.entities.properties.VelocityImpl;

/**
 * 
 * Implements behavior associated with a state: this behavior consists in firing only one bullet.
 *
 */
public class OneBulletShoot extends AbstractShoot {


    @Override
    public final List<Bullet> shoot(final Position spaceshipPosition, final double bulletDamage) {
        return Arrays.asList(new BulletImpl(new Circle(spaceshipPosition.getX(), spaceshipPosition.getY(), 
                RADIUS_BULLET_SHAPE), new VelocityImpl(0, BULLET_SPEED), bulletDamage, BulletType.FRIENDLY));
    }

}
