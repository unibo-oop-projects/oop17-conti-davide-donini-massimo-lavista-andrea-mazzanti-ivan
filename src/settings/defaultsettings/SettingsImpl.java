package settings.defaultsettings;

import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import javafx.util.Pair;

/**
 * 
 * Implements the necessaries methods for changing the game settings.
 *
 */
public final class SettingsImpl implements Settings {

    private static final int DEFAULT_X_RESOLUTION = 800;
    private static final int DEFAULT_Y_RESOLUTION = 600;
    private static final Pair<Integer, Integer> DEFAULT_RESOLUTION = new Pair<>(DEFAULT_X_RESOLUTION,
            DEFAULT_Y_RESOLUTION);
    private static final Pair<Integer, Integer> SCREEN_RESOLUTION = new Pair<Integer, Integer>(
            (int) Toolkit.getDefaultToolkit().getScreenSize().getWidth(),
            (int) Toolkit.getDefaultToolkit().getScreenSize().getHeight());
    private static final int DEFAULT_FPS = 60;

    private Pair<Integer, Integer> selectedresolution = new Pair<>(SettingsImpl.SCREEN_RESOLUTION.getKey() / 4 * 3,
            SettingsImpl.SCREEN_RESOLUTION.getValue() / 4 * 3);
    private final List<Pair<Integer, Integer>> supportedresolutions = new ArrayList<>();

    private final Set<Integer> supportedFPS = new TreeSet<>(Arrays.asList(10, 20, 30, 60, GraphicsEnvironment
            .getLocalGraphicsEnvironment().getDefaultScreenDevice().getDisplayMode().getRefreshRate()));
    private int selectedFPS = DEFAULT_FPS;

    private boolean fullScreen;
    private boolean backgroundaudio = true;
    private boolean nodamageMode;

    private static SettingsImpl singleton;

    private SettingsImpl() {

    }

    /**
     * Getter of the singleton of this class.
     * 
     * @return an initialized object of type Settings.
     */
    public static SettingsImpl getSettings() {
        if (Objects.isNull(singleton)) {
            singleton = new SettingsImpl();
        }
        return singleton;
    }

    @Override
    public void setSelectedresolution(final Pair<Integer, Integer> selectedresolution) {
        this.selectedresolution = selectedresolution;

        if (this.selectedresolution.getKey().equals(SettingsImpl.SCREEN_RESOLUTION.getKey())
                && this.selectedresolution.getValue().equals(SettingsImpl.SCREEN_RESOLUTION.getValue())) {
            this.setFullScreen(true);
        } else {
            this.setFullScreen(false);
        }
    }

    @Override
    public String getSelectedresolution() {
        return this.selectedresolution.getKey() + "x" + this.selectedresolution.getValue();
    }

    @Override
    public int getSelectedResolutionX() {
        return this.selectedresolution.getKey();
    }

    @Override
    public int getSelectedResolutionY() {
        return this.selectedresolution.getValue();
    }

    @Override
    public int getSelectedFPS() {
        return this.selectedFPS;
    }

    @Override
    public void setSelectedFPS(final int selectedFPS) {
        this.selectedFPS = selectedFPS;
    }

    @Override
    public double getScaleFactor() {
        return Math.min((double) this.selectedresolution.getValue() / SettingsImpl.DEFAULT_RESOLUTION.getValue(),
                (double) this.selectedresolution.getKey() / SettingsImpl.DEFAULT_RESOLUTION.getKey());
    }

    @Override
    public Set<Integer> getFpsSet() {
        return this.supportedFPS;
    }

    /**
     * Provides the resolutions supported by this screen.
     */
    private void setScreenResolutions() {
        for (int i = 3; i <= 8; i++) {
            this.supportedresolutions
                    .add(new Pair<>((int) Toolkit.getDefaultToolkit().getScreenSize().getWidth() * i / 8,
                            (int) Toolkit.getDefaultToolkit().getScreenSize().getHeight() * i / 8));
        }
    }

    @Override
    public List<String> getSupportedResolutionsList() {
        this.setScreenResolutions();

        return this.supportedresolutions.stream().distinct()
                .map(resolution -> resolution.getKey() + "x" + resolution.getValue()).collect(Collectors.toList());
    }

    @Override
    public boolean isFullScreen() {
        return this.fullScreen;
    }

    @Override
    public void setFullScreen(final boolean fullScreen) {
        this.fullScreen = fullScreen;
    }

    @Override
    public boolean isBackGroundAudioActivated() {
        return this.backgroundaudio;
    }

    @Override
    public void setBackGroundAudio(final boolean backgroundaudio) {
        this.backgroundaudio = backgroundaudio;
    }

    @Override
    public boolean isNoDamageMode() {
        return this.nodamageMode;
    }

    @Override
    public void setNoDamageMode(final boolean nodamageMode) {
        this.nodamageMode = nodamageMode;
    }

}
