package settings.observers;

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
