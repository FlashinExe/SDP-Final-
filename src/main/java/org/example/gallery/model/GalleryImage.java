package org.example.gallery.model;

import java.nio.file.Path;
import java.time.Instant;

public class GalleryImage {
    private final Path path;
    private final String name;
    private final Instant createdAt;
    private int rating;

    public GalleryImage(Path path, String name, Instant createdAt, int rating) {
        this.path = path;
        this.name = name;
        this.createdAt = createdAt;
        this.rating = rating;
    }

    public Path getPath() {
        return path;
    }

    public String getName() {
        return name;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return name;
    }
}
