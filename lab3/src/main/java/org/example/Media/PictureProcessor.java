package org.example.Media;
import java.io.File;

public interface PictureProcessor {
    Jpeg loadPicture(File f);
    void savePicture(File f);
    Jpeg addAuthorToPicture(Jpeg jpeg);
}
