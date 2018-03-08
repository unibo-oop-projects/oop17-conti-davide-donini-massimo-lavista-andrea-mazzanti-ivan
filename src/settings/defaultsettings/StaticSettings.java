package settings.defaultsettings;

import java.awt.DisplayMode;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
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
    private static final List<String> SUPPORTED_RESOLUTIONS_LIST = new ArrayList<>();

    private static final List<Integer> FPS_LIST = new ArrayList<Integer>(Arrays.asList(10, 20, 30, 50, 60));
    private static final int DEFAULT_FPS = 60;

    private static Pair<Integer, Integer> selectedresolution = DEFAULT_RESOLUTION;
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
    public static int gestSelectedResolutionX() {
        return selectedresolution.getKey();
    }

    /**
     * 
     * @return the current resolution height.
     */
    public static int gestSelectedResolutionY() {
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
     * object along the X axis of a Node.
     * 
     * @return the X scale factor.
     */
    public static double getScaleFactorX() {
        final double x = selectedresolution.getKey();
        final double y = DEFAULT_RESOLUTION.getKey();

        return x / y;
    }

    /**
     * Provides the factor by which coordinates are scaled about the center of the
     * object along the Y axis of a Node.
     * 
     * @return the Y scale factor.
     */
    public static double getScaleFactorY() {
        final double x = selectedresolution.getValue();
        final double y = DEFAULT_RESOLUTION.getValue();

        return x / y;
    }

    /**
     * Provides the default FPS list.
     * 
     * @return the default FPS list.
     */
    public static List<Integer> getFpsList() {
        return FPS_LIST;
    }

    private static void getScreenResolutions() {
        final GraphicsDevice[] devices = GraphicsEnvironment.getLocalGraphicsEnvironment().getScreenDevices();

        for (int i = 0; i < devices.length; i++) {

            final GraphicsDevice dev = devices[i];
            final DisplayMode[] modes = dev.getDisplayModes();

            for (int j = 0; j < modes.length; j++) {

                final DisplayMode m = modes[j];
                SUPPORTED_RESOLUTIONS_LIST.add(m.getWidth() + "x" + m.getHeight());

            }
        }
    }

    private static void sortScreenResolutions() {
        Collections.sort(SUPPORTED_RESOLUTIONS_LIST, new Comparator<String>() {
            public int compare(final String o1, final String o2) {
                return extractInt(o1) - extractInt(o2);
            }

            int extractInt(final String s) {
                final String[] ress = s.split("x");

                return Integer.parseInt(ress[0]);
            }
        });
    }

    /**
     * Provides all the resolutions supported by the current screen.
     * 
     * @return the resolutions supported by the current screen.
     */
    public static List<String> getSupportedResolutionsList() {
        StaticSettings.getScreenResolutions();
        StaticSettings.sortScreenResolutions();

        return SUPPORTED_RESOLUTIONS_LIST.stream().distinct().collect(Collectors.toList());
    }

}
