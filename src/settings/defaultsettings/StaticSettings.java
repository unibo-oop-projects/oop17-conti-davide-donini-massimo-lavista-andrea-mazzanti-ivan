package settings.defaultsettings;

import javafx.util.Pair;

/**
 * 
 * Utility Class that provides the default and the selected game settings
 * parameters.
 *
 */
public final class StaticSettings {
    private static final int DEFAULT_X_RESOLUTION = 800;
    private static final int DEFAULT_Y_RESOLUTION = 600;
    private static final Pair<Integer, Integer> DEFAULT_RESOLUTION = new Pair<Integer, Integer>(DEFAULT_X_RESOLUTION,
            DEFAULT_Y_RESOLUTION);

    private static final int DEFAULT_FPS = 60;

    private static Pair<Integer, Integer> selectedresolution = DEFAULT_RESOLUTION;
    private static int selectedFPS = DEFAULT_FPS;

    private StaticSettings() {

    }

    /**
     * 
     * @return the game resolution selected by the user.
     */
    public static Pair<Integer, Integer> getSelectedresolution() {
        return selectedresolution;
    }

    /**
     * 
     * @param selectedresolution
     *            the resolution selected by the user.
     */
    public static void setSelectedresolution(final Pair<Integer, Integer> selectedresolution) {
        StaticSettings.selectedresolution = selectedresolution;
    }

    /**
     * 
     * @return the game FPS selected by the user.
     */
    public static int getSelectedFPS() {
        return selectedFPS;
    }

    /**
     * 
     * @param selectedFPS
     *            the game FPS selected by the user.
     */
    public static void setSelectedFPS(final int selectedFPS) {
        StaticSettings.selectedFPS = selectedFPS;
    }

    /**
     * Provides the factor by which coordinates are scaled about the center of the
     * object along the X axis of a Node.
     * 
     * @return the X scale factor.
     */
    public double getScaleFactorX() {
        return selectedresolution.getKey() / DEFAULT_RESOLUTION.getKey();
    }

    /**
     * Provides the factor by which coordinates are scaled about the center of the
     * object along the Y axis of a Node.
     * 
     * @return the Y scale factor.
     */
    public double getScaleFactorY() {
        return selectedresolution.getValue() / DEFAULT_RESOLUTION.getValue();
    }

}
