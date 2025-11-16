package org.example.gallery.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GalleryModel {

    private final List<GalleryImage> images = new ArrayList<>();
    private final List<GalleryObserver> observers = new ArrayList<>();

    public void addObserver(GalleryObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(GalleryObserver observer) {
        observers.remove(observer);
    }

    public List<GalleryImage> getImages() {
        return Collections.unmodifiableList(images);
    }

    public void setImages(List<GalleryImage> newImages) {
        images.clear();
        images.addAll(newImages);
        notifyObservers();
    }

    private void notifyObservers() {
        List<GalleryImage> snapshot = Collections.unmodifiableList(new ArrayList<>(images));
        for (GalleryObserver observer : observers) {
            observer.onGalleryUpdated(snapshot);
        }
    }
}
