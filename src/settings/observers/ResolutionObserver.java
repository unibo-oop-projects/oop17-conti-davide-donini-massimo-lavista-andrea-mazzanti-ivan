package settings.observers;

import javafx.scene.control.ComboBox;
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
    public void updateSetting() {
        SettingsImpl.getSettings().setSelectedresolution(SettingsImpl.getSettings().getSupportedResolutionsList()
                .get(this.resolutioncombobox.getSelectionModel().getSelectedIndex()));
    }

    @Override
    public void setText() {
        this.resolutioncombobox.setValue(SettingsImpl.getSettings().getSelectedresolution());
        this.resolutioncombobox.setOnMouseClicked(e -> System.out.println("asd"));
    }

}
