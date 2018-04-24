package settings.observers;

import javafx.scene.control.CheckBox;
import settings.SettingsImpl;
import settings.utilities.CheckBoxText;

/**
 * 
 * This Class implements the audio settings changes observer.
 *
 */
public class BackGroundAudioObserver extends AbstractObserver {

    private final CheckBox bgAudioCheckBox;

    /**
     * 
     * @param bgAudioCheckBox
     *            the graphic CheckBox where user can activate or deactivate the
     *            audio of the game.
     */
    public BackGroundAudioObserver(final CheckBox bgAudioCheckBox) {
        super();
        this.bgAudioCheckBox = bgAudioCheckBox;
    }

    @Override
    protected final void updateSetting() {
        SettingsImpl.getSettings().setBackGroundAudio(this.bgAudioCheckBox.isSelected());
    }

    @Override
    protected final void initialize() {
        this.bgAudioCheckBox.setSelected(SettingsImpl.getSettings().isBackGroundAudioActivated());
        this.bgAudioCheckBox.selectedProperty().addListener(e -> this.setText());
        this.setText();
    }

    private void setText() {
        this.bgAudioCheckBox.setText(
                this.bgAudioCheckBox.isSelected() ? CheckBoxText.CHECKED.getText() : CheckBoxText.UNCHECKED.getText());
    }

}
