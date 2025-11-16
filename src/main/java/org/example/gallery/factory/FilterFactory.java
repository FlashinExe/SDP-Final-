package org.example.gallery.factory;

import org.example.gallery.decorator.BaseDisplayableImage;
import org.example.gallery.decorator.DisplayableImage;
import org.example.gallery.decorator.GrayscaleFilterDecorator;
import org.example.gallery.decorator.SepiaFilterDecorator;
import org.example.gallery.model.GalleryImage;

public class FilterFactory {

    public static DisplayableImage create(FilterType type, GalleryImage image) {
        DisplayableImage base = new BaseDisplayableImage(image);
        if (type == FilterType.GRAYSCALE) {
            return new GrayscaleFilterDecorator(base);
        }
        if (type == FilterType.SEPIA) {
            return new SepiaFilterDecorator(base);
        }
        return base;
    }
}
