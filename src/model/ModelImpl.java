package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import model.data.GameData;
import model.data.GameDataImpl;
import model.data.GlobalData;
import model.data.GlobalDataImpl;
import model.entities.ActiveEnemy;
import model.entities.Bullet;
import model.entities.Enemy;
import model.entities.Entity;
import model.entities.Spaceship;
import model.entities.SpaceshipImpl;
import model.entities.properties.DirectionX;
import model.entities.properties.DirectionY;
import model.manager.Collisions;
import model.manager.GarbageCollector;
import model.manager.GarbageCollectorImpl;
import model.spawner.EnemySpawnerState;
import model.spawner.Spawner;
import settings.defaultsettings.SettingsImpl;
import model.entities.ViewEntity;
import model.entities.powerup.PowerUp;

/**
 * Defines the main class of the model. Contains all the model entities and
 * updates them.
 */
public class ModelImpl implements Model {

    /**
     * world's width.
     */
    public static final int GAME_WIDTH = 600 * 6 / 7;
    /**
     * world's height.
     */
    public static final int GAME_HEIGHT = 600;

    private Spaceship spaceship;
    private final List<Enemy> enemies;
    private final List<Bullet> bullets;
    private final List<PowerUp> powerUp;
    private GameData gameData;
    private final GlobalData globalData;
    private Spawner enemySpawner;
    private final GarbageCollector garbageCollector;

    /**
     * 
     * Initialize fields.
     * 
     * @param globalData
     *            restore saves.
     */
    public ModelImpl(final Optional<GlobalData> globalData) {
        this.enemies = new ArrayList<>();
        this.bullets = new ArrayList<>();
        this.powerUp = new ArrayList<>();
        this.globalData = globalData.isPresent() ? globalData.get() : new GlobalDataImpl();
        this.garbageCollector = new GarbageCollectorImpl(GAME_WIDTH, GAME_HEIGHT);
        this.loadImages();
    }

    @Override
    public final List<ViewEntity> getEntities() {
        final List<Entity> entities = new ArrayList<>();
        entities.addAll(this.enemies);
        entities.addAll(this.powerUp);
        entities.addAll(this.bullets);
        entities.add(this.spaceship);
        return entities.stream().map(Entity::getEntityForView).collect(Collectors.toList());
    }

    @Override
    public final GameData getGameData() {
        return this.gameData.unmodifiableGameData();
    }

    @Override
    public final GlobalData getGlobalData() {
        return this.globalData;
    }

    @Override
    public final void initGame() {
        this.gameData = new GameDataImpl();
        this.spaceship = new SpaceshipImpl();
        this.gameData.setLife(this.spaceship.getLife());
        this.gameData.setDamage(this.spaceship.getSpaceshipDamage());
        this.gameData.setRateOfFire(this.spaceship.getBulletFiredForMinute());
        this.enemySpawner = new EnemySpawnerState(this.spaceship);

        this.enemies.clear();
        this.bullets.clear();
        this.powerUp.clear();
    }

    @Override
    public final void update(final int timeElapsed) {
        // delete unnecessary entities
        this.garbageCollector.deleteUnnecessaryEntities(this.enemies, this.powerUp, this.bullets);
        // check collisions
        this.checkEntitiesCollisions();
        // update game data
        this.gameData.addTime(timeElapsed);
        if (this.spaceship.isActiveShield()) {
            this.gameData.turnOnShield();
        } else {
            this.gameData.turnOffShield();
        }
        this.gameData.setDamage(this.spaceship.getSpaceshipDamage());
        this.gameData.setRateOfFire(this.spaceship.getBulletFiredForMinute());
        this.gameData.setLife(this.spaceship.getLife());
        // update enemy spawner
        this.enemySpawner.update(timeElapsed);
        if (this.enemySpawner.canSpawn()) {
            this.enemies.addAll(this.enemySpawner.spawn());
        }
        // update entities
        this.powerUp.forEach(p -> p.update(timeElapsed));
        this.spaceship.update(timeElapsed);
        if (this.spaceship.canShoot()) {
            this.bullets.addAll(this.spaceship.shoot());
        }
        this.enemies.forEach(e -> {
            e.update(timeElapsed);
            if (e instanceof ActiveEnemy) {
                final ActiveEnemy enemy = (ActiveEnemy) e;
                if (enemy.canShoot()) {
                    this.bullets.addAll(enemy.shoot());
                }
            }
        });
        this.bullets.forEach(b -> {
            b.update(timeElapsed);
        });

    }

    @Override
    public final boolean isGameOver() {
        return ((Double) this.spaceship.getLife()).equals(0.0);
    }

    @Override
    public final boolean isHighscore() {
        return this.globalData.isHighscore(this.gameData.getScore());
    }

    @Override
    public final void endGame(final Optional<String> name) {
        if (!SettingsImpl.getSettings().isNoDamageMode()) {
            this.globalData.addGameData(this.gameData, name);
        }
        this.enemies.clear();
        this.powerUp.clear();
        this.bullets.clear();
    }

    @Override
    public final void setSpaceshipShoot(final boolean shoot) {
        this.spaceship.setFire(shoot);
    }

    @Override
    public final void setSpaceshipDirectionX(final DirectionX directionX) {
        if (this.spaceship.getDirection().getDirectionX() != directionX) {
            this.spaceship.setDirectionX(directionX);
        }
    }

    @Override
    public final void setSpaceshipDirectionY(final DirectionY directionY) {
        if (this.spaceship.getDirection().getDirectionY() != directionY) {
            this.spaceship.setDirectionY(directionY);
        }
    }

    private void loadImages() {
        try {
            Class.forName("model.entities.properties.EntityType");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * Handles the collisions between Game Entities.
     */
    private void checkEntitiesCollisions() {
        Collisions.handleSpaceshipCollisions(this.spaceship, this.bullets, this.enemies, this.powerUp, this.gameData);
        Collisions.handleFriendlyBulletsCollisions(this.bullets, this.enemies, this.powerUp, this.gameData);
    }

}
