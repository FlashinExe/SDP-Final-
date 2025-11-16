package org.example.gallery.strategy;

import org.example.gallery.model.GalleryImage;

import java.util.Comparator;
import java.util.List;

public class SortByDate implements SortStrategy {

    @Override
    public void sort(List<GalleryImage> images) {
        images.sort(Comparator.comparing(GalleryImage::getCreatedAt));
    }
}
