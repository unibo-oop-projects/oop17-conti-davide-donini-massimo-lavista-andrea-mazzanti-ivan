package model.manager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import model.data.GameData;
import model.entities.Bullet;
import model.entities.BulletType;
import model.entities.Enemy;
import model.entities.Entity;
import model.entities.Spaceship;
import model.entities.powerup.PowerUp;
import model.entities.powerup.PowerUpType;
import model.entities.properties.Position;
import model.entities.properties.PositionImpl;
import model.factories.PowerUpFactoryImpl;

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
    private static GameData gameData;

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
     * @param gameData
     *            the game data.
     */
    public static void checkCollisions(final Spaceship spaceship, final List<Bullet> bullets, final List<Enemy> enemies,
            final List<PowerUp> powerup, final GameData gameData) {

        Collisions.spaceship = spaceship;
        Collisions.enemies = enemies;
        Collisions.powerup = powerup;
        Collisions.bullets = bullets;
        Collisions.gameData = gameData;

        final List<Pair<Entity, Entity>> detectedCollisions = new ArrayList<>();

        Collisions.detectSpaceshipCollisions(detectedCollisions);
        Collisions.detectSpaceshipBuletsCollisions(detectedCollisions);
        Collisions.manageCollisions(detectedCollisions);
    }

    /**
     * Detects the collisions between the Spaceship and the others game entities.
     * 
     * @param detectedCollisions
     *            the list of the detected collisions.
     */
    private static void detectSpaceshipCollisions(final List<Pair<Entity, Entity>> detectedCollisions) {

        Collisions.powerup.forEach(powerup -> {
            if (Collisions.checkEntitiesIntersection(powerup, Collisions.spaceship)) {
                detectedCollisions.add(new ImmutablePair<Entity, Entity>(Collisions.spaceship, powerup));
            }
        });

        Collisions.enemies.forEach(enemy -> {
            if (Collisions.checkEntitiesIntersection(enemy, Collisions.spaceship)) {
                detectedCollisions.add(new ImmutablePair<Entity, Entity>(Collisions.spaceship, enemy));
            }
        });

        Collisions.bullets.stream().filter(bullet -> bullet.getBulletType().equals(BulletType.ENEMY))
                .forEach(bullet -> {
                    if (Collisions.checkEntitiesIntersection(bullet, Collisions.spaceship)) {
                        detectedCollisions.add(new ImmutablePair<Entity, Entity>(Collisions.spaceship, bullet));
                    }
                });

    }

    /**
     * Detects collisions between the bullets fired by the Spaceship and the enemy
     * entities.
     * 
     * @param detectedCollisions
     *            the list of the detected collisions.
     */
    private static void detectSpaceshipBuletsCollisions(final List<Pair<Entity, Entity>> detectedCollisions) {
        Collisions.bullets.stream().filter(bullet -> bullet.getBulletType().equals(BulletType.FRIENDLY))
                .forEach(bullet -> {
                    Collisions.enemies.forEach(enemy -> {
                        if (Collisions.checkEntitiesIntersection(bullet, enemy)) {
                            detectedCollisions.add(new ImmutablePair<Entity, Entity>(bullet, enemy));
                        }
                    });
                });
    }

    /**
     * Manage the detected collisions.
     * 
     * @param detectedCollisions
     *            the list of the detected collisions.
     */
    private static void manageCollisions(final List<Pair<Entity, Entity>> detectedCollisions) {
        detectedCollisions.forEach(collision -> {
            if (collision.getKey() instanceof Spaceship || collision.getValue() instanceof Spaceship) {
                Collisions.manageSpaceshipCollisions(
                        new HashSet<>(Arrays.asList(collision.getKey(), collision.getValue())));

            } else if ((collision.getKey() instanceof Bullet
                    && ((Bullet) collision.getKey()).getBulletType().equals(BulletType.FRIENDLY))
                    || (collision.getValue() instanceof Bullet
                            && ((Bullet) collision.getValue()).getBulletType().equals(BulletType.FRIENDLY))) {

                Collisions.manageSpaceshipBulletsCollisions(
                        new HashSet<>(Arrays.asList(collision.getKey(), collision.getValue())));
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
            Collisions.gameData.increasePowerUpByType(((PowerUp) entity).getType());
            Collisions.powerup.remove(entity);
        } else if (entity instanceof Enemy) {
            final Enemy enemy = ((Enemy) entity);
            spaceship.decreaseLife(enemy.getCollisionDamage());
            enemy.decreaseLife(spaceship.getCollisionDamage());
            if (enemy.getLife() <= 0) {
                Collisions.enemies.remove(enemy);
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

        if (entity instanceof Enemy) {
            final Enemy enemy = ((Enemy) entity);
            enemy.decreaseLife(spaceshipBullet.getDamage());
            if (enemy.getLife() <= 0) {
                if (enemy.getPowerUp().isPresent()) {
                    final Position powerUpPosition = Collisions.getEnemyCenter(enemy);
                    final PowerUpType type = enemy.getPowerUp().get();
                    Collisions.powerup.add(new PowerUpFactoryImpl().createPowerUp(type, powerUpPosition));
                }
                Collisions.gameData.increaseNumDeadEemies();
                Collisions.gameData.addScore(enemy.getScore());
                Collisions.enemies.remove(enemy);

            }
            Collisions.bullets.remove(spaceshipBullet);
        }

    }

    /**
     * Check the intersection between two entities.
     * 
     * @param entity
     *            the first entity.
     * @param entity2
     *            the second entity.
     * @return true if there is an intersection between the two entities.
     */
    private static boolean checkEntitiesIntersection(final Entity entity, final Entity entity2) {
        return Shape.intersect(entity.getShape(), entity2.getShape()).getBoundsInLocal().getWidth() != -1;
    }

    /**
     * Provides the center of an enemy according to its shape.
     * 
     * @param enemy
     *            a game enemy.
     * @return the position of the center of the enemy.
     */
    public static Position getEnemyCenter(final Enemy enemy) {
        if (enemy.getShape() instanceof Rectangle) {
            final Rectangle rectangle = ((Rectangle) enemy.getShape());

            return new PositionImpl(enemy.getPosition().getX() + rectangle.getWidth() / 2,
                    enemy.getPosition().getY() + rectangle.getHeight() / 2);
        } else {
            return new PositionImpl(enemy.getPosition().getX(), enemy.getPosition().getY());
        }
    }

}
