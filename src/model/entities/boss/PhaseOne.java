package model.entities.boss;

import java.util.Optional;
import java.util.stream.IntStream;

import javafx.scene.shape.Circle;
import model.ModelImpl;
import model.entities.Spaceship;
import model.entities.properties.VelocityImpl;
import model.factories.EnemyFactory;

/**
 * 
 * First boss's phase.
 *
 */
public final class PhaseOne extends AbstractPhase {

    private static final int AIM_SUBORDINATE = 5;
    private static final int SUBORDINATE_RADIUS = 1;
    private static final double AIM_PROPORTION = 1.0 / 6.0;
    private static final double PROPORTION = 1.0 / 6.0;
    private static final int FIRE_RATE = 800;

    /**
     * 
     * @param spaceship
     *            of the player.
     * @param enemyFactory
     *            .
     */
    public PhaseOne(final Spaceship spaceship, final EnemyFactory enemyFactory) {
        super(spaceship, enemyFactory);

        super.getSubordinateEnemies().add(enemyFactory.createAimEnemy(new VelocityImpl(0, 0),
                new Circle(ModelImpl.GAME_WIDTH / 2, ModelImpl.GAME_HEIGHT * PROPORTION, 1), 1, 1, spaceship));

        IntStream.iterate(1, i -> ++i).limit(AIM_SUBORDINATE).forEach(i -> {
            super.getSubordinateEnemies().add(enemyFactory.createAimEnemy(new VelocityImpl(0, 0),
                    new Circle(-SUBORDINATE_RADIUS, AIM_PROPORTION * i * ModelImpl.GAME_HEIGHT, SUBORDINATE_RADIUS), 1,
                    1, spaceship));
            super.getSubordinateEnemies()
                    .add(enemyFactory
                            .createAimEnemy(new VelocityImpl(0, 0),
                                    new Circle(ModelImpl.GAME_WIDTH + SUBORDINATE_RADIUS,
                                            AIM_PROPORTION * i * ModelImpl.GAME_HEIGHT, SUBORDINATE_RADIUS),
                                    1, 1, spaceship));
        });
    }

    @Override
    public Optional<Phase> getNextPhase() {
        return Optional.of(new PhaseTwo(super.getSpaceship(), super.getEnemyFactory()));
    }

    @Override
    public int getPhaseFireRate() {
        return FIRE_RATE;
    }

}
