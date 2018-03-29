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
 * State that spawns two line of enemies: the first from right, the second from left.
 *
 */
public final class DoubleLineState extends AbstractState {

    private static final int FIRE_RATE = 700;
    private static final int NEXT_DELAY = 2000;
    private static final int SPAWN_DELAY = 350;
    private static final int ENEMY_LIFE = 26;
    private static final int ENEMY_LINE = 7;
    private static final double PROPORTION_Y = 4 / 5;

    private int enemiesSpawned;
    /**
     * 
     * @param width of the screen.
     * @param height of the screen.
     * @param spaceship of the player.
     */
    public DoubleLineState(final int width, final int height, final Spaceship spaceship) {
        super(width, height, spaceship);
        this.enemiesSpawned = 0;
    }

    @Override
    public Collection<Enemy> spawn() {
        this.enemiesSpawned++;
        if (this.enemiesSpawned <= ENEMY_LINE) {
            return Arrays.asList(super.getEnemyFactory().createBasicActive(new PositionImpl(super.getGameWidth(), super.getGameHeight() * PROPORTION_Y), 
                    new VelocityImpl(-1, 0), new Circle(super.getGameWidth(), super.getGameHeight() * PROPORTION_Y, 2.0), ENEMY_LIFE, FIRE_RATE));
        } else {
            return Arrays.asList(super.getEnemyFactory().createBasicActive(new PositionImpl(0, super.getGameHeight() * PROPORTION_Y), 
                    new VelocityImpl(1, 0), new Circle(0, super.getGameHeight() * PROPORTION_Y, 2.0), ENEMY_LIFE, FIRE_RATE));
        }
    }

    @Override
    public boolean isStateEnded() {
        return this.enemiesSpawned >= ENEMY_LINE * 2;
    }

    @Override
    public Optional<State> getNextState() {
        // TODO Auto-generated method stub
        return Optional.of(new FiveKamikazeState(super.getGameWidth(), super.getGameHeight(), super.getSpaceship()));
    }

    @Override
    public int getSpawnDelay() {
        return this.enemiesSpawned == ENEMY_LINE * 2 ? NEXT_DELAY : SPAWN_DELAY;
    }

}
