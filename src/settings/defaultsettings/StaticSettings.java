package settings.defaultsettings;

import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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
    private static final Pair<Integer, Integer> DEFAULT_RESOLUTION = new Pair<>(DEFAULT_X_RESOLUTION,
            DEFAULT_Y_RESOLUTION);

    private static Pair<Integer, Integer> selectedresolution = new Pair<>(
            (int) Toolkit.getDefaultToolkit().getScreenSize().getWidth() / 4 * 3,
            (int) Toolkit.getDefaultToolkit().getScreenSize().getHeight() / 4 * 3);

    private static List<Pair<Integer, Integer>> supportedresolutionslist = new ArrayList<>();

    private static final List<Integer> FPS_LIST = new ArrayList<Integer>(Arrays.asList(10, 20, 30, 50, 60));
    private static final int DEFAULT_FPS = 60;
    private static int selectedFPS = DEFAULT_FPS;

    private StaticSettings() {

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
     * @return the string of the current game resolution.
     */
    public static String getSelectedresolution() {
        return selectedresolution.getKey() + "x" + selectedresolution.getValue();
    }

    /**
     * 
     * @return the current resolution width.
     */
    public static int getSelectedResolutionX() {
        return selectedresolution.getKey();
    }

    /**
     * 
     * @return the current resolution height.
     */
    public static int getSelectedResolutionY() {
        return selectedresolution.getValue();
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
     * object.
     * 
     * @return the scale factor.
     */
    public static double getScaleFactor() {
        return (double) selectedresolution.getValue() / DEFAULT_RESOLUTION.getValue();
    }

    /**
     * Provides the default FPS list.
     * 
     * @return an Integer List of the default FPS.
     */
    public static List<Integer> getFpsList() {
        return FPS_LIST;
    }

    /**
     * Provides the resolutions supported by this screen.
     */
    private static void setScreenResolutions() {
        for (int i = 3; i <= 8; i++) {
            supportedresolutionslist.add(new Pair<>((int) Toolkit.getDefaultToolkit().getScreenSize().getWidth() * i / 8, (int) Toolkit.getDefaultToolkit().getScreenSize().getHeight() * i / 8)); 
        }
    }

    /**
     * Provides all the resolutions supported by the current screen.
     * 
     * @return a String List of the resolutions supported by the current screen.
     */
    public static List<String> getSupportedResolutionsList() {
        StaticSettings.setScreenResolutions();

        return supportedresolutionslist.stream().distinct()
                .map(resolution -> resolution.getKey() + "x" + resolution.getValue()).collect(Collectors.toList());
    }

}
