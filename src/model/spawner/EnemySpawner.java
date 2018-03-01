package model.spawner;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import model.entities.Circle;
import model.entities.Enemy;
import model.entities.PositionImpl;
import model.entities.VelocityImpl;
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
    public int getEnemySpawned() {
        return this.enemySpawned;
    }

    @Override
    public Collection<Enemy> spawn() {
        this.timeElapsed = 0;
        final List<Enemy> enemies = new ArrayList<>();
        int i = 1;

        if (this.getEnemySpawned() < 1) {
            enemies.add(enemyFactory.createBasicPassive(new PositionImpl(gameWidth / 2, gameHeight), new VelocityImpl(0, -1), 
                    new Circle(2), 26, 26, 1));
            this.enemySpawned++;
            this.setSpawnDelay(2000);
        } else if (this.getEnemySpawned() < 4) {
            enemies.add(enemyFactory.createBasicPassive(new PositionImpl(gameWidth / i, gameHeight), new VelocityImpl(-2.5 + i, -1), 
                    new Circle(2), 26, 26, 1));
            this.enemySpawned++;
            i++;
            if (i == 3) {
                this.setSpawnDelay(2000);
            } else {
                this.setSpawnDelay(200);
            }
        }


        return enemies;
    }

}
