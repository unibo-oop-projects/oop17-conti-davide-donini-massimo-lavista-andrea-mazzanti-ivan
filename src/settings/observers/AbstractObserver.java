package settings.observers;

/**
 * This Class contains the common methods between the Settings Observer Classes.
 */
abstract class AbstractObserver implements Observer {

    private boolean initialized;

    @Override
    public void update() {
        if (this.initialized) {
            this.updateSetting();
        } else {
            this.initialize();
            this.initialized = true;
        }

    }

    protected abstract void updateSetting();

    protected abstract void initialize();
}
