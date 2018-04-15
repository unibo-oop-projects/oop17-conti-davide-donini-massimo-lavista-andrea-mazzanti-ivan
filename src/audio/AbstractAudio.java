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
        final Media sound = new Media(getClass().getResource(path.getPath()).toExternalForm());
        this.mediaplayer = new MediaPlayer(sound);
    }

    /**
     * Plays the sound in the default way. This method can be overridden if a
     * particular Audio Class must play a sound in a different way.
     */
    @Override
    public void play() {
        if (SettingsImpl.getSettings().isBackGroundAudioActivated()) {
            this.mediaplayer.play();
        }
    }

    /**
     * Pauses the sound in the default way. This method can be overridden if a
     * particular Audio Class must implement pause in a different way.
     */
    @Override
    public void pause() {
        this.mediaplayer.pause();
    }

    /**
     * Stops the sound in the default way. This method can be overridden if a
     * particular Audio Class must implement stop in a different way.
     */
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
