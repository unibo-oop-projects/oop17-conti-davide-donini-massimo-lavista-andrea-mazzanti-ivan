package model.entities.boss;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import javafx.scene.shape.Circle;
import model.ModelImpl;
import model.entities.ActiveEnemy;
import model.entities.Bullet;
import model.entities.Spaceship;
import model.entities.properties.VelocityImpl;
import model.factories.EnemyFactory;

/**
 * 
 * Second boss's phase.
 *
 */
public final class PhaseTwo implements Phase {

    private final List<ActiveEnemy> subordinateEnemies;
    private final Spaceship spaceship;
    private final EnemyFactory enemyFactory;

    /**
     * @param spaceship
     *          of the player.
     * @param enemyFactory .
     */
    public PhaseTwo(final Spaceship spaceship, final EnemyFactory enemyFactory) {
        this.spaceship = spaceship;
        this.enemyFactory = enemyFactory;

        this.subordinateEnemies = Arrays.asList(enemyFactory.createStarShootEnemy(enemyFactory.createAimEnemy(
                new VelocityImpl(0, 0), new Circle(ModelImpl.GAME_WIDTH / 2, ModelImpl.GAME_HEIGHT / 2, 1), 1, 1, spaceship)));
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
        return Optional.of(new PhaseThree(this.spaceship, this.enemyFactory));
    }

}
