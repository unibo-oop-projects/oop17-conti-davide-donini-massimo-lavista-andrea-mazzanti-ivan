package settings.defaultsettings;

import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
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

    private static final int DEFAULT_FPS = 60;
    private static int selectedFPS = DEFAULT_FPS;
    private static final Set<Integer> FPS_SET = new TreeSet<>(Arrays.asList(10, 20, 30, 60, GraphicsEnvironment
            .getLocalGraphicsEnvironment().getDefaultScreenDevice().getDisplayMode().getRefreshRate()));

    private static boolean backgroundaudio = true;
    private static boolean nodamageMode;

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
        return StaticSettings.selectedresolution.getKey() + "x" + StaticSettings.selectedresolution.getValue();
    }

    /**
     * 
     * @return the current resolution width.
     */
    public static int getSelectedResolutionX() {
        return StaticSettings.selectedresolution.getKey();
    }

    /**
     * 
     * @return the current resolution height.
     */
    public static int getSelectedResolutionY() {
        return StaticSettings.selectedresolution.getValue();
    }

    /**
     * 
     * @return the game FPS selected by the user.
     */
    public static int getSelectedFPS() {
        return StaticSettings.selectedFPS;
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
        return Math.min((double) StaticSettings.selectedresolution.getValue() / StaticSettings.DEFAULT_RESOLUTION.getValue(),
                (double) StaticSettings.selectedresolution.getKey() / StaticSettings.DEFAULT_RESOLUTION.getKey());
    }

    /**
     * Provides the default FPS list.
     * 
     * @return an Integer List of the default FPS.
     */
    public static Set<Integer> getFpsSet() {
        return StaticSettings.FPS_SET;
    }

    /**
     * Provides the resolutions supported by this screen.
     */
    private static void setScreenResolutions() {
        for (int i = 3; i <= 8; i++) {
            StaticSettings.supportedresolutionslist
                    .add(new Pair<>((int) Toolkit.getDefaultToolkit().getScreenSize().getWidth() * i / 8,
                            (int) Toolkit.getDefaultToolkit().getScreenSize().getHeight() * i / 8));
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

    /**
     * 
     * @return true if the background audio of the game is enabled, false otherwise.
     */
    public static boolean isBackGroundAudioActivated() {
        return StaticSettings.backgroundaudio;
    }

    /**
     * Causes the Game background audio to be enabled or disabled.
     * 
     * @param backgroundaudio
     *            It is true if the game background audio is enabled, false
     *            otherwise.
     */
    public static void setBackGroundAudio(final boolean backgroundaudio) {
        StaticSettings.backgroundaudio = backgroundaudio;
    }

    /**
     * 
     * @return true if "No Damage Mode" is selected, false otherwise.
     */
    public static boolean isNoDamageMode() {
        return StaticSettings.nodamageMode;
    }

    /**
     * Causes the "No Damage Mode" to be enabled or disabled.
     * 
     * @param nodamageMode
     *            the "No Damage Mode" flag. It is true if god mode is selected,
     *            false otherwise.
     */
    public static void setNoDamageMode(final boolean nodamageMode) {
        StaticSettings.nodamageMode = nodamageMode;
    }

}
