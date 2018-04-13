package sound;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * 
 * Defines the sound.
 *
 */
public final class SoundImpl implements Sound {

    private final MediaPlayer mediaplayer;

    /**
     * 
     * @param path
     *          the path's sound.
     */
    public SoundImpl(final String path) {
        final Media sound = new Media(getClass().getResource(path).toString());
        this.mediaplayer = new MediaPlayer(sound);
    }

    @Override
    public void play() {
        this.mediaplayer.play();
    }

    @Override
    public void pause() {
        this.mediaplayer.pause(); 
    }

    @Override
    public void stop() {
        this.mediaplayer.stop();
    }
}
