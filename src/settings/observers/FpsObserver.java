package settings.observers;

import javafx.scene.control.ComboBox;
import settings.defaultsettings.SettingsImpl;

/**
 * 
 * This Class implements the frames per second setting changes observer.
 *
 */
public final class FpsObserver extends AbstractObserver {

    private final ComboBox<Integer> fpscombobox;

    /**
     * 
     * @param fpscombobox
     *            the graphic CheckBox where user can change the game frame rate.
     */
    public FpsObserver(final ComboBox<Integer> fpscombobox) {
        super();
        this.fpscombobox = fpscombobox;
    }

    @Override
    protected void updateSetting() {
        SettingsImpl.getSettings().setSelectedFPS(this.fpscombobox.getValue());
    }

    @Override
    protected void initialize() {
        this.fpscombobox.getItems().addAll(SettingsImpl.getSettings().getSupportedFps());
        this.fpscombobox.setValue(SettingsImpl.getSettings().getSelectedFPS());
    }
}
