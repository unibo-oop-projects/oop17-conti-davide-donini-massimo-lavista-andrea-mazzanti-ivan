package model.spawner;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import javafx.scene.shape.Rectangle;
import model.entities.Enemy;
import model.entities.properties.PositionImpl;
import model.entities.Spaceship;
import model.entities.properties.VelocityImpl;

/**
 * 
 * State that spawns three debris.
 *
 */
public final class ThreeDebrisState extends AbstractState {

    private static final int SPAWN_DELAY = 2000;
    private static final int ENEMY_LIFE = 26;

    /**
     * 
     * @param gameWidth of the screen.
     * @param gameHeight of the screen.
     * @param spaceship of the player.
     */
    public ThreeDebrisState(final int gameWidth, final int gameHeight, final Spaceship spaceship) {
        super(gameWidth, gameHeight, spaceship);
    }

    @Override
    public Collection<Enemy> spawn() {
        final List<Enemy> enemies = new ArrayList<>();

        enemies.add(super.getEnemyFactory().createBasicPassive(new PositionImpl(super.getGameWidth(), super.getGameHeight()),
                new VelocityImpl(-0.5, -1), new Rectangle(super.getGameWidth(), super.getGameHeight(), 2, 2), ENEMY_LIFE));
        enemies.add(super.getEnemyFactory().createBasicPassive(new PositionImpl(super.getGameWidth() / 2, super.getGameHeight()),
                new VelocityImpl(0, -1), new Rectangle(super.getGameWidth() / 2, super.getGameHeight(), 2, 2), ENEMY_LIFE));
        enemies.add(super.getEnemyFactory().createBasicPassive(new PositionImpl(0, super.getGameHeight()),
                new VelocityImpl(0.5, -1), new Rectangle(0, super.getGameHeight(), 2, 2), ENEMY_LIFE));

        return enemies;
    }

    @Override
    public boolean isStateEnded() {
        return true;
    }

    @Override
    public Optional<State> getNextState() {
        return Optional.of(new DoubleLineState(super.getGameWidth(), super.getGameHeight(), super.getSpaceship()));
    }

    @Override
    public int getSpawnDelay() {
        return SPAWN_DELAY;
    }

}
