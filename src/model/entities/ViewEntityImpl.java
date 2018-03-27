package model.entities;

import javafx.scene.image.Image;
import model.entities.properties.Position;
import model.entities.properties.PositionImpl;
import model.entities.properties.Shape;
import view.utilities.EntityType;

/**
 * Class used by view to get information about entities.
 */
public class ViewEntityImpl implements ViewEntity {

    private final Position position;
    private final Shape shape;
    private final EntityType type;

    /**
     * 
     * @param position
     *            entity's position
     * @param shape
     *            entity's shape
     * @param type
     *            entity's type
     */
    public ViewEntityImpl(final Position position, final Shape shape, final EntityType type) {
        this.position = new PositionImpl(position);
        this.shape = shape.copy();
        this.type = type;
    }

    @Override
    public final Position getPosition() {
        return this.position;
    }

    @Override
    public final Shape getShape() {
        return this.shape;
    }

    @Override
    public final Image getPicture() {
        return this.type.getPicture();
    }

}
