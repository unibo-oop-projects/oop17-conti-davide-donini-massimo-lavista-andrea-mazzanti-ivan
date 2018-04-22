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

    private final CheckBox bgaudiocheckbox;

    /**
     * 
     * @param bgaudiocheckbox
     *            the graphic CheckBox where user can activate or deactivate the
     *            audio of the game.
     */
    public BackGroundAudioObserver(final CheckBox bgaudiocheckbox) {
        super();
        this.bgaudiocheckbox = bgaudiocheckbox;
    }

    @Override
    protected final void updateSetting() {
        SettingsImpl.getSettings().setBackGroundAudio(this.bgaudiocheckbox.isSelected());
    }

    @Override
    protected final void initialize() {
        this.bgaudiocheckbox.setSelected(SettingsImpl.getSettings().isBackGroundAudioActivated());
        this.bgaudiocheckbox.selectedProperty().addListener(e -> this.setText());
        this.setText();
    }

    private void setText() {
        this.bgaudiocheckbox.setText(
                this.bgaudiocheckbox.isSelected() ? CheckBoxText.CHECKED.getText() : CheckBoxText.UNCHECKED.getText());
    }

}
