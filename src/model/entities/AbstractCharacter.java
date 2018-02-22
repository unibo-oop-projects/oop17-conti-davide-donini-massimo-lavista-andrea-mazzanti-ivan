package model.entities;

/**
 * This class factories the common methods between Spaceship's class and enemy's class.
 * 
 */
public abstract class AbstractCharacter extends AbstractEntity implements Character {

    private static final double MIN_LIFE = 0.0;

    private double life;
    private final double maxLife;
    private final double colissionDamage;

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
    }

    @Override
    public final double getLife() {
        return this.life;
    }

    @Override
    public final void decreaseLife(final double decrease) {
        final double updateLife = this.life - this.computeLife();
        this.life = updateLife > MIN_LIFE ? updateLife : MIN_LIFE;
    }

    @Override
    public final void incrementLife(final double increment) {
        final double updateLife = this.life + this.computeLife();
        this.life = updateLife < this.maxLife ? updateLife : this.maxLife; 
    }

    /**
     * @return the new life
     */
    protected abstract double computeLife();

    @Override
    public final double getCollisionDamage() {
        return this.colissionDamage;
    }

}
