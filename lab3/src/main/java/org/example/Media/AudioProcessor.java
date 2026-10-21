package org.example.Media;
import java.io.File;

public interface AudioProcessor {
    Mp3 loadMusicFile(File f);
    void saveMusicFile(File f);
    Mp3 filterMusic(Mp3 mp3);
}
