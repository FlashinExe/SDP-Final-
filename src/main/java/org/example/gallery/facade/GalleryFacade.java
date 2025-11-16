package org.example.gallery.facade;

import org.example.gallery.camera.Camera;
import org.example.gallery.model.GalleryImage;
import org.example.gallery.strategy.SortStrategy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GalleryFacade {

    private final Path directory;
    private final Camera camera;
    private SortStrategy sortStrategy;

    public GalleryFacade(Path directory, Camera camera) {
        this.directory = directory;
        this.camera = camera;
    }

    public void setSortStrategy(SortStrategy sortStrategy) {
        this.sortStrategy = sortStrategy;
    }

    public List<GalleryImage> loadImages() throws IOException {
        List<GalleryImage> list = new ArrayList<>();

        if (!Files.exists(directory)) {
            return list;
        }

        List<Path> files = Files.list(directory)
                .filter(p -> {
                    String name = p.getFileName().toString().toLowerCase();
                    return name.endsWith(".jpg") || name.endsWith(".jpeg") || name.endsWith(".png");
                })
                .collect(Collectors.toList());

        for (Path p : files) {
            BasicFileAttributes attrs = Files.readAttributes(p, BasicFileAttributes.class);
            Instant created = attrs.creationTime().toInstant();
            String name = p.getFileName().toString();
            list.add(new GalleryImage(p, name, created, 0));
        }

        if (sortStrategy != null) {
            sortStrategy.sort(list);
        }

        return list;
    }

    public void captureImage() throws IOException {
        camera.capture(directory);
    }
}
