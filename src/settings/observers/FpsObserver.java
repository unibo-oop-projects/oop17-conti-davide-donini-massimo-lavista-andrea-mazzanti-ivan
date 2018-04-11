package settings.observers;

import javafx.scene.control.ComboBox;
import settings.defaultsettings.SettingsImpl;

/**
 * 
 * Implements the Frame per seconds setting changes observer.
 *
 */
public final class FpsObserver implements Observer {

    private final ComboBox<Integer> fpscombobox;

    /**
     * 
     * @param fpscombobox
     *            the graphic Check Box where user can change the game frame rate.
     */
    public FpsObserver(final ComboBox<Integer> fpscombobox) {
        this.fpscombobox = fpscombobox;
    }

    @Override
    public void updateSetting() {
        SettingsImpl.getSettings().setSelectedFPS(this.fpscombobox.getValue());
    }

    @Override
    public void setText() {
        this.fpscombobox.setValue(SettingsImpl.getSettings().getSelectedFPS());
    }

}
