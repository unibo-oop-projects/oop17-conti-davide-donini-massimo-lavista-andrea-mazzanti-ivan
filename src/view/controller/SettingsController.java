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

import settings.defaultsettings.StaticSettings;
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
    private CheckBox bgaudiocheckbox;

    @FXML
    private CheckBox nodamagemodecheckbox;

    private final List<Observer> observers = new ArrayList<>();

    @FXML
    private void initialize() {
        this.appybutton.setDisable(true);

        this.resolutioncombobox.getItems().addAll(StaticSettings.getSupportedResolutionsList());
        this.resolutioncombobox.setValue(StaticSettings.getSelectedresolution());

        this.fpscombobox.getItems().addAll(StaticSettings.getFpsSet());
        this.fpscombobox.setValue(StaticSettings.getSelectedFPS());

        this.bgaudiocheckbox.setSelected(StaticSettings.isBackGroundAudioActivated());
        this.bgaudiocheckbox.selectedProperty().addListener(e -> {
            this.enableApplyButton();
        });
        this.manageBgAudioCheckBoxStatus();

        this.nodamagemodecheckbox.setSelected(StaticSettings.isNoDamageMode());
        this.nodamagemodecheckbox.selectedProperty().addListener(e -> {
            this.enableApplyButton();
        });
        this.manageNoDamageModeCheckBoxStatus();

        this.observers.addAll(Arrays.asList(new ResolutionObserver(this.resolutioncombobox),
                new FpsObserver(this.fpscombobox), new BackGroundAudioObserver(this.bgaudiocheckbox),
                new NoDamageModeObserver(this.nodamagemodecheckbox)));
    }

    @FXML
    private void manageBgAudioCheckBoxStatus() {
        if (this.bgaudiocheckbox.isSelected()) {
            this.bgaudiocheckbox.setText(CheckBoxText.ON.getText());
        } else {
            this.bgaudiocheckbox.setText(CheckBoxText.OFF.getText());
        }
    }

    @FXML
    private void manageNoDamageModeCheckBoxStatus() {
        if (this.nodamagemodecheckbox.isSelected()) {
            this.nodamagemodecheckbox.setText(CheckBoxText.NODAMAGEMODE_ON.getText());
        } else {
            this.nodamagemodecheckbox.setText(CheckBoxText.OFF.getText());
        }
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

        settingsToSave.put(SettingsToSave.RESOLUTION_WIDTH, StaticSettings.getSelectedResolutionX());
        settingsToSave.put(SettingsToSave.RESOLUTION_HEIGHT, StaticSettings.getSelectedResolutionY());
        settingsToSave.put(SettingsToSave.FPS, StaticSettings.getSelectedFPS());
        settingsToSave.put(SettingsToSave.BACKGROUND_AUDIO, StaticSettings.isBackGroundAudioActivated());
        settingsToSave.put(SettingsToSave.NODAMAGEMODE, StaticSettings.isNoDamageMode());

        StaticUtilities.writeSettingsToFile(settingsToSave);
    }

    private enum CheckBoxText {
        ON("ON"), NODAMAGEMODE_ON("ON (Your score will not be saved)"), OFF("OFF");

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
