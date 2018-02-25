package model.entities;

import java.util.Collection;

/**
 * 
 * Decorator that made an enemy stop after a certain number of milliseconds.
 *
 */
public class StopEnemy implements Enemy, Shooter {

    private final Enemy enemy;
    private int timeBeforeStop;

    /**
     * 
     * @param enemy
     *           decorated.
     * @param timeBeforeStop .
     */
    public StopEnemy(final Enemy enemy, final int timeBeforeStop) {
        this.enemy = enemy;
        this.timeBeforeStop = timeBeforeStop;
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
        return this.getShape();
    }

    @Override
    public void setPosition(final Position position) {
        this.enemy.setPosition(position);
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
    public void updatePosition(final int time) {
        if (this.timeBeforeStop > 0) {
            this.timeBeforeStop -= time;
            if (this.timeBeforeStop <= 0) {
                this.setVelocity(new VelocityImpl(0, 0));
            }
        }
        this.enemy.updatePosition(time);
    }

    @Override
    public Collection<Bullet> shoot() {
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
    public boolean canShoot() {
        if (this.enemy instanceof ActiveEnemy) {
            return ((ActiveEnemy) this.enemy).canShoot();
        }
        return false;
    }

}
