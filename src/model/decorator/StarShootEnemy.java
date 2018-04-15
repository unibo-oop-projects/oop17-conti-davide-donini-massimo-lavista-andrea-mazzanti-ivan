package model.decorator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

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
import model.utilities.StaticVelocity;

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

        final List<Bullet> bullets = new ArrayList<>();

        IntStream.iterate(1, i -> ++i).limit(SHOOTS_NUMBER).forEach(i -> {
            bullets.add(new BulletImpl(
                    new Circle(super.getPosition().getX(), super.getPosition().getY(), ActiveEnemyImpl.RADIUS),
                    StaticVelocity.velocityByDegree(this.enemy.getBulletVelocity(), i * 360 / SHOOTS_NUMBER),
                    ActiveEnemyImpl.DAMAGE, BulletType.ENEMY, this.getBulletType()));
        });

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

    @Override
    public EntityType getBulletType() {
        return EntityType.STAR_ENEMY_BULLET;
    }
}
