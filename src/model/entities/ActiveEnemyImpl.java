package model.entities;

import java.util.Arrays;
import java.util.List;

import javafx.scene.shape.Circle;
import javafx.scene.shape.Shape;
import model.entities.properties.EntityType;
import model.entities.properties.Position;
import model.entities.properties.Velocity;
import model.entities.properties.VelocityImpl;
import model.utilities.Shapes;

/**
 * 
 * An enemy that can shoot.
 *
 */
public class ActiveEnemyImpl extends PassiveEnemy implements ActiveEnemy {

    private static final int ENEMY_BULLET_SPEED = 400;
    /**
     * Enemy's bullet damage.
     */
    public static final int DAMAGE = 1;
    /**
     * Enemy's bullet radius.
     */
    public static final double RADIUS = 16.0;
    private static final double SCORE_MULTIPLICATOR = 1.5;

    private final Velocity bulletVelocity;

    private int fireRate;

    /**
     * 
     * @param velocity
     *            initial enemy's velocity.
     * @param shape
     *            initial enemy's shape.
     * @param life
     *            initial enemy's life.
     * @param maxLife
     *            maximum life that the enemy can take on.
     * @param collisionDamage
     *            damage issued from the collision with other entity.
     * @param fireRate
     *            of the enemy.
     * @param bulletVelocity
     *            of the enemy.
     */
    public ActiveEnemyImpl(final Velocity velocity, final Shape shape, final double life, final double maxLife,
            final double collisionDamage, final int fireRate, final Velocity bulletVelocity) {
        super(velocity, shape, life, maxLife, collisionDamage);
        this.fireRate = fireRate;
        this.bulletVelocity = bulletVelocity;
    }

    /**
     * 
     * @param velocity
     *            initial enemy's velocity.
     * @param shape
     *            initial enemy's shape.
     * @param life
     *            initial enemy's life.
     * @param maxLife
     *            maximum life that the enemy can take on.
     * @param collisionDamage
     *            damage issued from the collision with other entity.
     * @param fireRate
     *            of the enemy.
     */
    public ActiveEnemyImpl(final Velocity velocity, final Shape shape, final double life, final double maxLife,
            final double collisionDamage, final int fireRate) {
        this(velocity, shape, life, maxLife, collisionDamage, fireRate,
                new VelocityImpl(velocity.getX() / 2, ENEMY_BULLET_SPEED));
    }

    /**
     * 
     * @param velocity
     *            initial entity's velocity.
     * @param shape
     *            initial entity's shape.
     * @param life
     *            initial entity's life.
     * @param fireRate
     *            of the enemy.
     */
    public ActiveEnemyImpl(final Velocity velocity, final Shape shape, final double life, final int fireRate) {
        this(velocity, shape, life, life, 1, fireRate);
    }

    @Override
    public List<Bullet> shoot() {
        super.setCounterElapsed(0);

        final Position p = Shapes.getEntityCenter(this);
        return Arrays.asList(new BulletImpl(new Circle(p.getX(), p.getY(), RADIUS), this.getBulletVelocity(), DAMAGE,
                BulletType.ENEMY, this.getBulletType()));
    }

    @Override
    public int getFireRate() {
        return this.fireRate;
    }

    @Override
    public void setFireRate(final int fireRate) {
        this.fireRate = fireRate;
    }

    @Override
    public boolean canShoot() {
        return super.getCounterElapsed() >= this.fireRate;
    }

    @Override
    public void update(final int time) {
        super.update(time);
        if (super.getCounterElapsed() < this.fireRate) {
            super.setCounterElapsed(super.getCounterElapsed() + time);
        }
    }

    @Override
    public Velocity getBulletVelocity() {
        return this.bulletVelocity;
    }

    @Override
    public ViewEntity getEntityForView() {
        return new ViewEntityImpl(this.getShape(), EntityType.ACTIVE_ENEMY);
    }

    @Override
    public int getScore() {
        return (int) (super.getScore() * SCORE_MULTIPLICATOR);
    }

    @Override
    public EntityType getBulletType() {
        return EntityType.GENERIC_ENEMY_BULLET;
    }
}
