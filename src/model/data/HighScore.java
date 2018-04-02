package model.data;

/**
 * Represents an high score realized by a player.
 */
public interface HighScore {

    /**
     * 
     * @return the name of the player that realize the high score.
     */
    String getName();

    /**
     * 
     * @return the score realized.
     */
    int getScore();

}
