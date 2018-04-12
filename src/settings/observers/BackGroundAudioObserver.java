package settings.observers;

import javafx.scene.control.CheckBox;
import settings.defaultsettings.SettingsImpl;
import settings.utilities.CheckBoxText;

/**
 * 
 * This Class implements the audio settings changes observer.
 *
 */
public final class BackGroundAudioObserver extends AbstractObserver {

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
    protected void updateSetting() {
        SettingsImpl.getSettings().setBackGroundAudio(this.bgaudiocheckbox.isSelected());
    }

    @Override
    protected void initialize() {
        this.bgaudiocheckbox.setSelected(SettingsImpl.getSettings().isBackGroundAudioActivated());
        this.bgaudiocheckbox.selectedProperty().addListener(e -> this.setText());
        this.setText();
    }

    private void setText() {
        this.bgaudiocheckbox.setText(
                this.bgaudiocheckbox.isSelected() ? CheckBoxText.CHECKED.getText() : CheckBoxText.UNCHECKED.getText());
    }

}
