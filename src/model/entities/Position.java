package model.entities;

/** 
 * Generic Entity Interface that represent its position in the game
 */
public interface Position {

    /** 
     * Getter method for this entity's position axis X.
     * @return position axis X
     */
    double getPosX();
    
    /** 
     * Getter method for this entity's position axis Y.
     * @return position axis Y
     */
    double getPosY();
    
    /** 
     * Setter method for this entity's position axis X.
     * @return position axis X
     */
    double setPosX(double X);
    
    /** 
     * Setter method for this entity's position axis Y.
     * @return position axis Y
     */
    double setPosY(double Y);
}
