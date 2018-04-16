package model.manager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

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
import model.factories.PowerUpFactoryImpl;
import model.utilities.Shapes;

/**
 * 
 * Utility Class to handle collisions between Entities.
 *
 */
public final class Collisions {

    private Collisions() {

    }

    /**
     * Handles the collisions between the Spaceship and the others game entities.
     * 
     * @param spaceship
     *            the Spaceship controlled by the Player.
     * @param bullets
     *            the list of every bullet.
     * @param enemies
     *            the list of the enemies.
     * @param powerups
     *            the list of the power up.
     * @param gameData
     *            the game data.
     */
    public static void handleSpaceshipCollisions(final Spaceship spaceship, final List<Bullet> bullets,
            final List<Enemy> enemies, final List<PowerUp> powerups, final GameData gameData) {

        Objects.requireNonNull(spaceship);
        Objects.requireNonNull(bullets);
        Objects.requireNonNull(enemies);
        Objects.requireNonNull(powerups);
        Objects.requireNonNull(gameData);

        final List<Pair<Entity, Entity>> detectedCollisions = new ArrayList<>();

        powerups.forEach(powerup -> {
            if (Collisions.checkEntitiesIntersection(powerup, spaceship)) {
                detectedCollisions.add(new ImmutablePair<Entity, Entity>(spaceship, powerup));
            }
        });

        enemies.forEach(enemy -> {
            if (Collisions.checkEntitiesIntersection(enemy, spaceship)) {
                detectedCollisions.add(new ImmutablePair<Entity, Entity>(spaceship, enemy));
            }
        });

        bullets.stream().filter(bullet -> bullet.getBulletType().equals(BulletType.ENEMY)).forEach(bullet -> {
            if (Collisions.checkEntitiesIntersection(bullet, spaceship)) {
                detectedCollisions.add(new ImmutablePair<Entity, Entity>(spaceship, bullet));
            }
        });

        Collisions.manageCollisions(detectedCollisions, bullets, enemies, powerups, gameData);

    }

    /**
     * Handles collisions between the bullets fired by the Spaceship and the enemy
     * entities.
     * 
     * @param bullets
     *            the list of every bullet.
     * @param enemies
     *            the list of the enemies.
     * @param powerups
     *            the list of the power up.
     * @param gameData
     *            the game data.
     */
    public static void handleFriendlyBulletsCollisions(final List<Bullet> bullets, final List<Enemy> enemies,
            final List<PowerUp> powerups, final GameData gameData) {

        Objects.requireNonNull(bullets);
        Objects.requireNonNull(enemies);
        Objects.requireNonNull(powerups);
        Objects.requireNonNull(gameData);

        final List<Pair<Entity, Entity>> detectedCollisions = new ArrayList<>();

        bullets.stream().filter(bullet -> bullet.getBulletType().equals(BulletType.FRIENDLY)).forEach(bullet -> {
            enemies.forEach(enemy -> {
                if (Collisions.checkEntitiesIntersection(bullet, enemy)) {
                    detectedCollisions.add(new ImmutablePair<Entity, Entity>(bullet, enemy));
                }
            });
        });

        Collisions.manageCollisions(detectedCollisions, bullets, enemies, powerups, gameData);
    }

    /**
     * Manage the detected collisions.
     * 
     * @param detectedCollisions
     *            the list of the detected collisions.
     * @param bullets
     *            the list of every bullet.
     * @param enemies
     *            the list of the enemies.
     * @param powerups
     *            the list of the power up.
     * @param gameData
     *            the game data.
     */
    private static void manageCollisions(final List<Pair<Entity, Entity>> detectedCollisions,
            final List<Bullet> bullets, final List<Enemy> enemies, final List<PowerUp> powerups,
            final GameData gameData) {

        detectedCollisions.forEach(collision -> {
            if (collision.getKey() instanceof Spaceship || collision.getValue() instanceof Spaceship) {
                Collisions.manageSpaceshipCollisions(
                        new HashSet<>(Arrays.asList(collision.getKey(), collision.getValue())), bullets, enemies,
                        powerups, gameData);

            } else if ((collision.getKey() instanceof Bullet
                    && ((Bullet) collision.getKey()).getBulletType().equals(BulletType.FRIENDLY))
                    || (collision.getValue() instanceof Bullet
                            && ((Bullet) collision.getValue()).getBulletType().equals(BulletType.FRIENDLY))) {

                Collisions.manageSpaceshipBulletsCollisions(
                        new HashSet<>(Arrays.asList(collision.getKey(), collision.getValue())), bullets, enemies,
                        powerups, gameData);
            }
        });
    }

    /**
     * 
     * Manages the collisions between the Spaceship and one other game's entity.
     * 
     * @param collidingEntities
     *            a Set containing the Spaceship and an entity that collides with
     *            it.
     * @param bullets
     *            the list of every bullet.
     * @param enemies
     *            the list of the enemies.
     * @param powerups
     *            the list of the power up.
     * @param gameData
     *            the game data.
     */
    private static void manageSpaceshipCollisions(final Set<Entity> collidingEntities, final List<Bullet> bullets,
            final List<Enemy> enemies, final List<PowerUp> powerups, final GameData gameData) {

        final Spaceship spaceship = (Spaceship) collidingEntities.stream().filter(entity -> entity instanceof Spaceship)
                .iterator().next();

        collidingEntities.remove(spaceship);

        final Entity entity = collidingEntities.iterator().next();

        if (entity instanceof PowerUp) {
            spaceship.pickUpPowerUp(((PowerUp) entity).getType());
            gameData.increasePowerUpByType(((PowerUp) entity).getType());
            powerups.remove(entity);
        } else if (entity instanceof Enemy) {
            final Enemy enemy = ((Enemy) entity);
            spaceship.decreaseLife(enemy.getCollisionDamage());
            enemy.decreaseLife(spaceship.getCollisionDamage());
            if (enemy.getLife() <= 0) {
                enemies.remove(enemy);
            }
        } else if (entity instanceof Bullet && ((Bullet) entity).getBulletType().equals(BulletType.ENEMY)) {
            spaceship.decreaseLife(((Bullet) entity).getDamage());
            bullets.remove(entity);
        }

    }

    /**
     * 
     * Manages the collisions between a bullet fired by the Spaceship and one other
     * game's entity.
     * 
     * @param collidingEntities
     *            a Set containing a bullet fired by the Spaceship and an entity
     *            that collides with it.
     * @param bullets
     *            the list of every bullet.
     * @param enemies
     *            the list of the enemies.
     * @param powerups
     *            the list of the power up.
     * @param gameData
     *            the game data.
     */
    private static void manageSpaceshipBulletsCollisions(final Set<Entity> collidingEntities,
            final List<Bullet> bullets, final List<Enemy> enemies, final List<PowerUp> powerups,
            final GameData gameData) {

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
                    final Position powerUpPosition = Shapes.getEntityCenter(enemy);
                    final PowerUpType type = enemy.getPowerUp().get();
                    powerups.add(new PowerUpFactoryImpl().createPowerUp(type, powerUpPosition));
                }
                gameData.increaseNumDeadEemies();
                gameData.addScore(enemy.getScore());
                enemies.remove(enemy);

            }
            bullets.remove(spaceshipBullet);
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

}
