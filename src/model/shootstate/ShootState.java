package model.shootstate;

import java.util.List;

import model.entities.Bullet;
import model.entities.properties.Position;

/**
 * 
 * Encapsulates the behavior associated with a state.
 *
 */
public interface ShootState {

    /**
     * 
     * @param spaceshipPosition
     *          the spaceship's position.
     * @param bulletDamage
     *          the damage of the bullet.
     * @return list of the new bullets.
     */
    List<Bullet> shoot(Position spaceshipPosition, double bulletDamage);

}
