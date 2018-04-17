package model.entities.boss;

import java.util.Optional;

import javafx.scene.shape.Circle;
import model.ModelImpl;
import model.entities.Spaceship;
import model.entities.properties.VelocityImpl;
import model.factories.EnemyFactory;

/**
 * 
 * Second boss's phase.
 *
 */
public final class PhaseTwo extends AbstractPhase {

    /**
     * @param spaceship
     *          of the player.
     * @param enemyFactory .
     */
    public PhaseTwo(final Spaceship spaceship, final EnemyFactory enemyFactory) {
        super(spaceship, enemyFactory);

        super.getSubordinateEnemies().add(enemyFactory.createStarShootEnemy(enemyFactory.createAimEnemy(
                new VelocityImpl(0, 0), new Circle(ModelImpl.GAME_WIDTH / 2, ModelImpl.GAME_HEIGHT / 2, 1), 1, 1, spaceship)));
    }

    @Override
    public Optional<Phase> getNextPhase() {
        return Optional.of(new PhaseThree(super.getSpaceship(), super.getEnemyFactory()));
    }

}
