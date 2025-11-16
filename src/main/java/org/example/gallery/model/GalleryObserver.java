package org.example.gallery.model;

import java.util.List;

public interface GalleryObserver {
    void onGalleryUpdated(List<GalleryImage> images);
}
