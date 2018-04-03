package model.spawner;

import java.util.Collection;
import java.util.Optional;

import model.entities.Enemy;
import model.entities.Spaceship;
import model.factories.EnemyFactory;
import model.factories.EnemyFactoryImpl;

/**
 * 
 * Abstract state of the spawner.
 *
 */
public abstract class AbstractState implements State {

    private final Spaceship spaceship;

    private final EnemyFactory enemyFactory;

    /**
     * 
     * @param spaceship of the player.
     */
    public AbstractState(final Spaceship spaceship) {
        this.spaceship = spaceship;
        this.enemyFactory = new EnemyFactoryImpl();
    }

    /**
     * 
     * @return player's spaceship.
     */
    public Spaceship getSpaceship() {
        return spaceship;
    }

    /**
     * 
     * @return enemy factory.
     */
    public EnemyFactory getEnemyFactory() {
        return enemyFactory;
    }

    @Override
    public abstract Collection<Enemy> spawn();

    @Override
    public abstract boolean isStateEnded();

    @Override
    public abstract Optional<State> getNextState();

    @Override
    public abstract int getSpawnDelay();

}
