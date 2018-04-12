package settings.defaultsettings;

import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.tuple.Pair;

/**
 * 
 * Interface that provides the necessaries methods for changing the game
 * settings.
 *
 */
public interface Settings {

    /**
     * 
     * @param selectedresolution
     *            the resolution selected by the user.
     */
    void setSelectedresolution(Pair<Integer, Integer> selectedresolution);

    /**
     * 
     * @return the string of the current game resolution.
     */
    Pair<Integer, Integer> getSelectedresolution();

    /**
     * 
     * @return the current resolution width.
     */
    int getSelectedResolutionX();

    /**
     * 
     * @return the current resolution height.
     */
    int getSelectedResolutionY();

    /**
     * 
     * @return the game FPS selected by the user.
     */
    int getSelectedFPS();

    /**
     * 
     * @param selectedFPS
     *            the game FPS selected by the user.
     */
    void setSelectedFPS(int selectedFPS);

    /**
     * Provides the factor by which coordinates are scaled about the center of the
     * object.
     * 
     * @return the scale factor.
     */
    double getScaleFactor();

    /**
     * Provides the default FPS list.
     * 
     * @return an Integer List of the default FPS.
     */
    Set<Integer> getFpsSet();

    /**
     * Provides all the resolutions supported by the current screen.
     * 
     * @return a String List of the resolutions supported by the current screen.
     */
    List<Pair<Integer, Integer>> getSupportedResolutionsList();

    /**
     * 
     * @return true if the full screen is enabled, false otherwise.
     */
    boolean isFullScreen();

    /**
     * Causes the Game to be set in full screen.
     * 
     * @param fullScreen
     *            It is true if the full screen is enabled, false otherwise.
     */
    void setFullScreen(boolean fullScreen);

    /**
     * 
     * @return true if the background audio of the game is enabled, false otherwise.
     */
    boolean isBackGroundAudioActivated();

    /**
     * Causes the Game background audio to be enabled or disabled.
     * 
     * @param backgroundaudio
     *            It is true if the game background audio is enabled, false
     *            otherwise.
     */
    void setBackGroundAudio(boolean backgroundaudio);

    /**
     * 
     * @return true if "No Damage Mode" is selected, false otherwise.
     */
    boolean isNoDamageMode();

    /**
     * Causes the "No Damage Mode" to be enabled or disabled.
     * 
     * @param nodamageMode
     *            the "No Damage Mode" flag. It is true if god mode is selected,
     *            false otherwise.
     */
    void setNoDamageMode(boolean nodamageMode);

}
