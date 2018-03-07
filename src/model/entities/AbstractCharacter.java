package model.entities;

import model.entities.properties.Position;
import model.entities.properties.Shape;
import model.entities.properties.Velocity;

/**
 * This class factories the common methods between Spaceship's class and enemy's class.
 * 
 */
public abstract class AbstractCharacter extends AbstractEntity implements Character {

    private static final double MIN_LIFE = 0.0;

    private double life;
    private final double maxLife;
    private final double colissionDamage;
    private int counterElapsed;

    /**
     * 
     * @param position
     *            initial entity's position.
     * @param velocity
     *            initial entity's velocity.
     * @param shape
     *            initial entity's shape.
     * @param life
     *            initial entity's life.
     * @param maxLife
     *            maximum life that the entity can take on.
     * @param collisionDamage
     *            damage issued from the collision with other entity.
     */
    public AbstractCharacter(final Position position, final Velocity velocity, final Shape shape, 
            final double life, final double maxLife, final double collisionDamage) {
        super(position, velocity, shape);
        this.life = life;
        this.maxLife = maxLife;
        this.colissionDamage = collisionDamage;
        this.counterElapsed = 0;
    }

    @Override
    public double getLife() {
        return this.life;
    }

    @Override
    public void decreaseLife(final double decrease) {
        final double updateLife = this.life - decrease;
        this.life = updateLife > MIN_LIFE ? updateLife : MIN_LIFE;
    }

    @Override
    public void incrementLife(final double increment) {
        final double updateLife = this.life + increment;
        this.life = updateLife < this.maxLife ? updateLife : this.maxLife; 
    }

    @Override
    public double getCollisionDamage() {
        return this.colissionDamage;
    }

    /**
     * 
     * @return the sum of the elapsed.
     */
    protected int getCounterElapsed() {
        return this.counterElapsed;
    }

    /**
     * Set the variable 'counterElapsed'.
     * @param counterElapsed 
     *                  to set
     */
    protected void setCounterElapsed(final int counterElapsed) {
        this.counterElapsed = counterElapsed;
    }
}
