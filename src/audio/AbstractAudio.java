package audio;

import audio.utils.AudioPaths;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import settings.defaultsettings.SettingsImpl;

/**
 * 
 * This Class factories the shared methods of the game's sounds.
 *
 */
public class AbstractAudio implements Sound {

    private final MediaPlayer mediaplayer;

    /**
     * 
     * @param path
     *            the path of the audio file.
     */
    public AbstractAudio(final AudioPaths path) {
        final Media sound = new Media(getClass().getResource(path.toString()).toString());
        this.mediaplayer = new MediaPlayer(sound);
    }

    @Override
    public void play() {
        if (SettingsImpl.getSettings().isBackGroundAudioActivated()) {
            this.mediaplayer.play();
        }
    }

    @Override
    public void pause() {
        this.mediaplayer.pause();
    }

    @Override
    public void stop() {
        this.mediaplayer.stop();
    }

    /**
     * 
     * @return the MediaPlayer audio.
     */
    protected MediaPlayer getMediaplayer() {
        return mediaplayer;
    }

}
