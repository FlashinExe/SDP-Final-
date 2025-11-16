package org.example.gallery.strategy;

import org.example.gallery.model.GalleryImage;

import java.util.List;

public interface SortStrategy {
    void sort(List<GalleryImage> images);
}
