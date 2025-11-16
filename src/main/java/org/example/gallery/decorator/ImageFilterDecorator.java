package org.example.gallery.decorator;

import javafx.scene.image.ImageView;

public abstract class ImageFilterDecorator implements DisplayableImage {

    protected final DisplayableImage inner;

    protected ImageFilterDecorator(DisplayableImage inner) {
        this.inner = inner;
    }

    @Override
    public abstract ImageView getView();
}
