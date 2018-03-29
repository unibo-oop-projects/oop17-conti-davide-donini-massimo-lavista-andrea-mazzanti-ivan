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
 * State that spawns five kamikaze enemies.
 *
 */
public class FiveKamikazeState extends AbstractState {

    private static final int SPAWN_DELAY = 1500;
    private static final int ENEMY_LIFE = 50;
    private static final double PROPORTION = 1 / 5;
    private static final int KAMIKAZE_NUMBER = 5;

    /**
     * 
     * @param width of the screen.
     * @param height of the screen.
     * @param spaceship of the player.
     */
    public FiveKamikazeState(final int width, final int height, final Spaceship spaceship) {
        super(width, height, spaceship);
    }

    @Override
    public final Collection<Enemy> spawn() {
        final List<Enemy> enemies = new ArrayList<>();

        for (int i = 1; i <= KAMIKAZE_NUMBER; i++) {
            enemies.add(super.getEnemyFactory().createKamikaze(super.getEnemyFactory().createBasicPassive(
                    new PositionImpl(super.getGameWidth() * PROPORTION * i, super.getGameHeight()), new VelocityImpl(0, -1), 
                    new Rectangle(super.getGameWidth() * PROPORTION * i, super.getGameHeight(), 2, 2), 
                    ENEMY_LIFE), super.getSpaceship()));
        }

        return enemies;
    }

    @Override
    public final boolean isStateEnded() {
        return true;
    }

    @Override
    public final Optional<State> getNextState() {
        //todo
        return Optional.of(new FiveKamikazeState(super.getGameWidth(), super.getGameHeight(), super.getSpaceship()));
    }

    @Override
    public final int getSpawnDelay() {
        return SPAWN_DELAY;
    }

}
