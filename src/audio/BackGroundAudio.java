package audio;

import audio.utils.AudioPaths;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * 
 * Implements a background audio.
 *
 */
public final class BackGroundAudio implements Sound {

    private final MediaPlayer mediaplayer;

    /**
     * 
     * @param path
     *            the path of the audio file.
     */
    public BackGroundAudio(final AudioPaths path) {
        final Media sound = new Media(getClass().getResource(path.toString()).toString());
        this.mediaplayer = new MediaPlayer(sound);
        this.mediaplayer.setCycleCount(MediaPlayer.INDEFINITE);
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
