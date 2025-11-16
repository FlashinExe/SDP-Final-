package org.example.gallery.decorator;

import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.ImageView;

public class GrayscaleFilterDecorator extends ImageFilterDecorator {

    public GrayscaleFilterDecorator(DisplayableImage inner) {
        super(inner);
    }

    @Override
    public ImageView getView() {
        ImageView view = inner.getView();
        ColorAdjust adjust = new ColorAdjust();
        adjust.setSaturation(-1.0);
        view.setEffect(adjust);
        return view;
    }
}
