package org.example.gallery.strategy;

import org.example.gallery.model.GalleryImage;

import java.util.Comparator;
import java.util.List;

public class SortByRating implements SortStrategy {

    @Override
    public void sort(List<GalleryImage> images) {
        images.sort(Comparator.comparingInt(GalleryImage::getRating).reversed());
    }
}
