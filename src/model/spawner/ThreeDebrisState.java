package model.spawner;

import java.util.Collection;
import java.util.Optional;

import model.entities.Enemy;
import model.entities.Spaceship;

/**
 * 
 * State that spawns three debris.
 *
 */
public class ThreeDebrisState extends AbstractState {

    /**
     * 
     * @param gameWidth of the screen.
     * @param gameHeight of the screen.
     * @param spaceship of the player.
     */
    public ThreeDebrisState(final int gameWidth, final int gameHeight, final Spaceship spaceship) {
        super(gameWidth, gameHeight, spaceship);
    }

    @Override
    public Collection<Enemy> spawn() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean isStateEnded() {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public Optional<State> getNextState() {
        // TODO Auto-generated method stub
        return Optional.empty();
    }

    @Override
    public int getSpawnDelay() {
        // TODO Auto-generated method stub
        return 0;
    }

}
