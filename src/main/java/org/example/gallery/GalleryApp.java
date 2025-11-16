package org.example.gallery;

import com.github.sarxos.webcam.Webcam;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.gallery.camera.Camera;
import org.example.gallery.camera.NoopCamera;
import org.example.gallery.camera.WebcamCameraAdapter;
import org.example.gallery.facade.GalleryFacade;
import org.example.gallery.model.GalleryModel;
import org.example.gallery.strategy.SortByDate;
import org.example.gallery.ui.GalleryController;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class GalleryApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Path imagesDir = Paths.get("images");
        if (!Files.exists(imagesDir)) {
            Files.createDirectories(imagesDir);
        }

        GalleryModel model = new GalleryModel();

        Camera camera;
        try {
            Webcam webcam = Webcam.getDefault();
            camera = new WebcamCameraAdapter(webcam);
        } catch (Throwable e) {
            camera = new NoopCamera();
        }

        GalleryFacade facade = new GalleryFacade(imagesDir, camera);
        facade.setSortStrategy(new SortByDate());

        GalleryController controller = new GalleryController(model, facade);

        controller.loadImagesFromFacade();

        Scene scene = new Scene(controller.getRoot(), 1000, 600);
        primaryStage.setTitle("Photo Gallery");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
