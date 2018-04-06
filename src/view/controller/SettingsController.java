package view.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
        this.nodamagemodecheckbox.setSelected(StaticSettings.isNoDamageMode());

        if (this.bgaudiocheckbox.isSelected()) {
            this.bgaudiocheckbox.setText("ON");
        } else {
            this.bgaudiocheckbox.setText("OFF");
        }

        this.bgaudiocheckbox.selectedProperty().addListener(e -> {
            if (this.bgaudiocheckbox.isSelected()) {
                this.bgaudiocheckbox.setText("ON");
            } else {
                this.bgaudiocheckbox.setText("OFF");
            }
        });

        if (this.nodamagemodecheckbox.isSelected()) {
            this.nodamagemodecheckbox.setText("ON (Your score will not be saved)");
        } else {
            this.nodamagemodecheckbox.setText("OFF");
        }

        this.nodamagemodecheckbox.selectedProperty().addListener(e -> {
            if (this.nodamagemodecheckbox.isSelected()) {
                this.nodamagemodecheckbox.setText("ON (Your score will not be saved)");
            } else {
                this.nodamagemodecheckbox.setText("OFF");
            }
        });

        this.observers.addAll(Arrays.asList(new ResolutionObserver(this.resolutioncombobox),
                new FpsObserver(this.fpscombobox), new BackGroundAudioObserver(this.bgaudiocheckbox),
                new NoDamageModeObserver(this.nodamagemodecheckbox)));
    }

    @FXML
    private void applyChanges() {
        this.observers.forEach(observer -> observer.update());
        this.getSceneFactory().openSettingsScene();
    }

    @FXML
    private void enableApplyButton() {
        this.appybutton.setDisable(false);
    }

}
