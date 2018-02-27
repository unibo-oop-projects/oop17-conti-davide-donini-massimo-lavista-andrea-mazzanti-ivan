package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import model.data.GameData;
import model.data.GameDataImpl;
import model.entities.ActiveEnemy;
import model.entities.Bullet;
import model.entities.Circle;
import model.entities.Enemy;
import model.entities.PositionImpl;
import model.entities.PowerUp;
import model.entities.Spaceship;
import model.entities.SpaceshipImpl;
import model.entities.VelocityImpl;

/**
 * Defines the main class of the model. Contains all the model entities and updates them.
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

    private final Spaceship spaship;
    private final List<Enemy> enemies;
    private final List<Bullet> bullets;
    private final List<PowerUp> powerUp;
    private final GameData gameData;

    public ModelImpl() {
        this.spaship = new SpaceshipImpl(new PositionImpl(INIT_POSITION_AXIS_X_SPACESHIP, 
                INIT_POSITION_AXIS_Y_SPACESHIP), new VelocityImpl(INIT_VELOCITY_AXIS_X_SPACESHIP, 
                INIT_VELOCITY_AXIS_Y_SPACESHIP), new Circle(RADIUS_SPACESHIP_SHAPE), INIT_LIFE_SPACESHIP, 
                MAX_LIFE_SPACESHIP, DAMAGE_COLLISION_DAMAGE_SPACESHIP);
        this.enemies = new ArrayList<>();
        this.bullets = new ArrayList<>();
        this.powerUp = new ArrayList<>();
        this.gameData = new GameDataImpl();
    }


    @Override
    public Spaceship getSpaceship() {
        return this.spaship;
    }

    @Override
    public List<Enemy> getEnemies() {
        return Collections.unmodifiableList(this.enemies);
    }

    @Override
    public List<Bullet> getBullets() {
        return Collections.unmodifiableList(this.bullets);
    }

    @Override
    public List<PowerUp> getPowerUp() {
        return Collections.unmodifiableList(this.powerUp.stream()
                .map(PowerUp::unmodifiablePowerUp)
                .collect(Collectors.toList()));
    }

    @Override
    public GameData getGameData() {
        return this.gameData.unmodifiableGameData();
    }

    @Override
    public void init() {
        // TODO Auto-generated method stub

    }


    @Override
    public void update(final int timeElapsed) {
        this.powerUp.forEach(p -> p.updatePosition(timeElapsed));
        this.spaship.updatePosition(timeElapsed);
        if (this.spaship.canShoot()) {
            this.bullets.addAll(this.spaship.shoot());
        }
        this.enemies.forEach(e -> {
            e.updatePosition(timeElapsed);
            if (e instanceof ActiveEnemy) {
                final ActiveEnemy activeEnemy = (ActiveEnemy) e;
                if (activeEnemy.canShoot()) {
                    this.bullets.addAll(activeEnemy.shoot());
                }
            }
        });
        this.bullets.forEach(b -> {
            b.updatePosition(timeElapsed);
        });
    }

    @Override
    public boolean isGameOver() {
        // TODO Auto-generated method stub
        return false;
    }

}
