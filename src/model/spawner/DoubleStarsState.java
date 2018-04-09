package model.spawner;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import javafx.scene.shape.Circle;
import model.ModelImpl;
import model.entities.Enemy;
import model.entities.Spaceship;
import model.entities.properties.VelocityImpl;

/**
 * 
 * State that spawns two star shooting enemies, one each side.
 *
 */
public final class DoubleStarsState extends AbstractState {

    private static final int SPAWN_DELAY = 2500;
    private static final int ENEMY_LIFE = 130;
    private static final double PROPORTION = 1.0 / 2.5;
    private static final int ENEMY_RADIUS = 80;
    private static final int ENEMY_SPEED = 50;
    private static final int FIRE_RATE = 900;
    private static final int STOP_TIME = 3000;

    /**
     * 
     * @param spaceship
     *            of the player.
     */
    public DoubleStarsState(final Spaceship spaceship) {
        super(spaceship);
    }

    @Override
    public Collection<Enemy> spawn() {
        final List<Enemy> enemies = new ArrayList<>();

        enemies.add(super.getEnemyFactory().createStopEnemy(super.getEnemyFactory()
                .createStarShootEnemy(super.getEnemyFactory().createBasicActive(new VelocityImpl(ENEMY_SPEED, 0),
                        new Circle(-ENEMY_RADIUS, PROPORTION * ModelImpl.GAME_HEIGHT, ENEMY_RADIUS), ENEMY_LIFE,
                        FIRE_RATE)),
                STOP_TIME));
        enemies.add(
                super.getEnemyFactory()
                        .createStopEnemy(super.getEnemyFactory().createStarShootEnemy(
                                super.getEnemyFactory().createBasicActive(new VelocityImpl(-ENEMY_SPEED, 0),
                                        new Circle(ModelImpl.GAME_WIDTH + ENEMY_RADIUS,
                                                PROPORTION * ModelImpl.GAME_HEIGHT, ENEMY_RADIUS),
                                        ENEMY_LIFE, FIRE_RATE)),
                                STOP_TIME));

        return enemies;
    }

    @Override
    public boolean isStateEnded() {
        return true;
    }

    @Override
    public Optional<State> getNextState() {
        // todo
        return Optional.of(new DoubleStarsState(super.getSpaceship()));
    }

    @Override
    public int getSpawnDelay() {
        return SPAWN_DELAY;
    }

}
