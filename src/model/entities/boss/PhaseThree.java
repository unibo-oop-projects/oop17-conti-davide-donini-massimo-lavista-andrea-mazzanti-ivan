package model.entities.boss;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.entities.Bullet;
import model.entities.Spaceship;
import model.factories.EnemyFactory;

/**
 * 
 * Third boss's phase.
 *
 */
public final class PhaseThree implements Phase {

    /**
     * @param spaceship
     *          of the player.
     * @param enemyFactory .
     */
    public PhaseThree(final Spaceship spaceship, final EnemyFactory enemyFactory) {
        // TODO Auto-generated constructor stub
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
        return Optional.empty();
    }

}
