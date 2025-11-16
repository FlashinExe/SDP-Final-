package org.example.gallery.camera;

import com.github.sarxos.webcam.Webcam;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class WebcamCameraAdapter implements Camera {

    private final Webcam webcam;

    public WebcamCameraAdapter(Webcam webcam) {
        this.webcam = webcam;
    }

    @Override
    public Path capture(Path directory) throws IOException {
        if (!Files.exists(directory)) {
            Files.createDirectories(directory);
        }
        if (!webcam.isOpen()) {
            webcam.open();
        }
        BufferedImage image = webcam.getImage();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path target = directory.resolve("capture_" + timestamp + ".jpg");
        ImageIO.write(image, "JPG", target.toFile());
        return target;
    }
}
