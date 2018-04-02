package model.spawner;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import javafx.scene.shape.Rectangle;
import model.entities.Enemy;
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
    private static final double PROPORTION = 1.0 / 6.0;
    private static final int KAMIKAZE_NUMBER = 5;
    private static final int KAMIKAZE_DIMENSION = 30;
    private static final int ENEMY_SPEED = 150;

    private int n;

    /**
     * 
     * @param width of the screen.
     * @param height of the screen.
     * @param spaceship of the player.
     */
    public FiveKamikazeState(final int width, final int height, final Spaceship spaceship) {
        super(width, height, spaceship);
        this.n = 0;
    }

    @Override
    public final Collection<Enemy> spawn() {
        final List<Enemy> enemies = new ArrayList<>();
        this.n++;

        for (int i = 1; i <= KAMIKAZE_NUMBER; i++) {
            enemies.add(super.getEnemyFactory().createKamikaze(super.getEnemyFactory().createBasicPassive(
                    new VelocityImpl(0, ENEMY_SPEED), 
                    new Rectangle(PROPORTION * i * super.getGameWidth(), 0 - KAMIKAZE_DIMENSION / 2, KAMIKAZE_DIMENSION, KAMIKAZE_DIMENSION), 
                    ENEMY_LIFE), super.getSpaceship()));
        }

        return enemies;
    }

    @Override
    public final boolean isStateEnded() {
        return this.n == 3;
    }

    @Override
    public final Optional<State> getNextState() {
        //todo
        return Optional.of(new ObliqueAimEnemies(super.getGameWidth(), super.getGameHeight(), super.getSpaceship()));
    }

    @Override
    public final int getSpawnDelay() {
        if (this.n == 3) {
            return SPAWN_DELAY * 2;
        }
        return SPAWN_DELAY;
    }

}
