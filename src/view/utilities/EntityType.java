package view.utilities;

import javafx.scene.image.Image;

/**
 * Enumeration used to classify game's entities.
 */
public enum EntityType {
    /**
     * All types of entities.
     */
    /**
     * spaceship.
     */
    SPACESHIP("spaceship.png"),
    /**
     * activeEnemy.
     */
    ACTIVE_ENEMY("activeEnemy.png"),
    /**
     * passiveEnemy.
     */
    AIM_ENEMY("aimEnemy.png"),
    /**
     * passiveEnemy.
     */
    PASSIVE_ENEMY("passiveEnemy.jpg"),
    /**
     * kamikaze.
     */
    KAMIKAZE("kamikaze.jpg"),
    /**
     * x3ShootEnemy.
     */
    X3_SHOOT_ENEMY("x3ShootEnemy.jpg"),
    /**
     * starShootEnemy.
     */
    STAR_SHOOT_ENEMY("starShootEnemy.jpg"),
    /**
     * lifePowerUp.
     */
    LIFE_POWER_UP("lifePowerUp.png"),
    /**
     * attackPowerUp.
     */
    ATTACK_POWER_UP("attackPowerUp.png"),
    /**
     * rateOfFirePowerUp.
     */
    RATE_OF_FIRE_POWER_UP("rateOfFirePowerUp.png"),
    /**
     * defensePowerUp.
     */
    DEFENSE_POWER_UP("defensePowerUp.png"),
    /**
     * bullet.
     */
    BULLET("bullet.png");

    private static final String PATH = "file:res/view/images/";
    private static final String EXAMPLE = "img.png";

    private Image picture;

    /**
     * 
     * @param imageName,
     *            name of the image stored in the file system
     */
    EntityType(final String imageName) {
        this.picture = new Image(PATH + imageName);
        //this.picture = new Image(PATH + EXAMPLE);
    }

    /**
     * 
     * @return the entity's picture
     */
    public Image getPicture() {
        return this.picture;
    }

}
