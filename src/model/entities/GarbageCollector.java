package model.entities;

import java.util.List;

import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;

/**
 * Implement method to delete from model object not necessary.
 */
public final class GarbageCollector {

    private static final int EDGE_WIDTH = 150;

    private final Shape world;
    private final Shape enemiesWorld;

    /**
     * Initialize assuming information about world.
     * 
     * @param worldWidth
     *            world's width
     * @param worldHeight
     *            world's height
     */
    public GarbageCollector(final int worldWidth, final int worldHeight) {
        world = new Rectangle(0, 0, worldWidth, worldHeight);
        enemiesWorld = new Rectangle(-EDGE_WIDTH, -EDGE_WIDTH, worldWidth + (EDGE_WIDTH * 2), worldHeight + (EDGE_WIDTH * 2));
    }

    /**
     * 
     * @param enemies
     *            game's enemies
     * @param powerUps
     *            game's power ups
     * @param bullets
     *            game's bullets
     */
    public void deleteUnnecessaryEntities(final List<Enemy> enemies, final List<PowerUp> powerUps,
            final List<Bullet> bullets) {
        powerUps.removeIf(p -> this.isEntitiesOutOfTheWorld(p));
        bullets.removeIf(b -> this.isEntitiesOutOfTheWorld(b));
        enemies.removeIf(e -> this.isEntitiesOutOfTheWorld(e));
    }

    /**
     * 
     * @param entity
     *            entity to check
     * 
     * @return true if entity is out of the world's boundaries
     */
    private boolean isEntitiesOutOfTheWorld(final Entity entity) {
        if (entity instanceof Enemy) {
            return !entity.getShape().getBoundsInLocal().intersects(this.enemiesWorld.getBoundsInLocal());
        } else {
            return !entity.getShape().getBoundsInLocal().intersects(this.world.getBoundsInLocal());
        }
    }

}
