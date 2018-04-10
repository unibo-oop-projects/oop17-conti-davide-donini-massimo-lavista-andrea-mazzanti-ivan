package view.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;

import settings.defaultsettings.SettingsImpl;
import settings.observers.BackGroundAudioObserver;
import settings.observers.FpsObserver;
import settings.observers.NoDamageModeObserver;
import settings.observers.Observer;
import settings.observers.ResolutionObserver;
import settings.utilities.SettingsToSave;
import utility.StaticUtilities;

/**
 * 
 * Implements the settings page of the menu.
 *
 */
public class SettingsController extends AbstractSecondarySceneController {

    @FXML
    private Button appybutton;
    @FXML
    private ComboBox<String> resolutioncombobox;

    @FXML
    private ComboBox<Integer> fpscombobox;

    @FXML
    private CheckBox fullscreencheckbox;

    @FXML
    private CheckBox bgaudiocheckbox;

    @FXML
    private CheckBox nodamagemodecheckbox;

    private final List<Observer> observers = new ArrayList<>();

    @FXML
    private void initialize() {
        this.appybutton.setDisable(true);

        this.resolutioncombobox.getItems().addAll(SettingsImpl.getSettings().getSupportedResolutionsList());
        this.resolutioncombobox.setValue(SettingsImpl.getSettings().getSelectedresolution());

        this.fpscombobox.getItems().addAll(SettingsImpl.getSettings().getFpsSet());
        this.fpscombobox.setValue(SettingsImpl.getSettings().getSelectedFPS());

        this.fullscreencheckbox.setSelected(SettingsImpl.getSettings().isFullScreen());
        this.fullscreencheckbox.selectedProperty().addListener(e -> {
            this.manageCheckBoxStatus(this.fullscreencheckbox);
            this.enableApplyButton();
        });
        this.manageCheckBoxStatus(this.fullscreencheckbox);

        this.bgaudiocheckbox.setSelected(SettingsImpl.getSettings().isBackGroundAudioActivated());
        this.bgaudiocheckbox.selectedProperty().addListener(e -> {
            this.manageCheckBoxStatus(this.bgaudiocheckbox);
            this.enableApplyButton();
        });
        this.manageCheckBoxStatus(this.bgaudiocheckbox);

        this.nodamagemodecheckbox.setSelected(SettingsImpl.getSettings().isNoDamageMode());
        this.nodamagemodecheckbox.selectedProperty().addListener(e -> {
            this.manageCheckBoxStatus(this.nodamagemodecheckbox);
            this.enableApplyButton();
        });
        this.manageCheckBoxStatus(this.nodamagemodecheckbox);

        this.observers.addAll(Arrays.asList(new ResolutionObserver(this.resolutioncombobox),
                new FpsObserver(this.fpscombobox), new BackGroundAudioObserver(this.bgaudiocheckbox),
                new NoDamageModeObserver(this.nodamagemodecheckbox)));
    }

    private void manageCheckBoxStatus(final CheckBox checkbox) {
        checkbox.setText(checkbox.isSelected() ? CheckBoxText.CHECKED.getText() : CheckBoxText.UNCHECKED.getText());
    }

    @FXML
    private void enableApplyButton() {
        this.appybutton.setDisable(false);
    }

    @FXML
    private void applyChanges() {
        this.observers.forEach(observer -> observer.update());
        this.saveSettingsToFile();
        this.getSceneFactory().openSettingsScene();
    }

    /**
     * Saves the settings to file.
     */
    private void saveSettingsToFile() {

        final Map<SettingsToSave, Object> settingsToSave = new HashMap<>();

        settingsToSave.put(SettingsToSave.RESOLUTION_WIDTH, SettingsImpl.getSettings().getSelectedResolutionX());
        settingsToSave.put(SettingsToSave.RESOLUTION_HEIGHT, SettingsImpl.getSettings().getSelectedResolutionY());
        settingsToSave.put(SettingsToSave.FPS, SettingsImpl.getSettings().getSelectedFPS());
        settingsToSave.put(SettingsToSave.FULLSCREEN, SettingsImpl.getSettings().isFullScreen());
        settingsToSave.put(SettingsToSave.BACKGROUND_AUDIO, SettingsImpl.getSettings().isBackGroundAudioActivated());
        settingsToSave.put(SettingsToSave.NODAMAGEMODE, SettingsImpl.getSettings().isNoDamageMode());

        StaticUtilities.writeSettingsToFile(settingsToSave);
    }

    private enum CheckBoxText {
        CHECKED("ON"), NODAMAGEMODE_CHECKED("ON (Your score will not be saved)"), UNCHECKED("OFF");

        private final String checkboxText;

        CheckBoxText(final String checkboxText) {
            this.checkboxText = checkboxText;
        }

        /**
         * Provides the text that the Settings CheckBox must display.
         * 
         * @return the CheckBox text.
         */
        public String getText() {
            return this.checkboxText;
        }
    }

}
