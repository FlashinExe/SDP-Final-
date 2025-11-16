package org.example.gallery.decorator;

import javafx.scene.effect.SepiaTone;
import javafx.scene.image.ImageView;

public class SepiaFilterDecorator extends ImageFilterDecorator {

    public SepiaFilterDecorator(DisplayableImage inner) {
        super(inner);
    }

    @Override
    public ImageView getView() {
        ImageView view = inner.getView();
        SepiaTone sepia = new SepiaTone();
        sepia.setLevel(0.8);
        view.setEffect(sepia);
        return view;
    }
}
