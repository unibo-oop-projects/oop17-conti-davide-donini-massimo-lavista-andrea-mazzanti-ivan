package settings.observers;

import javafx.scene.control.CheckBox;
import settings.defaultsettings.SettingsImpl;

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
    public void update() {
        SettingsImpl.getSettings().setBackGroundAudio(this.bgaudiocheckbox.isSelected());
    }

}
