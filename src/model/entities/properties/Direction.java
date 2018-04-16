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
    * @return 
    *        the new direction.
    */
    Direction setDirectionX(DirectionX x);

    /**
     * 
     * @param y
     *        the new y direction.
     * @return 
     *        the new direction.
     */
    Direction setDirectionY(DirectionY y);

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
