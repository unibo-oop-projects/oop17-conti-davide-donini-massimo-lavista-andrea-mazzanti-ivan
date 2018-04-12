package settings.observers;

import javafx.scene.control.CheckBox;
import settings.defaultsettings.SettingsImpl;
import settings.utilities.CheckBoxText;

/**
 * 
 * This Class implements the No Damage Mode changes observer.
 *
 */
public final class NoDamageModeObserver extends AbstractObserver {

    private final CheckBox nodamagemodecheckbox;

    /**
     * 
     * @param nodamagemodecheckbox
     *            the graphic CheckBox where user can activate or deactivate the "No
     *            Damage Mode".
     */
    public NoDamageModeObserver(final CheckBox nodamagemodecheckbox) {
        super();
        this.nodamagemodecheckbox = nodamagemodecheckbox;
    }

    @Override
    protected void updateSetting() {
        SettingsImpl.getSettings().setNoDamageMode(this.nodamagemodecheckbox.isSelected());
    }

    @Override
    protected void initialize() {
        this.nodamagemodecheckbox.setSelected(SettingsImpl.getSettings().isNoDamageMode());
        this.nodamagemodecheckbox.selectedProperty().addListener(e -> this.setText());
        this.setText();
    }

    private void setText() {
        this.nodamagemodecheckbox
                .setText(this.nodamagemodecheckbox.isSelected() ? CheckBoxText.NODAMAGEMODE_CHECKED.getText()
                        : CheckBoxText.UNCHECKED.getText());
    }

}
