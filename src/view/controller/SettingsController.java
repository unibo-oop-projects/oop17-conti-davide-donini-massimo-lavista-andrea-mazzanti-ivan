package view.controller;

import java.util.ArrayList;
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
    private CheckBox bgaudiocheckbox;

    @FXML
    private CheckBox nodamagemodecheckbox;

    private final List<Observer> observers = new ArrayList<>();

    @FXML
    private void initialize() {

        /*
         * this.observers.addAll(Arrays.asList(new
         * ResolutionObserver(this.resolutioncombobox), new
         * FpsObserver(this.fpscombobox), new
         * BackGroundAudioObserver(this.bgaudiocheckbox), new
         * NoDamageModeObserver(this.nodamagemodecheckbox)));
         */

        this.observers.add(new ResolutionObserver(this.resolutioncombobox));
        this.observers.add(new FpsObserver(this.fpscombobox));
        this.observers.add(new BackGroundAudioObserver(this.bgaudiocheckbox));
        this.observers.add(new NoDamageModeObserver(this.nodamagemodecheckbox));

        this.observers.stream().forEach(observer -> observer.update());

        this.appybutton.setDisable(true);

    }

    @FXML
    private void enableApplyButton() {
        this.appybutton.setDisable(false);
    }

    @FXML
    private void applyChanges() {
        this.observers.stream().forEach(observer -> observer.update());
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

}
