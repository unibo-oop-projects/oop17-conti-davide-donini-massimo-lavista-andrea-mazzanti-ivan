package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import model.collisions.Collisions;
import model.data.GameData;
import model.data.GameDataImpl;
import model.data.GlobalData;
import model.data.GlobalDataImpl;
import model.entities.ActiveEnemy;
import model.entities.Bullet;
import model.entities.Enemy;
import model.entities.GarbageCollector;
import model.entities.PowerUp;

import model.entities.Spaceship;
import model.entities.SpaceshipImpl;
import model.entities.properties.VelocityImpl;
import model.spawner.EnemySpawnerState;
import model.spawner.Spawner;
import model.entities.ViewEntity;

/**
 * Defines the main class of the model. Contains all the model entities and
 * updates them.
 */
public class ModelImpl implements Model {

    private static final int GAME_WIDTH = 600 * 6 / 7;
    private static final int GAME_HEIGHT = 600;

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
        this.garbageCollector = new GarbageCollector(GAME_WIDTH, GAME_HEIGHT);
    }

    @Override
    public final List<ViewEntity> getEntities() {
        final List<ViewEntity> entities = new ArrayList<>();

        entities.addAll(this.powerUp.stream().map(PowerUp::getEntityForView).collect(Collectors.toList()));
        entities.addAll(this.enemies.stream().map(Enemy::getEntityForView).collect(Collectors.toList()));
        entities.addAll(this.bullets.stream().map(Bullet::getEntityForView).collect(Collectors.toList()));
        entities.add(this.spaceship.getEntityForView());
        return entities;
    }

    @Override
    public final GameData getGameData() {
        return this.gameData.unmodifiableGameData();
    }

    @Override
    public final GlobalData getGlobalData() {
        return this.globalData.unmodifiableGlobalData();
    }

    @Override
    public final void initGame() {
        this.gameData = new GameDataImpl();
        this.spaceship = new SpaceshipImpl();
        this.enemySpawner = new EnemySpawnerState(GAME_WIDTH, GAME_HEIGHT, this.spaceship);
    }

    @Override
    public final void update(final int timeElapsed) {
        this.garbageCollector.deleteUnnecessaryEntities(this.enemies, this.powerUp, this.bullets);
        this.gameData.addTime(timeElapsed);
        this.enemySpawner.update(timeElapsed);
        if (this.enemySpawner.canSpawn()) {
            this.enemies.addAll(this.enemySpawner.spawn());
        }

        this.powerUp.forEach(p -> p.update(timeElapsed));
        this.spaceship.update(timeElapsed);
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
        this.checkEntitiesCollisions();
        System.out.println("Bullet: " + this.bullets.size() + ", Enemies: " + this.enemies.size() + ", PowerUp: "
                + this.powerUp.size());
    }

    @Override
    public final boolean isGameOver() {
        return false;
    }

    @Override
    public final boolean isHighscore() {
        return this.globalData.isHighscore(this.gameData.getScore());
    }

    @Override
    public final void endGame(final Optional<String> name) {
        this.globalData.addGameData(this.gameData, name);
        this.enemies.clear();
        this.powerUp.clear();
        this.bullets.clear();
    }

    @Override
    public final void spaceshipShoot() {
        if (this.spaceship.canShoot()) {
            this.bullets.addAll(this.spaceship.shoot());
        }
    }

    @Override
    public final void setSpaceshipVelocity(final double x, final double y) {
        if (this.spaceship.getVelocity().getX() != x || spaceship.getVelocity().getY() != y) {
            spaceship.setVelocity(new VelocityImpl(x, y));
        }
    }

    /**
     * Checks the collisions between Game Entities.
     */
    private void checkEntitiesCollisions() {
        Collisions.checkCollisions(this.spaceship, this.bullets, this.enemies, this.powerUp, this.gameData);
    }

}
