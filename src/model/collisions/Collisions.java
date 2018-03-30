package model.collisions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javafx.scene.shape.Shape;

import model.entities.Bullet;
import model.entities.BulletType;
import model.entities.Enemy;
import model.entities.Entity;
import model.entities.PowerUp;
import model.entities.Spaceship;
import model.utilities.Pair;

/**
 * 
 * Utility Class to handle collisions between Entities.
 *
 */
public final class Collisions {
    private static List<Entity> entities = new ArrayList<>();
    private static List<Pair<Entity, Entity>> detectedCollisions = new ArrayList<>();

    private Collisions() {

    }

    /**
     * 
     * @param entities
     *            the list of all game entities.
     */
    public static void checkCollisions(final List<Entity> entities) {
        Collisions.entities = entities;
        Collisions.detectCollisions();
        Collisions.manageCollisions();
    }

    /**
     * Detects the collisions between entities.
     */
    private static void detectCollisions() {

        for (int i = 0; i < Collisions.entities.size(); i++) {
            for (int j = i + 1; j < Collisions.entities.size(); j++) {

                if (Shape.intersect(Collisions.entities.get(j).getShape(), Collisions.entities.get(i).getShape())
                        .getBoundsInLocal().getWidth() != -1) {
                    Collisions.detectedCollisions
                            .add(new Pair<Entity, Entity>(Collisions.entities.get(j), Collisions.entities.get(i)));
                }
            }
        }
    }

    /**
     * Manage the detected collisions.
     */
    private static void manageCollisions() {
        Collisions.detectedCollisions.stream().forEach(collision -> {
            if (collision.getX() instanceof Spaceship || collision.getY() instanceof Spaceship) {
                Collisions.manageSpaceshipCollisions(new HashSet<>(Arrays.asList(collision.getX(), collision.getY())));

            } else if ((collision.getX() instanceof Bullet
                    && ((Bullet) collision.getX()).getBulletType().equals(BulletType.FRIENDLY))
                    || (collision.getY() instanceof Bullet
                            && ((Bullet) collision.getY()).getBulletType().equals(BulletType.FRIENDLY))) {

                Collisions.manageSpaceshipBulletsCollisions(
                        new HashSet<>(Arrays.asList(collision.getX(), collision.getY())));
            }
        });
    }

    /**
     * Manages the collisions between the Spaceship and one other game's entity.
     * 
     * @param collidingEntities
     *            a Set containing the Spaceship and an entity that collides with
     *            it.
     */
    private static void manageSpaceshipCollisions(final Set<Entity> collidingEntities) {

        final Spaceship spaceship = (Spaceship) collidingEntities.stream().filter(entity -> entity instanceof Spaceship)
                .iterator().next();
        collidingEntities.remove(spaceship);
        final Entity entity = collidingEntities.iterator().next();

        if (entity instanceof PowerUp) {
            spaceship.pickUpPowerUp(((PowerUp) entity).getType());
            Collisions.removeEntity(entity);
        } else if (entity instanceof Enemy) {
            spaceship.decreaseLife(((Enemy) entity).getCollisionDamage());
            if (((Enemy) entity).getLife() <= 0) {
                Collisions.removeEntity(entity);
            }
        } else if (entity instanceof Bullet && ((Bullet) entity).getBulletType().equals(BulletType.ENEMY)) {
            spaceship.decreaseLife(((Bullet) entity).getDamage());
            Collisions.removeEntity(entity);
        }
        Collisions.entities.set(Collisions.entities.indexOf(spaceship), spaceship);
    }

    /**
     * Manages the collisions between a bullet fired by the Spaceship and one other
     * game's entity.
     * 
     * @param collidingEntities
     *            a Set containing a bullet fired by the Spaceship and an entity
     *            that collides with it.
     */
    private static void manageSpaceshipBulletsCollisions(final Set<Entity> collidingEntities) {
        final Bullet spaceshipBullet = (Bullet) collidingEntities.stream().filter(
                entity -> entity instanceof Bullet && ((Bullet) entity).getBulletType().equals(BulletType.FRIENDLY))
                .iterator().next();
        collidingEntities.remove(spaceshipBullet);
        final Entity entity = collidingEntities.iterator().next();

        if (entity instanceof Bullet && ((Bullet) entity).getBulletType().equals(BulletType.ENEMY)) {
            Collisions.removeEntity(entity);
            Collisions.removeEntity(spaceshipBullet);
        } else if (entity instanceof Enemy) {
            ((Enemy) entity).decreaseLife(spaceshipBullet.getDamage());
            if (((Enemy) entity).getLife() <= 0) {
                Collisions.removeEntity(entity);
            }
            Collisions.removeEntity(spaceshipBullet);
        }

    }

    /**
     * Removes the entity from the entities list.
     * 
     * @param entity
     *            the entity to remove.
     */
    private static void removeEntity(final Entity entity) {
        Collisions.entities.remove(entity);
    }

    /**
     * 
     * @return the list of all remaining game entities.
     */
    public static List<Entity> getEntities() {
        return Collisions.entities;
    }
}
