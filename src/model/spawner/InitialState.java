package model.spawner;

import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;

import javafx.scene.shape.Rectangle;
import model.entities.Enemy;
import model.entities.Spaceship;
import model.entities.properties.VelocityImpl;

/**
 * 
 * Initial state of the spawner.
 *
 */
public final class InitialState extends AbstractState {

    private static final double SIDE = 30.0;
    private static final int SPAWN_DELAY = 2000;
    private static final int ENEMY_LIFE = 26;

    /**
     * 
     * @param width of the screen.
     * @param height of the screen.
     * @param spaceship of the player.
     */
    public InitialState(final int width, final int height, final Spaceship spaceship) {
        super(width, height, spaceship);
    }

    @Override
    public Collection<Enemy> spawn() {
        return Arrays.asList(super.getEnemyFactory().createBasicPassive(
                new VelocityImpl(0, 100), new Rectangle(super.getGameWidth() / 2, 0 - SIDE / 2, SIDE, SIDE), ENEMY_LIFE));
    }

    @Override
    public boolean isStateEnded() {
        return true;
    }

    @Override
    public Optional<State> getNextState() {
        return Optional.of(new ThreeDebrisState(super.getGameWidth(), super.getGameHeight(), super.getSpaceship()));
    }

    @Override
    public int getSpawnDelay() {
        return SPAWN_DELAY;
    }

}
