package org.example.Media;

import java.io.File;

public interface VideoProcessor {
    Mpeg loadVideoFile(File f);
    void saveVideoFile(File f);
    Mpeg filterVideo(Mpeg mpeg);
}
