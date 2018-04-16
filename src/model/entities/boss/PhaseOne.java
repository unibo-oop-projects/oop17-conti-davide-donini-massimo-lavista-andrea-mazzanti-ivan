package model.entities.boss;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

import javafx.scene.shape.Circle;
import model.ModelImpl;
import model.entities.ActiveEnemy;
import model.entities.Bullet;
import model.entities.Spaceship;
import model.entities.properties.VelocityImpl;
import model.factories.EnemyFactory;
import model.factories.EnemyFactoryImpl;

/**
 * 
 * First boss's phase.
 *
 */
public final class PhaseOne implements Phase {

    private static final int AIM_SUBORDINATE = 5;
    private static final int SUBORDINATE_RADIUS = 1;
    private static final double AIM_PROPORTION = 1.0 / 6.0;
    private static final double PROPORTION = 1.0 / 5.0;

    private final List<ActiveEnemy> subordinateEnemies;
    private final EnemyFactory enemyFactory;
    private final Spaceship spaceship;

    /**
     * 
     * @param spaceship
     *            of the player.
     */
    public PhaseOne(final Spaceship spaceship) {

        this.spaceship = spaceship;
        this.enemyFactory = new EnemyFactoryImpl();
        this.subordinateEnemies = Arrays.asList(this.enemyFactory.createAimEnemy(new VelocityImpl(0, 0),
                new Circle(ModelImpl.GAME_WIDTH / 2, ModelImpl.GAME_HEIGHT / PROPORTION, 1), 1, 1, spaceship));

        IntStream.iterate(1, i -> ++i).limit(AIM_SUBORDINATE).forEach(i -> {
            this.subordinateEnemies.add(this.enemyFactory.createAimEnemy(new VelocityImpl(0, 0),
                    new Circle(-SUBORDINATE_RADIUS, AIM_PROPORTION * i * ModelImpl.GAME_HEIGHT, SUBORDINATE_RADIUS), 1,
                    1, spaceship));
            this.subordinateEnemies
                    .add(this.enemyFactory
                            .createAimEnemy(new VelocityImpl(0, 0),
                                    new Circle(ModelImpl.GAME_WIDTH + SUBORDINATE_RADIUS,
                                            AIM_PROPORTION * i * ModelImpl.GAME_HEIGHT, SUBORDINATE_RADIUS),
                                    1, 1, spaceship));
        });
    }

    @Override
    public List<Bullet> shoot() {
        final List<Bullet> bullets = new ArrayList<>();

        this.subordinateEnemies.stream().forEach(e -> {
            bullets.addAll(e.shoot());
        });

        return bullets;
    }

    @Override
    public Optional<Phase> getNextPhase() {
        return Optional.of(new PhaseTwo(this.spaceship, this.enemyFactory));
    }

}
