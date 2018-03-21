package view.controller;

import view.View;

/**
 * Factories the shared methods of the scenes.
 */
public abstract class AbstractSceneController implements SceneController {

    private View view;

    @Override
    public final void initView(final View view) {
        this.view = view;
    }

    /**
     * 
     * @return view containing scenes.
     */
    protected final View getView() {
        return this.view;
    }

}
