package model.entities;

import javafx.scene.image.Image;
import javafx.scene.shape.Shape;

/**
 * Represent the entity's information necessary to draw it in the view.
 */
public interface ViewEntity {

    /**
     * 
     * @return the entity's shape
     */
    Shape getShape();

    /**
     * 
     * @return the entity's picture
     */
    Image getPicture();
}
