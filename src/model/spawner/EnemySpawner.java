package model.spawner;

import java.util.Collection;

import model.entities.Enemy;
import model.factories.EnemyFactory;
import model.factories.EnemyFactoryImpl;

/**
 * 
 * The spawner for enemies.
 * 
 */
public class EnemySpawner implements Spawner {

    private static final int INITIAL_SPAWN_TIME = 3000;
    private final int gameWidth;
    private final int gameHeight;

    private int spawnDelay;
    private int enemySpawned;
    private int timeElapsed;

    private final EnemyFactory enemyFactory;

    /**
     * 
     * @param width of the screen.
     * @param height of the screen.
     */
    public EnemySpawner(final int width, final int height) {
        this.gameWidth = width;
        this.gameHeight = height;
        this.spawnDelay = INITIAL_SPAWN_TIME;
        this.enemySpawned = 0;
        this.timeElapsed = 0;
        this.enemyFactory = new EnemyFactoryImpl();
    }

    @Override
    public void update(final int elapsed) {
        this.timeElapsed += elapsed;
    }

    @Override
    public boolean canSpawn() {
        return this.timeElapsed >= this.spawnDelay;
    }

    @Override
    public void setSpawnDelay(final int delay) {
        this.spawnDelay = delay;
    }

    @Override
    public Collection<Enemy> spawn() {
        this.timeElapsed = 0;
        return null;
    }

    @Override
    public int getEnemySpawned() {
        return this.enemySpawned;
    }

}
