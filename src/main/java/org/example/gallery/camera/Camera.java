package org.example.gallery.camera;

import java.io.IOException;
import java.nio.file.Path;

public interface Camera {
    Path capture(Path directory) throws IOException;
}
