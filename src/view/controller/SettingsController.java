package view.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;

import settings.defaultsettings.StaticSettings;
import settings.observers.FpsObserver;
import settings.observers.Observer;
import settings.observers.ResolutionObserver;
import view.scenefactory.SceneFactoryImpl;

/**
 * 
 * Implements the settings page of the menu.
 *
 */
public class SettingsController extends AbstractSecondarySceneController {

    @FXML
    private ComboBox<String> resolutioncombobox;

    @FXML
    private ComboBox<Integer> fpscombobox;

    @FXML
    private CheckBox bgaudiocheckbox;

    @FXML
    private CheckBox efxaudiocheckbox;

    private List<Observer> observers = new ArrayList<>();

    @FXML
    private void initialize() {
        this.resolutioncombobox.getItems().addAll(StaticSettings.getSupportedResolutionsList());
        this.resolutioncombobox.setValue(StaticSettings.getSelectedresolution());

        this.fpscombobox.getItems().addAll(StaticSettings.getFpsList());
        this.fpscombobox.setValue(StaticSettings.getSelectedFPS());

        this.observers.addAll(Arrays.asList(new ResolutionObserver(this.resolutioncombobox), new FpsObserver(this.fpscombobox)));
    }

    @FXML
    private void applyChanges() {
        this.observers.forEach(observer -> observer.update());
        SceneFactoryImpl.getSceneFactoryImpl().openSettingsScene();
    }

}
