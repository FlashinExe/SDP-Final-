package org.example.gallery.camera;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.stream.Stream;

public class NoopCamera implements Camera {

    @Override
    public Path capture(Path directory) throws IOException {
        if (!Files.exists(directory)) {
            Files.createDirectories(directory);
        }

        try (Stream<Path> stream = Files.list(directory)) {
            Path source = stream
                    .filter(Files::isRegularFile)
                    .findFirst()
                    .orElseThrow(() -> new IOException("No source image to copy"));

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Path target = directory.resolve("capture_" + timestamp + ".jpg");

            Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
            return target;
        }
    }
}
