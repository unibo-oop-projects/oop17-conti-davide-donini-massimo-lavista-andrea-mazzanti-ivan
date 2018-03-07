package model.factories;

import model.decorator.KamikazeEnemy;
import model.decorator.StarShootEnemy;
import model.decorator.StopEnemy;
import model.decorator.X3ShootEnemy;
import model.entities.ActiveEnemy;
import model.entities.AimEnemy;
import model.entities.Enemy;
import model.entities.PassiveEnemy;
import model.entities.properties.Position;
import model.entities.properties.Shape;
import model.entities.Spaceship;
import model.entities.properties.Velocity;

/**
 * 
 * Interface that represents an enemy factory.
 *
 */
public interface EnemyFactory {

    /**
     * @param position of the enemy.
     * @param velocity of the enemy.
     * @param shape of the enemy.
     * @param life of the enemy.
     * @param maxLife of the enemy.
     * @param collisionDamage of the enemy.
     * @return a passive enemy.
     */
    PassiveEnemy createBasicPassive(Position position, Velocity velocity, Shape shape, int life, int maxLife, int collisionDamage);

    /**
     * @param position of the enemy.
     * @param velocity of the enemy.
     * @param shape of the enemy.
     * @param life of the enemy.
     * @param maxLife of the enemy.
     * @param collisionDamage of the enemy.
     * @param fireRate of the enemy.
     * @return an active enemy.
     */
    ActiveEnemy createBasicActive(Position position, Velocity velocity, Shape shape, int life, int maxLife, int collisionDamage, int fireRate);

    /**
     * @param position of the enemy.
     * @param velocity of the enemy.
     * @param shape of the enemy.
     * @param life of the enemy.
     * @param maxLife of the enemy.
     * @param collisionDamage of the enemy.
     * @param fireRate of the enemy.
     * @param spaceship that the enemy will aim.
     * @return an active enemy that aims at the spaceship.
     */
    AimEnemy createAimEnemy(Position position, Velocity velocity, Shape shape, int life, int maxLife,
            int collisionDamage, int fireRate, Spaceship spaceship);

    /**
     * @param enemy decorated.
     * @param spaceship that the kamikaze will aim.
     * @return a kamikaze enemy.
     */
    KamikazeEnemy createKamikaze(Enemy enemy, Spaceship spaceship);

    /**
     * @param enemy decorated.
     * @param time before stop.
     * @return an enemy that stops after a while.
     */
    StopEnemy createStopEnemy(Enemy enemy, int time);

    /**
     * 
     * @return an active enemy that shoots 3 bullets at time.
     */
    X3ShootEnemy createX3ShootEnemy(Enemy enemy);

    /**
     * 
     * @return an active enemy that shoot in all directions.
     */
    StarShootEnemy createStarShootEnemy(Enemy enemy);

}
