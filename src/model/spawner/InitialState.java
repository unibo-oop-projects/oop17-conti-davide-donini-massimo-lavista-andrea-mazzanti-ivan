package model.spawner;

import java.util.Arrays;
import java.util.Collection;

import model.entities.Circle;
import model.entities.Enemy;
import model.entities.PositionImpl;
import model.entities.VelocityImpl;
import model.factories.EnemyFactory;
import model.factories.EnemyFactoryImpl;

/**
 * 
 * Initial state of the spawner.
 *
 */
public final class InitialState implements State {

    private static final int SPAWN_DELAY = 2000;
    private static final int ENEMY_LIFE = 26;

    private final int gameWidth;
    private final int gameHeight;

    private final EnemyFactory enemyFactory;

    /**
     * 
     * @param width of the screen.
     * @param height of the screen.
     */
    public InitialState(final int width, final int height) {
        this.gameWidth = width;
        this.gameHeight = height;
        this.enemyFactory = new EnemyFactoryImpl();
    }

    @Override
    public Collection<Enemy> spawn() {
        return Arrays.asList(enemyFactory.createBasicPassive(new PositionImpl(gameWidth / 2, gameHeight),
                new VelocityImpl(0, -1), new Circle(2), ENEMY_LIFE, ENEMY_LIFE, 1));
    }

    @Override
    public boolean isStateEnded() {
        return true;
    }

    @Override
    public State getNextState() {
        //return new ThreeDebrisState();
        return null;
    }

    @Override
    public int getSpawnDelay() {
        return SPAWN_DELAY;
    }

}
