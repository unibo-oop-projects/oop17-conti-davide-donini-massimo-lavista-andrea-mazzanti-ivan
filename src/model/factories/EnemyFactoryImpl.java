package model.factories;

import model.decorator.KamikazeEnemy;
import model.decorator.StarShootEnemy;
import model.decorator.StopEnemy;
import model.decorator.X3ShootEnemy;
import model.entities.ActiveEnemy;
import model.entities.ActiveEnemyImpl;
import model.entities.AimEnemy;
import model.entities.Enemy;
import model.entities.PassiveEnemy;
import model.entities.properties.Position;
import model.entities.properties.Shape;
import model.entities.Spaceship;
import model.entities.properties.Velocity;

/**
 * 
 * Implementation of an enemy factory.
 *
 */
public class EnemyFactoryImpl implements EnemyFactory {

    @Override
    public PassiveEnemy createBasicPassive(final Position position, final Velocity velocity, final Shape shape, final int life, final int maxLife, final int collisionDamage) {
        return new PassiveEnemy(position, velocity, shape, life, maxLife, collisionDamage);
    }

    @Override
    public ActiveEnemy createBasicActive(final Position position, final Velocity velocity, final Shape shape, final int life, final int maxLife, final int collisionDamage, final int fireRate) {
        return new ActiveEnemyImpl(position, velocity, shape, life, maxLife, collisionDamage, fireRate);
    }

    @Override
    public AimEnemy createAimEnemy(final Position position, final Velocity velocity, final Shape shape, final int life, final int maxLife, final int collisionDamage, final int fireRate, final Spaceship spaceship) {
        return new AimEnemy(position, velocity, shape, life, maxLife, collisionDamage, fireRate, spaceship);
    }

    @Override
    public KamikazeEnemy createKamikaze(final Enemy enemy, final Spaceship spaceship) {
        return new KamikazeEnemy(enemy, spaceship);
    }

    @Override
    public StopEnemy createStopEnemy(final Enemy enemy, final int time) {
        return new StopEnemy(enemy, time);
    }

    @Override
    public X3ShootEnemy createX3ShootEnemy(final Enemy enemy) {
        return new X3ShootEnemy(enemy);
    }

    @Override
    public StarShootEnemy createStarShootEnemy(final Enemy enemy) {
        return new StarShootEnemy(enemy);
    }

}
