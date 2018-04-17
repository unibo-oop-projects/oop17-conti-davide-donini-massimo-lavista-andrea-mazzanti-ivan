package model.entities.boss;

import java.util.Optional;

import model.entities.Spaceship;
import model.factories.EnemyFactory;

/**
 * 
 * Third boss's phase.
 *
 */
public final class PhaseThree extends AbstractPhase {

    /**
     * @param spaceship
     *          of the player.
     * @param enemyFactory .
     */
    public PhaseThree(final Spaceship spaceship, final EnemyFactory enemyFactory) {
        super(spaceship, enemyFactory);
    }

    @Override
    public Optional<Phase> getNextPhase() {
        return Optional.empty();
    }

}
