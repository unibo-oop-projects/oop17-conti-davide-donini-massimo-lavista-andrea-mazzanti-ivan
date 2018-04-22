package settings.observers;

import javafx.scene.control.CheckBox;
import settings.SettingsImpl;
import settings.utilities.CheckBoxText;

/**
 * 
 * This Class implements the No Damage Mode changes observer.
 *
 */
public class NoDamageModeObserver extends AbstractObserver {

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
    protected final void updateSetting() {
        SettingsImpl.getSettings().setNoDamageMode(this.nodamagemodecheckbox.isSelected());
    }

    @Override
    protected final void initialize() {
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
