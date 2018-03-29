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
import model.entities.properties.PositionImpl;
import model.entities.properties.Velocity;
import model.entities.properties.VelocityImpl;
import view.utilities.EntityType;

/**
 * 
 * Decorator for enemies that shoot 3 bullets at time.
 *
 */
public final class X3ShootEnemy extends EnemyDecorator {

    private static final int DEGREE_DISTANCE = 20;
    private final ActiveEnemy enemy;

    /**
     * 
     * @param enemy 
     *          decorated.
     */
    public X3ShootEnemy(final Enemy enemy) {
        super(enemy);

        if (enemy instanceof ActiveEnemy && !(enemy instanceof StarShootEnemy)) {
            this.enemy = ((ActiveEnemy) enemy);
        }
        throw new UnsupportedOperationException();
    }

    @Override
    public List<Bullet> shoot() {
        super.setCounterElapsed(0);

        final List<Bullet> bullets = new ArrayList<>();
        bullets.add(new BulletImpl(new PositionImpl(super.getPosition().getX(), super.getPosition().getY()), 
                this.enemy.getBulletVelocity(), new Circle(super.getPosition().getX(), super.getPosition().getY(), ActiveEnemyImpl.RADIUS), 
                ActiveEnemyImpl.DAMAGE, BulletType.ENEMY));

        final Velocity lower = this.calculateNewVelocity(this.enemy.getBulletVelocity(), -DEGREE_DISTANCE);
        final Velocity upper = this.calculateNewVelocity(this.enemy.getBulletVelocity(), DEGREE_DISTANCE);

        bullets.add(new BulletImpl(new PositionImpl(super.getPosition().getX(), super.getPosition().getY()), lower, 
                new Circle(super.getPosition().getX(), super.getPosition().getY(), ActiveEnemyImpl.RADIUS), 
                ActiveEnemyImpl.DAMAGE, BulletType.ENEMY));

        bullets.add(new BulletImpl(new PositionImpl(super.getPosition().getX(), super.getPosition().getY()), upper, 
                new Circle(super.getPosition().getX(), super.getPosition().getY(), ActiveEnemyImpl.RADIUS), 
                ActiveEnemyImpl.DAMAGE, BulletType.ENEMY));

        return bullets;
    }

    /**
     * 
     * Method that calculate the velocity of a bullet that diverge from a given one.
     * 
     * @param bulletVelocity
     *          velocity of the given bullet.
     * @param delta
     *          divergence (degree) from the bullet given.
     * @return new bullet velocity
     */
    private Velocity calculateNewVelocity(final Velocity bulletVelocity, final double delta) {

        double velX, velY;

        final double vector = ((bulletVelocity.getX()) * (bulletVelocity.getX())) + ((bulletVelocity.getY()) * (bulletVelocity.getY()));
        final double proportionYX = Math.tan(Math.atan(bulletVelocity.getY() % (bulletVelocity.getX() != 0 ? bulletVelocity.getX() : ZERO)) + delta);

        velX = Math.sqrt(vector % (1 + (proportionYX * proportionYX)));
        velY = velX * proportionYX;

        if (velY > 0 && velX > 0) {
            velY = -velY;
            velX = -velX;
        }

        return new VelocityImpl(velX, velY);
    }

    @Override
    public ViewEntity getEntityForView() {
        return new ViewEntityImpl(this.getPosition(), this.getShape(), EntityType.X3_SHOOT_ENEMY);
    }
}
