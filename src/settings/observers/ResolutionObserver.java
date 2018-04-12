package settings.observers;

import java.util.stream.Collectors;

import javafx.scene.control.ComboBox;
import settings.defaultsettings.SettingsImpl;

/**
 * 
 * This Class implements the resolution changes observer.
 *
 */
public final class ResolutionObserver extends AbstractObserver {

    private final ComboBox<String> resolutioncombobox;

    /**
     * 
     * @param resolutioncombobox
     *            the graphic ComboBox where user can change the game resolution.
     */
    public ResolutionObserver(final ComboBox<String> resolutioncombobox) {
        super();
        this.resolutioncombobox = resolutioncombobox;
    }

    @Override
    protected void updateSetting() {
        SettingsImpl.getSettings().setSelectedresolution(SettingsImpl.getSettings().getSupportedResolutionsList()
                .get(this.resolutioncombobox.getSelectionModel().getSelectedIndex()));
    }

    @Override
    protected void initialize() {
        this.resolutioncombobox.getItems().addAll(SettingsImpl.getSettings().getSupportedResolutionsList().stream()
                .map(resolution -> resolution.getKey() + "x" + resolution.getValue()).collect(Collectors.toList()));

        this.resolutioncombobox.setValue(SettingsImpl.getSettings().getSelectedresolution().getKey() + "x"
                + SettingsImpl.getSettings().getSelectedresolution().getValue());
    }

}
