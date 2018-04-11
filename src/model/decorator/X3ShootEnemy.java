package model.decorator;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.shape.Circle;
import model.entities.ActiveEnemy;
import model.entities.ActiveEnemyImpl;
import model.entities.Bullet;
import model.entities.BulletImpl;
import model.entities.BulletType;
import model.entities.Enemy;
import model.entities.ViewEntity;
import model.entities.ViewEntityImpl;
import model.entities.properties.EntityType;
import model.entities.properties.Position;
import model.entities.properties.Velocity;
import model.entities.properties.VelocityImpl;
import model.manager.Collisions;

/**
 * 
 * Decorator for enemies that shoot 3 bullets at time.
 *
 */
public final class X3ShootEnemy extends EnemyDecorator {

    private static final double SCORE_MULTIPLICATOR = 3.0;

    private static final int DEGREE_DISTANCE = 15;
    private final ActiveEnemy enemy;

    /**
     * 
     * @param enemy
     *            decorated.
     */
    public X3ShootEnemy(final Enemy enemy) {
        super(enemy);

        if (!(enemy instanceof ActiveEnemy) && enemy instanceof StarShootEnemy) {
            throw new UnsupportedOperationException();
        }
        this.enemy = ((ActiveEnemy) enemy);
    }

    @Override
    public List<Bullet> shoot() {
        super.setCounterElapsed(0);
        final Position p = Collisions.getEnemyCenter(this);

        final List<Bullet> bullets = new ArrayList<>();
        bullets.add(new BulletImpl(new Circle(p.getX(), p.getY(), ActiveEnemyImpl.RADIUS),
                this.enemy.getBulletVelocity(), ActiveEnemyImpl.DAMAGE, BulletType.ENEMY));

        final Velocity lower = calculateNewVelocity(this.enemy.getBulletVelocity(), -DEGREE_DISTANCE);
        final Velocity upper = calculateNewVelocity(this.enemy.getBulletVelocity(), DEGREE_DISTANCE);

        bullets.add(new BulletImpl(new Circle(p.getX(), p.getY(), ActiveEnemyImpl.RADIUS), lower,
                ActiveEnemyImpl.DAMAGE, BulletType.ENEMY));

        bullets.add(new BulletImpl(new Circle(p.getX(), p.getY(), ActiveEnemyImpl.RADIUS), upper,
                ActiveEnemyImpl.DAMAGE, BulletType.ENEMY));

        return bullets;
    }

    @Override
    public ViewEntity getEntityForView() {
        return new ViewEntityImpl(this.getShape(), EntityType.X3_SHOOT_ENEMY);
    }

    @Override
    public double getScoreMultiplicator() {
        return SCORE_MULTIPLICATOR;
    }

    /**
     * 
     * Method that calculate the velocity of a bullet that diverge from a given one.
     * 
     * @param bulletVelocity
     *            velocity of the given bullet.
     * @param delta
     *            divergence (degree) from the bullet given.
     * @return new bullet velocity
     */
    public static Velocity calculateNewVelocity(final Velocity bulletVelocity, final double delta) {

        final double base = Math.toDegrees(
                Math.atan(bulletVelocity.getY() / (bulletVelocity.getX() != 0 ? bulletVelocity.getX() : ZERO)));
        final double speed = Math
                .sqrt(bulletVelocity.getX() * bulletVelocity.getX() + bulletVelocity.getY() * bulletVelocity.getY());

        return new VelocityImpl(Math.cos(Math.toRadians(base + delta)) * speed,
                Math.sin(Math.toRadians(base + delta)) * speed);
    }
}
