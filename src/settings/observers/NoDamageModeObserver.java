package settings.observers;

import javafx.scene.control.CheckBox;
import settings.defaultsettings.StaticSettings;

/**
 * 
 * Represents the No Damage Mode changes observer.
 *
 */
public final class NoDamageModeObserver implements Observer {

    private final CheckBox nodamagemodecheckbox;

    /**
     * 
     * @param nodamagemodecheckbox
     *            the graphic CheckBox where user can activate or deactivate the "No
     *            Damage Mode".
     */
    public NoDamageModeObserver(final CheckBox nodamagemodecheckbox) {
        this.nodamagemodecheckbox = nodamagemodecheckbox;
    }

    @Override
    public void update() {
        StaticSettings.setNoDamageMode(this.nodamagemodecheckbox.isSelected());
    }

}
