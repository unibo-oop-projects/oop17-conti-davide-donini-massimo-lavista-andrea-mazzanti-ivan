package audio.utils;

/**
 * 
 * Enumeration that contains the path of the audio files.
 * 
 *
 */
public enum AudioPaths {
    /**
     * The path of the background audio.
     */
    BACKGROUND("background.mp3");

    private static final String PATH = "/audio/";
    private final String audioName;

    AudioPaths(final String audioName) {
        this.audioName = audioName;
    }

    /**
     * Provides the string of the audio file path.
     * 
     * @return the scenes name string.
     */
    public String toString() {
        return AudioPaths.PATH + this.audioName;
    }

}
