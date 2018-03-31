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

    private static Spaceship spaceship;
    private static List<Enemy> enemies;
    private static List<PowerUp> powerup;
    private static List<Bullet> bullets;
    private static List<Pair<Entity, Entity>> detectedCollisions;

    private Collisions() {

    }

    /**
     * 
     * @param spaceship
     *            the Spaceship controlled by the Player.
     * @param bullets
     *            the list of every bullet.
     * @param enemies
     *            the list of the enemies.
     * @param powerup
     *            the list of the power up.
     */
    public static void checkCollisions(final Spaceship spaceship, final List<Bullet> bullets, final List<Enemy> enemies,
            final List<PowerUp> powerup) {

        Collisions.detectedCollisions = new ArrayList<>();
        Collisions.spaceship = spaceship;
        Collisions.enemies = enemies;
        Collisions.powerup = powerup;
        Collisions.bullets = bullets;

        Collisions.detectSpaceshipCollisions();
        Collisions.detectSpaceshipBuletsCollisions();
        Collisions.manageCollisions();
    }

    /**
     * Detects the collisions between the Spaceship and the others game entities.
     */
    private static void detectSpaceshipCollisions() {

        Collisions.powerup.stream().forEach(powerup -> {
            if (Shape.intersect(powerup.getShape(), Collisions.spaceship.getShape()).getBoundsInLocal()
                    .getWidth() != -1) {
                Collisions.detectedCollisions.add(new Pair<Entity, Entity>(Collisions.spaceship, powerup));
            }
        });

        Collisions.enemies.stream().forEach(enemy -> {
            if (Shape.intersect(enemy.getShape(), Collisions.spaceship.getShape()).getBoundsInLocal()
                    .getWidth() != -1) {
                Collisions.detectedCollisions.add(new Pair<Entity, Entity>(Collisions.spaceship, enemy));
            }
        });

        Collisions.bullets.stream().filter(bullet -> bullet.getBulletType().equals(BulletType.ENEMY))
                .forEach(bullet -> {
                    if (Shape.intersect(bullet.getShape(), Collisions.spaceship.getShape()).getBoundsInLocal()
                            .getWidth() != -1) {
                        Collisions.detectedCollisions.add(new Pair<Entity, Entity>(Collisions.spaceship, bullet));
                    }
                });

    }

    /**
     * Detects collisions between the bullets fired by the Spaceship and the enemy
     * entities.
     */
    private static void detectSpaceshipBuletsCollisions() {
        Collisions.bullets.stream().filter(bullet -> bullet.getBulletType().equals(BulletType.FRIENDLY))
                .forEach(bullet -> {
                    Collisions.enemies.stream().forEach(enemy -> {
                        if (Shape.intersect(bullet.getShape(), enemy.getShape()).getBoundsInLocal().getWidth() != -1) {
                            Collisions.detectedCollisions.add(new Pair<Entity, Entity>(bullet, enemy));
                        }
                    });
                });

        Collisions.bullets.stream().filter(bullet -> bullet.getBulletType().equals(BulletType.FRIENDLY))
                .forEach(bullet -> {
                    Collisions.bullets.stream().filter(bullete -> bullete.getBulletType().equals(BulletType.ENEMY))
                            .forEach(bullete -> {
                                if (Shape.intersect(bullet.getShape(), bullete.getShape()).getBoundsInLocal()
                                        .getWidth() != -1) {
                                    Collisions.detectedCollisions.add(new Pair<Entity, Entity>(bullet, bullete));
                                }
                            });
                });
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
            Collisions.powerup.remove(entity);
        } else if (entity instanceof Enemy) {
            spaceship.decreaseLife(((Enemy) entity).getCollisionDamage());
            ((Enemy) entity).decreaseLife(spaceship.getCollisionDamage());
            if (((Enemy) entity).getLife() <= 0) {
                Collisions.enemies.remove(entity);
            }
        } else if (entity instanceof Bullet && ((Bullet) entity).getBulletType().equals(BulletType.ENEMY)) {
            spaceship.decreaseLife(((Bullet) entity).getDamage());
            Collisions.bullets.remove(entity);
        }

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
            Collisions.bullets.remove(entity);
            Collisions.bullets.remove(spaceshipBullet);
        } else if (entity instanceof Enemy) {
            ((Enemy) entity).decreaseLife(spaceshipBullet.getDamage());
            if (((Enemy) entity).getLife() <= 0) {
                Collisions.enemies.remove(entity);
            }
            Collisions.bullets.remove(spaceshipBullet);
        }

    }

}
