package settings.observers;

import javafx.scene.control.CheckBox;
import settings.defaultsettings.SettingsImpl;
import settings.utilities.CheckBoxText;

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
    public void updateSetting() {
        SettingsImpl.getSettings().setNoDamageMode(this.nodamagemodecheckbox.isSelected());
    }

    @Override
    public void setText() {
        this.nodamagemodecheckbox
                .setText(this.nodamagemodecheckbox.isSelected() ? CheckBoxText.NODAMAGEMODE_CHECKED.getText()
                        : CheckBoxText.UNCHECKED.getText());

    }

}
