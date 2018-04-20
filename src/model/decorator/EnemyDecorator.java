package model.decorator;

import java.util.List;
import java.util.Optional;

import javafx.scene.shape.Shape;
import model.entities.ActiveEnemy;
import model.entities.Bullet;
import model.entities.Enemy;
import model.entities.ViewEntity;
import model.entities.powerup.PowerUpType;
import model.entities.properties.EntityType;
import model.entities.properties.Position;
import model.entities.properties.Velocity;

/**
 * 
 * Abstract class for enemy's decorations.
 *
 */

public abstract class EnemyDecorator implements Enemy, ActiveEnemy {

    /**
     * Zero approximated.
     */
    public static final double ZERO = 0.00000001;
    private final Enemy enemy;

    /**
     * 
     * @param enemy
     *            decorated.
     */
    public EnemyDecorator(final Enemy enemy) {
        this.enemy = enemy;
    }

    @Override
    public double getCollisionDamage() {
        return this.enemy.getCollisionDamage();
    }

    @Override
    public int getCounterElapsed() {
        return this.enemy.getCounterElapsed();
    }

    @Override
    public void setCounterElapsed(final int counterElapsed) {
        this.enemy.setCounterElapsed(counterElapsed);
    }

    @Override
    public double getLife() {
        return this.enemy.getLife();
    }

    @Override
    public double getMaxLife() {
        return this.enemy.getMaxLife();
    }

    @Override
    public void decreaseLife(final double decrease) {
        this.enemy.decreaseLife(decrease);
    }

    @Override
    public void incrementLife(final double increment) {
        this.enemy.incrementLife(increment);
    }

    @Override
    public Position getPosition() {
        return this.enemy.getPosition();
    }

    @Override
    public Velocity getVelocity() {
        return this.enemy.getVelocity();
    }

    @Override
    public Shape getShape() {
        return this.enemy.getShape();
    }

    @Override
    public void setVelocity(final Velocity velocity) {
        this.enemy.setVelocity(velocity);
    }

    @Override
    public void setShape(final Shape shape) {
        this.enemy.setShape(shape);
    }

    @Override
    public void update(final int time) {
        this.enemy.update(time);
    }

    @Override
    public List<Bullet> shoot() {
        if (this.enemy instanceof ActiveEnemy) {
            return ((ActiveEnemy) this.enemy).shoot();
        }
        throw new UnsupportedOperationException();
    }

    @Override
    public int getFireRate() {
        if (this.enemy instanceof ActiveEnemy) {
            return ((ActiveEnemy) this.enemy).getFireRate();
        }
        throw new UnsupportedOperationException();
    }

    @Override
    public void setFireRate(final int fireRate) {
        if (this.enemy instanceof ActiveEnemy) {
            ((ActiveEnemy) this.enemy).setFireRate(fireRate);
        }
        throw new UnsupportedOperationException();
    }

    @Override
    public void setPosition(final Position position) {
        this.enemy.setPosition(position);
    }

    @Override
    public boolean canShoot() {
        if (this.enemy instanceof ActiveEnemy) {
            return ((ActiveEnemy) this.enemy).canShoot();
        }
        return false;
    }

    @Override
    public Velocity getBulletVelocity() {
        if (this.enemy instanceof ActiveEnemy) {
            return ((ActiveEnemy) this.enemy).getBulletVelocity();
        }
        throw new UnsupportedOperationException();
    }

    @Override
    public ViewEntity getEntityForView() {
        return this.enemy.getEntityForView();
    }

    @Override
    public Optional<PowerUpType> getPowerUp() {
        return this.enemy.getPowerUp();
    }

    @Override
    public int getScore() {
        return (int) (this.enemy.getScore() * this.getScoreMultiplicator());
    }

    @Override
    public EntityType getBulletType() {
        if (this.enemy instanceof ActiveEnemy) {
            return ((ActiveEnemy) this.enemy).getBulletType();
        }
        throw new UnsupportedOperationException();
    }

    /**
     * 
     * Template method used to get the score multiplicator of the decoration.
     * 
     * @return the score multiplicator
     */
    public abstract double getScoreMultiplicator();
}
