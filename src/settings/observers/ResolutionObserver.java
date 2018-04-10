package settings.observers;

import javafx.scene.control.ComboBox;
import javafx.util.Pair;
import settings.defaultsettings.SettingsImpl;

/**
 * 
 * Represents the resolution setting changes observer.
 *
 */
public final class ResolutionObserver implements Observer {

    private final ComboBox<String> resolutioncombobox;

    /**
     * 
     * @param resolutioncombobox
     *            the graphic ComboBox where user can change the game resolution.
     */
    public ResolutionObserver(final ComboBox<String> resolutioncombobox) {
        this.resolutioncombobox = resolutioncombobox;
    }

    @Override
    public void update() {
        final String[] comboboxresolution = this.resolutioncombobox.getValue().split("x");

        SettingsImpl.getSettings().setSelectedresolution(new Pair<Integer, Integer>(Integer.parseInt(comboboxresolution[0]),
                Integer.parseInt(comboboxresolution[1])));
    }

}
