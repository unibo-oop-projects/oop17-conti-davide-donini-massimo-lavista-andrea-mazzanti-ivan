package model.entities.properties;

/**
 * 
 * Represent the direction's entity.
 *
 */
public interface Direction {

    /**
     * 
     * @param x
     *        the new x direction.
     */
    void setDirectionX(DirectionX x);

    /**
     * 
     * @param y
     *        the new y direction.
     */
    void setDirectionX(DirectionY y);

    /**
     * 
     * @return
     *        the x direction.
     */
    DirectionX getDirectionX();

    /**
     * 
     * @return
     *       the y direction.
     */
    DirectionY getDirectionY();

}
