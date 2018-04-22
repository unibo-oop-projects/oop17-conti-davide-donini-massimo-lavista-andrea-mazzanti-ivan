package settings.observers;

import java.util.stream.Collectors;

import javafx.scene.control.ComboBox;
import settings.SettingsImpl;

/**
 * 
 * This Class implements the resolution changes observer.
 *
 */
public class ResolutionObserver extends AbstractObserver {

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
    protected final void updateSetting() {
        SettingsImpl.getSettings().setSelectedResolution(SettingsImpl.getSettings().getSupportedResolutions()
                .get(this.resolutioncombobox.getSelectionModel().getSelectedIndex()));
    }

    @Override
    protected final void initialize() {
        this.resolutioncombobox.getItems().addAll(SettingsImpl.getSettings().getSupportedResolutions().stream()
                .map(resolution -> resolution.getKey() + "x" + resolution.getValue()).collect(Collectors.toList()));

        this.resolutioncombobox.setValue(SettingsImpl.getSettings().getSelectedresolution().getKey() + "x"
                + SettingsImpl.getSettings().getSelectedresolution().getValue());

        this.resolutioncombobox.getSelectionModel()
                .select(this.resolutioncombobox.getSelectionModel().getSelectedItem());

        /*
         * Required if for some reason the selected index still equals to -1.
         */
        if (this.resolutioncombobox.getSelectionModel().getSelectedIndex() == -1) {
            this.resolutioncombobox.getSelectionModel().selectFirst();
        }
    }

}
