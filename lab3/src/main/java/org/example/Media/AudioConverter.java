package org.example.Media;

public interface AudioConverter {
    Mp3 convertToMp3(Wave wave);
    Mp3 extractFromAvi(Avi avi);
    Mp3 extractFromMpeg(Mpeg mpeg);
}
