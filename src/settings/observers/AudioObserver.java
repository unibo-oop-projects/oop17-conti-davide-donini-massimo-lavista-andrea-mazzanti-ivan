package settings.observers;

import javafx.scene.control.CheckBox;
import settings.defaultsettings.StaticSettings;

/**
 * 
 * Represents the Audio settings changes observer.
 *
 */
public final class AudioObserver implements Observer {

    private final CheckBox bgaudiocheckbox;

    /**
     * 
     * @param bgaudiocheckbox
     *            the graphic CheckBox where user can activate or deactivate the
     *            audio of the game.
     */
    public AudioObserver(final CheckBox bgaudiocheckbox) {
        this.bgaudiocheckbox = bgaudiocheckbox;
    }

    @Override
    public void update() {
        StaticSettings.setNoDamageMode(this.bgaudiocheckbox.isSelected());
    }

}
