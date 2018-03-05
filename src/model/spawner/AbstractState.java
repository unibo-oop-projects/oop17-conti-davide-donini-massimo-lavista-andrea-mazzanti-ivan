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

    private final int gameWidth;
    private final int gameHeight;
    private final Spaceship spaceship;

    private final EnemyFactory enemyFactory;

    /**
     * 
     * @param width of the screen.
     * @param height of the screen.
     * @param spaceship of the player.
     */
    public AbstractState(final int width, final int height, final Spaceship spaceship) {
        this.gameWidth = width;
        this.gameHeight = height;
        this.spaceship = spaceship;
        this.enemyFactory = new EnemyFactoryImpl();
    }

    /**
     * 
     * @return game width.
     */
    public int getGameWidth() {
        return gameWidth;
    }

    /**
     * 
     * @return game height.
     */
    public int getGameHeight() {
        return gameHeight;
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
