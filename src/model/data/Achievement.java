package model.data;

import java.util.SortedSet;
import java.util.Optional;

/**
 * Representation of achievement obtainable by player.
 */
public interface Achievement {

    /**
     * 
     * @return the current value of player in this type of achievements.
     */
    int getPlayerValue();

    /**
     * 
     * @return the type of this achievement.
     */
    AchievementType getType();

    /**
     * 
     * @return all the target achievable by player.
     */
    SortedSet<Integer> getAllTargets();

    /**
     * 
     * @return the closest target obtainable.
     */
    Optional<Integer> getNextTargets();

    /**
     * 
     * @return the current level of achievement.
     */
    int getLevelAchievement();

}
