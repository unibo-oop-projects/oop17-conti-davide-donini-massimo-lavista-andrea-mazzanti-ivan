package model.decorator;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.shape.Circle;
import model.entities.ActiveEnemyImpl;
import model.entities.ActiveEnemy;
import model.entities.Bullet;
import model.entities.BulletImpl;
import model.entities.BulletType;
import model.entities.Enemy;
import model.entities.ViewEntity;
import model.entities.ViewEntityImpl;
import model.entities.properties.EntityType;
import model.entities.properties.VelocityImpl;

/**
 * 
 * Decorator for enemies that shoot a certain number of bullets at time
 * equidistant from each other.
 *
 */
public final class StarShootEnemy extends EnemyDecorator {

    private static final double SCORE_MULTIPLICATOR = 3.0;

    private static final int SHOOTS_NUMBER = 16;
    private final ActiveEnemy enemy;

    /**
     * 
     * @param enemy
     *            decorated.
     */
    public StarShootEnemy(final Enemy enemy) {
        super(enemy);

        if (enemy instanceof ActiveEnemy && !(enemy instanceof X3ShootEnemy)) {
            this.enemy = (ActiveEnemy) enemy;
        } else {
            throw new UnsupportedOperationException();
        }

    }

    @Override
    public List<Bullet> shoot() {
        super.setCounterElapsed(0);

        System.out.println(Math.tan(Math.toRadians(45)));
        
        final double delta = Math.toDegrees(Math.atan(this.enemy.getBulletVelocity().getY()
                / (this.enemy.getBulletVelocity().getX() != 0 ? this.enemy.getBulletVelocity().getX() : ZERO)));
        final double speed = Math.sqrt(this.enemy.getBulletVelocity().getX() * this.enemy.getBulletVelocity().getX()
                + this.enemy.getBulletVelocity().getY() * this.enemy.getBulletVelocity().getY());

        final List<Bullet> bullets = new ArrayList<>();

        for (int i = 1; i <= SHOOTS_NUMBER; i++) {
            bullets.add(new BulletImpl(
                    new Circle(super.getPosition().getX(), super.getPosition().getY(), ActiveEnemyImpl.RADIUS),
                    new VelocityImpl(Math.cos(Math.toRadians((i * 360 / SHOOTS_NUMBER) + delta)) * speed,
                            Math.sin(Math.toRadians((i * 360 / SHOOTS_NUMBER) + delta)) * speed),
                    ActiveEnemyImpl.DAMAGE, BulletType.ENEMY));
        }

        return bullets;
    }

    @Override
    public ViewEntity getEntityForView() {
        return new ViewEntityImpl(this.getShape(), EntityType.STAR_SHOOT_ENEMY);
    }

    @Override
    public double getScoreMultiplicator() {
        return SCORE_MULTIPLICATOR;
    }
}
