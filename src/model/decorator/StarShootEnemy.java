package model.decorator;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import model.entities.ActiveEnemy;
import model.entities.Bullet;
import model.entities.BulletImpl;
import model.entities.BulletType;
import model.entities.Enemy;
import model.entities.IsoscelesTriangle;
import model.entities.PositionImpl;
import model.entities.VelocityImpl;

/**
 * 
 * Decorator for enemies that shoot a certain number of bullets at time equidistant from each other.
 *
 */
public class StarShootEnemy extends EnemyDecorator {

    private static final int SHOOTS_NUMBER = 16;
    private final double speed;
    /**
     * 
     * @param enemy 
     *          decorated.
     * @param speed
     *          of the bullet.
     */
    public StarShootEnemy(final Enemy enemy, final double speed) {
        super(enemy);

        if (enemy instanceof ActiveEnemy) {
            this.speed = speed;
        } else {
            throw new UnsupportedOperationException();
        }

    }

    @Override
    public Collection<Bullet> shoot() {
        super.setCounterElapsed(0);

        List<Bullet> bullets = new ArrayList<>();

        for (int i = 0; i < SHOOTS_NUMBER; i++) {
            bullets.add(new BulletImpl(new PositionImpl(super.getPosition().getX(), super.getPosition().getY()), 
                    new VelocityImpl(Math.cos(360 / SHOOTS_NUMBER * i) * this.speed, Math.sin(360 / SHOOTS_NUMBER * i) * this.speed), 
                    new IsoscelesTriangle(ActiveEnemy.BULLET_HEIGHT, ActiveEnemy.BULLET_BASE), ActiveEnemy.DAMAGE, BulletType.ENEMY));
        }

        return bullets;
    }
}
