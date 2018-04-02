package model.data;

import java.util.Arrays;
import java.util.List;

/**
 * Classification of the different type of obtainable achievements.
 */
public enum AchievementType {

    /**
     * All types of obtainable achievements.
     */
    GAMES_PLAYES(10, 100, 500),
    /**
     * time played in minute.
     */
    TIME_PLAYED(20, 60, 180),
    /***/
    NUM_DEAD_ENEMIES(250, 2500, 10000), NUM_POWER_UP(100, 500, 2000);

    private final List<Integer> achievementsTargets;

    /**
     * Initialize targets of achievements.
     * 
     * @param targets
     *            value of the target
     */
    AchievementType(final Integer... targets) {
        achievementsTargets = Arrays.asList(targets);
    }

    /**
     * 
     * @return all target for this type of achievement
     */
    public List<Integer> getAchievementsTargets() {
        return achievementsTargets;
    }

    @Override
    public String toString() {
        switch (this) {
        case GAMES_PLAYES:
            return "Games played";
        case TIME_PLAYED:
            return "Time played";
        case NUM_DEAD_ENEMIES:
            return "Enemies killed";
        case NUM_POWER_UP:
            return "Power ups taken";
        default:
            throw new IllegalArgumentException();
        }
    }

}
