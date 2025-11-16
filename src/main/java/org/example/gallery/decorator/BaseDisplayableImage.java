package org.example.gallery.decorator;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.example.gallery.model.GalleryImage;

public class BaseDisplayableImage implements DisplayableImage {

    private final GalleryImage image;

    public BaseDisplayableImage(GalleryImage image) {
        this.image = image;
    }

    @Override
    public ImageView getView() {
        Image img = new Image(image.getPath().toUri().toString(), 600, 0, true, true);
        ImageView view = new ImageView(img);
        view.setPreserveRatio(true);
        view.setFitWidth(500);
        return view;
    }
}
