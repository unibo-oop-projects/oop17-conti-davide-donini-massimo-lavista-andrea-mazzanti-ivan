package settings.observers;

import javafx.scene.control.CheckBox;
import settings.defaultsettings.SettingsImpl;
import settings.utilities.CheckBoxText;

/**
 * 
 * Represents the Audio settings changes observer.
 *
 */
public final class BackGroundAudioObserver implements Observer {

    private final CheckBox bgaudiocheckbox;

    /**
     * 
     * @param bgaudiocheckbox
     *            the graphic CheckBox where user can activate or deactivate the
     *            audio of the game.
     */
    public BackGroundAudioObserver(final CheckBox bgaudiocheckbox) {
        this.bgaudiocheckbox = bgaudiocheckbox;
    }

    @Override
    public void updateSetting() {
        SettingsImpl.getSettings().setBackGroundAudio(this.bgaudiocheckbox.isSelected());
    }

    @Override
    public void setText() {
        this.bgaudiocheckbox.setText(this.bgaudiocheckbox.isSelected() ? CheckBoxText.CHECKED.getText() : CheckBoxText.UNCHECKED.getText());

    }

}
