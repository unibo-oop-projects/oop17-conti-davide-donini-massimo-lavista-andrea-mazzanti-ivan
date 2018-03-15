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
import model.entities.properties.Circle;
import model.entities.Enemy;
import model.entities.properties.PositionImpl;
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

    private static final double INIT_POSITION_AXIS_X_SPACESHIP = 2.0;
    private static final double INIT_POSITION_AXIS_Y_SPACESHIP = 2.0;
    private static final double INIT_VELOCITY_AXIS_X_SPACESHIP = 0.0;
    private static final double INIT_VELOCITY_AXIS_Y_SPACESHIP = 0.0;
    private static final double RADIUS_SPACESHIP_SHAPE = 2.0;
    private static final double INIT_LIFE_SPACESHIP = 3.0;
    private static final double MAX_LIFE_SPACESHIP = 3.0;
    private static final double DAMAGE_COLLISION_DAMAGE_SPACESHIP = 100.0;

    private final Spaceship spaceship;
    private final List<Enemy> enemies;
    private final List<Bullet> bullets;
    private final List<PowerUp> powerUp;
    private GameData gameData;
    private final GlobalData globalData;
    private final Spawner enemySpawner;

    /**
     * 
     * Initialize fields.
     * 
     * @param globalData
     *            restore saves.
     */
    public ModelImpl(final Optional<GlobalData> globalData) {
        this.spaceship = new SpaceshipImpl(
                new PositionImpl(INIT_POSITION_AXIS_X_SPACESHIP, INIT_POSITION_AXIS_Y_SPACESHIP),
                new VelocityImpl(INIT_VELOCITY_AXIS_X_SPACESHIP, INIT_VELOCITY_AXIS_Y_SPACESHIP),
                new Circle(RADIUS_SPACESHIP_SHAPE), INIT_LIFE_SPACESHIP, MAX_LIFE_SPACESHIP,
                DAMAGE_COLLISION_DAMAGE_SPACESHIP);
        this.enemies = new ArrayList<>();
        this.bullets = new ArrayList<>();
        this.powerUp = new ArrayList<>();
        this.globalData = globalData.isPresent() ? globalData.get() : new GlobalDataImpl();
        this.enemySpawner = new EnemySpawnerState(0, 0, this.spaceship);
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
    public final void init() {
        this.gameData = new GameDataImpl();
    }

    @Override
    public final void update(final int timeElapsed) {
        this.enemySpawner.update(timeElapsed);
        if (this.enemySpawner.canSpawn()) {
            this.enemies.addAll(this.enemySpawner.spawn());
        }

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
        return false;
    }

    @Override
    public final void spaceshipShoot() {
        if (this.spaceship.canShoot()) {
            this.bullets.addAll(this.spaceship.shoot());
        }
    }

    @Override
    public final void setSpaceshipVelocity(final double x, final double y) {
        if (this.spaceship.getVelocity().getX() != x && spaceship.getVelocity().getY() != y) {
            spaceship.setVelocity(new VelocityImpl(x, y));
        }
    }

}
