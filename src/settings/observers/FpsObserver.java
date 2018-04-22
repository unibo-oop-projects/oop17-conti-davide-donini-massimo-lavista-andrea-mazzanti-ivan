package settings.observers;

import javafx.scene.control.ComboBox;
import settings.SettingsImpl;

/**
 * 
 * This Class implements the frames per second setting changes observer.
 *
 */
public class FpsObserver extends AbstractObserver {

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
    protected final void updateSetting() {
        SettingsImpl.getSettings().setSelectedFPS(this.fpscombobox.getValue());
    }

    @Override
    protected final void initialize() {
        this.fpscombobox.getItems().addAll(SettingsImpl.getSettings().getSupportedFps());
        this.fpscombobox.setValue(SettingsImpl.getSettings().getSelectedFPS());
    }
}
