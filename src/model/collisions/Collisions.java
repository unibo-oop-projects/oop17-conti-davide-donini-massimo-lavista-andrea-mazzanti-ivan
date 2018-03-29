package model.collisions;

import java.util.List;

import javafx.scene.shape.Shape;

import model.entities.Bullet;
import model.entities.BulletType;
import model.entities.Enemy;
import model.entities.Entity;
import model.entities.PowerUp;
import model.entities.Spaceship;

/**
 * 
 * Utility Class to handle collisions between Entities.
 *
 */
public final class Collisions {

    private static boolean collision;

    private Collisions() {

    }

    /**
     * Check collisions between Game Entities.
     * 
     * @param spaceship
     *            the Spaceship controlled by the User.
     * @param shoots
     *            the list of the Spaceship's shoots.
     * @param entities
     *            the list of the others game entities.
     */
    public static void checkCollisions(final Spaceship spaceship, final List<Bullet> shoots,
            final List<Entity> entities) {

        checkSpaceShipCollisions(spaceship, entities);
        checkShootsCollisions(shoots, entities);

    }

    /**
     * Checks collisions between the Spaceship and the others game entities except
     * the Spaceship's shoots.
     * 
     * @param spaceship
     *            the Spaceship controlled by the User.
     * @param entities
     *            the list of the others game entities.
     */
    private static void checkSpaceShipCollisions(final Spaceship spaceship, final List<Entity> entities) {
        entities.stream().forEach(entity -> {

            final Shape intersect = Shape.intersect(spaceship.getShape(), entity.getShape());

            if (intersect.getBoundsInLocal().getWidth() != -1) {

                manageSpaceShipCollisions(spaceship, entity);

                if (entity instanceof Enemy && ((Enemy) entity).getLife() <= 0) {
                    entities.remove(entity);
                } else if (!(entity instanceof Enemy)) {
                    entities.remove(entity);
                }
            }
        });

        if (spaceship.getLife() <= 0) {
            // TODO: GameOver
        }
    }

    /**
     * Manage the verified collisions between the SpaceShip and the others Game
     * Entities.
     * 
     * @param spaceship
     *            the Spaceship controlled by the User.
     * @param entity
     *            the list of the others game entities.
     */
    private static void manageSpaceShipCollisions(final Spaceship spaceship, final Entity entity) {

        if (entity instanceof Bullet) {
            if (((Bullet) entity).getBulletType().equals(BulletType.ENEMY)) {
                spaceship.decreaseLife(((Bullet) entity).getDamage());
            }
        } else if (entity instanceof PowerUp) {
            spaceship.pickUpPowerUp(((PowerUp) entity).getType());
        } else if (entity instanceof Enemy) {
            spaceship.decreaseLife(((Enemy) entity).getCollisionDamage());
            ((Enemy) entity).decreaseLife(spaceship.getCollisionDamage());
        }
    }

    /**
     * Check the collisions between the SpaceShip's bullets and the other Game
     * Entities.
     * 
     * @param shoots
     *            the list of the Spaceship's bullets.
     * @param entity
     *            the list of the others game entities.
     */

    private static void checkShootsCollisions(final List<Bullet> shoots, final List<Entity> entities) {

        entities.stream().forEach(entity -> {
            collision = false;

            shoots.stream().forEach(shot -> {

                final Shape intersectBullet = Shape.intersect(shot.getShape(), entity.getShape());

                if (intersectBullet.getBoundsInLocal().getWidth() != -1) {
                    collision = true;
                    if (entity instanceof Enemy) {
                        ((Enemy) entity).decreaseLife(shot.getDamage());
                    }
                    shoots.remove(shot);
                }
            });

            if (collision && entity instanceof Bullet && ((Bullet) entity).getBulletType().equals(BulletType.ENEMY)) {
                entities.remove(entity);
            }

            if (entity instanceof Enemy && ((Enemy) entity).getLife() <= 0) {
                entities.remove(entity);
            }
        });
    }

}
