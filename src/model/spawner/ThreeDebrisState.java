package model.spawner;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import javafx.scene.shape.Circle;
import model.entities.Enemy;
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
    private static final int ENEMY_SPEED_X = 50;
    private static final int ENEMY_SPEED_Y = 100;
    private static final double RADIUS = 15.0;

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

        enemies.add(super.getEnemyFactory().createBasicPassive(
                new VelocityImpl(-ENEMY_SPEED_X, ENEMY_SPEED_Y), new Circle(super.getGameWidth(), 0, RADIUS), ENEMY_LIFE));
        enemies.add(super.getEnemyFactory().createBasicPassive(
                new VelocityImpl(0, ENEMY_SPEED_Y), new Circle(super.getGameWidth() / 2, 0, RADIUS), ENEMY_LIFE));
        enemies.add(super.getEnemyFactory().createBasicPassive(
                new VelocityImpl(ENEMY_SPEED_X, ENEMY_SPEED_Y), new Circle(0, 0, RADIUS), ENEMY_LIFE));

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
