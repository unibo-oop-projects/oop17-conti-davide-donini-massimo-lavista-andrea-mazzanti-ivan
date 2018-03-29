package model.entities;

import javafx.scene.image.Image;
import model.entities.properties.Position;
import model.entities.properties.PositionImpl;
import model.entities.properties.Shapes;
import javafx.scene.shape.Shape;
import view.utilities.EntityType;

/**
 * Class used by view to get information about entities.
 */
public class ViewEntityImpl implements ViewEntity {

    private final Shape shape;
    private final EntityType type;

    /**
     * 
     * @param shape
     *            entity's shape
     * @param type
     *            entity's type
     */
    public ViewEntityImpl(final Shape shape, final EntityType type) {
        this.shape = shape;
        this.type = type;
    }

    @Override
    public final Position getPosition() {
        return Shapes.getPositionbyShape(this.shape);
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
