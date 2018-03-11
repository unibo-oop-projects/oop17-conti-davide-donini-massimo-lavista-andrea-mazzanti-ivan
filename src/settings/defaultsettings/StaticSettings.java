package settings.defaultsettings;

import java.awt.Dimension;
import java.awt.DisplayMode;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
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
    private static final List<Pair<Integer, Integer>> SUPPORTED_RESOLUTIONS_LIST = new ArrayList<>();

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
        final double width = selectedresolution.getKey();
        final double defaultwidth = DEFAULT_RESOLUTION.getKey();

        return width / defaultwidth;
    }

    /**
     * Provides the factor by which coordinates are scaled about the center of the
     * object along the Y axis of a Node.
     * 
     * @return the Y scale factor.
     */
    public static double getScaleFactorY() {
        final double height = selectedresolution.getValue();
        final double defaultheight = DEFAULT_RESOLUTION.getValue();

        return height / defaultheight;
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
    private static void getScreenResolutions() {
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        final List<GraphicsDevice> devices = new ArrayList<>(
                Arrays.asList(GraphicsEnvironment.getLocalGraphicsEnvironment().getScreenDevices()));

        devices.stream().forEach(device -> {
            final List<DisplayMode> modes = new ArrayList<>(Arrays.asList(device.getDisplayModes()));

            modes.stream().forEach(mode -> {

                /*
                 * Required to resolve a bug when the set up resolution of this screen is lower than the
                 * maximum resolution.
                 */
                if ((mode.getWidth() <= screenSize.getWidth()) && (mode.getHeight() <= screenSize.getHeight())) {
                    SUPPORTED_RESOLUTIONS_LIST.add(new Pair<Integer, Integer>(mode.getWidth(), mode.getHeight()));
                }

            });
        });
    }

    /**
     * Sorts the provided resolutions supported by this screen.
     */
    private static void sortScreenResolutions() {
        Collections.sort(SUPPORTED_RESOLUTIONS_LIST, new Comparator<Pair<Integer, Integer>>() {

            @Override
            public int compare(final Pair<Integer, Integer> resolution1, final Pair<Integer, Integer> resolution2) {
                return resolution1.getKey() - resolution2.getKey();
            }
        });
    }

    /**
     * Provides all the resolutions supported by the current screen.
     * 
     * @return a String List of the resolutions supported by the current screen.
     */
    public static List<String> getSupportedResolutionsList() {
        StaticSettings.getScreenResolutions();
        StaticSettings.sortScreenResolutions();

        return SUPPORTED_RESOLUTIONS_LIST.stream().distinct()
                .map(resolution -> resolution.getKey() + "x" + resolution.getValue()).collect(Collectors.toList());
    }

}
