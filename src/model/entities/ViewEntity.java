package model.entities;

import model.entities.properties.Position;
import model.entities.properties.Shape;
import view.utilities.EntityType;

/**
 * Represent the entity's information necessary to draw it in the view.
 */
public interface ViewEntity {

    /**
     * 
     * @return the entity's position
     */
    Position getPosition();

    /**
     * 
     * @return the entity's shape
     */
    Shape getShape();

    /**
     * 
     * @return the entity's type
     */
    EntityType getType();
}
