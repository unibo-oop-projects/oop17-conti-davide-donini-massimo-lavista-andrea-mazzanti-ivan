package model.spawner;

import java.util.Collection;
import java.util.Optional;

import model.entities.Enemy;
import model.entities.Spaceship;

/**
 * 
 * The spawner for enemies.
 * 
 */
public final class EnemySpawnerState implements Spawner {

    private static final int INITIAL_SPAWN_TIME = 3000;

    private int spawnDelay;
    private int enemySpawned;
    private int timeElapsed;

    private Optional<State> state;

    /**
     * 
     * @param width of the screen.
     * @param height of the screen.
     * @param spaceship of the player.
     */
    public EnemySpawnerState(final int width, final int height, final Spaceship spaceship) {
        this.spawnDelay = INITIAL_SPAWN_TIME;
        this.enemySpawned = 0;
        this.timeElapsed = 0;
        this.state = Optional.of(new InitialState(width, height, spaceship));
    }

    @Override
    public void update(final int elapsed) {
        this.timeElapsed += elapsed;
    }

    @Override
    public boolean canSpawn() {
        return this.timeElapsed >= this.spawnDelay && this.state.isPresent();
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
        final Collection<Enemy> enemies = this.state.get().spawn();
        this.enemySpawned += enemies.size();

        if (this.state.get().isStateEnded()) {
            this.state = this.state.get().getNextState();
        }

        this.setSpawnDelay(this.state.get().getSpawnDelay());

        return enemies;
    }

}
