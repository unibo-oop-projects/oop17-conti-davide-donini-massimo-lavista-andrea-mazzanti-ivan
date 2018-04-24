package settings.observers;

import javafx.scene.control.CheckBox;
import settings.SettingsImpl;
import settings.utilities.CheckBoxText;

/**
 * 
 * This Class implements the Training Mode changes observer.
 *
 */
public class TrainingModeObserver extends AbstractObserver {

    private final CheckBox trainingModeCheckBox;

    /**
     * 
     * @param trainingModeCheckBox
     *            the graphic CheckBox where user can activate or deactivate the
     *            Training Mode.
     */
    public TrainingModeObserver(final CheckBox trainingModeCheckBox) {
        super();
        this.trainingModeCheckBox = trainingModeCheckBox;
    }

    @Override
    protected final void updateSetting() {
        SettingsImpl.getSettings().setTrainingMode(this.trainingModeCheckBox.isSelected());
    }

    @Override
    protected final void initialize() {
        this.trainingModeCheckBox.setSelected(SettingsImpl.getSettings().isTrainingMode());
        this.trainingModeCheckBox.selectedProperty().addListener(e -> this.setText());
        this.setText();
    }

    private void setText() {
        this.trainingModeCheckBox
                .setText(this.trainingModeCheckBox.isSelected() ? CheckBoxText.TRAININGMODE_CHECKED.getText()
                        : CheckBoxText.UNCHECKED.getText());
    }

}
