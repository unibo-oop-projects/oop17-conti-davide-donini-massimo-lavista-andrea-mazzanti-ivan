package model.spawner;

import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;

import javafx.scene.shape.Circle;
import model.entities.Enemy;
import model.entities.properties.PositionImpl;
import model.entities.Spaceship;
import model.entities.properties.VelocityImpl;

/**
 * 
 * Initial state of the spawner.
 *
 */
public final class InitialState extends AbstractState {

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
        return Arrays.asList(super.getEnemyFactory().createBasicPassive(new PositionImpl(super.getGameWidth() / 2, super.getGameHeight()),
                new VelocityImpl(0, -1), new Circle(super.getGameWidth() / 2, super.getGameHeight(), 2.0), ENEMY_LIFE));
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
