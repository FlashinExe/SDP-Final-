package org.example.gallery.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.SplitPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.example.gallery.facade.GalleryFacade;
import org.example.gallery.factory.FilterFactory;
import org.example.gallery.factory.FilterType;
import org.example.gallery.model.GalleryImage;
import org.example.gallery.model.GalleryModel;
import org.example.gallery.model.GalleryObserver;
import org.example.gallery.strategy.SortByDate;
import org.example.gallery.strategy.SortByRating;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GalleryController implements GalleryObserver {

    private final GalleryModel model;
    private final GalleryFacade facade;

    private final BorderPane root;
    private final FlowPane thumbnailsPane;
    private final BorderPane previewPane;

    private final ComboBox<String> sortCombo;
    private final ComboBox<FilterType> filterCombo;
    private final ComboBox<Integer> ratingCombo;
    private final Button reloadButton;
    private final Button captureButton;
    private final Label statusLabel;

    private GalleryImage selectedImage;
    private FilterType currentFilter = FilterType.NONE;

    public GalleryController(GalleryModel model, GalleryFacade facade) {
        this.model = model;
        this.facade = facade;
        this.model.addObserver(this);

        this.root = new BorderPane();
        this.thumbnailsPane = new FlowPane();
        this.previewPane = new BorderPane();

        this.sortCombo = new ComboBox<>();
        this.filterCombo = new ComboBox<>();
        this.ratingCombo = new ComboBox<>();
        this.reloadButton = new Button("Reload");
        this.captureButton = new Button("Capture");
        this.statusLabel = new Label("Ready");

        configureUi();
        configureEvents();
    }

    public BorderPane getRoot() {
        return root;
    }

    public void loadImagesFromFacade() {
        try {
            List<GalleryImage> images = facade.loadImages();
            model.setImages(images);
            statusLabel.setText("Loaded " + images.size() + " images");
        } catch (IOException e) {
            statusLabel.setText("Error loading images");
        }
    }

    private void configureUi() {
        HBox topBar = new HBox(10);
        topBar.setPadding(new Insets(10));
        topBar.setAlignment(Pos.CENTER_LEFT);

        sortCombo.getItems().addAll("Date", "Rating");
        sortCombo.getSelectionModel().selectFirst();

        filterCombo.getItems().addAll(FilterType.NONE, FilterType.GRAYSCALE, FilterType.SEPIA);
        filterCombo.getSelectionModel().select(FilterType.NONE);

        ratingCombo.getItems().addAll(0, 1, 2, 3, 4, 5);
        ratingCombo.setDisable(true);

        topBar.getChildren().addAll(new Label("Sort"), sortCombo, new Label("Filter"), filterCombo, new Label("Rating"), ratingCombo, reloadButton, captureButton, statusLabel);

        thumbnailsPane.setPadding(new Insets(10));
        thumbnailsPane.setHgap(10);
        thumbnailsPane.setVgap(10);

        ScrollPane thumbsScroll = new ScrollPane(thumbnailsPane);
        thumbsScroll.setFitToWidth(true);
        thumbsScroll.setPrefWidth(350);

        previewPane.setPadding(new Insets(10));
        previewPane.setStyle("-fx-background-color: #202020;");

        Label placeholder = new Label("Select an image");
        placeholder.setStyle("-fx-text-fill: white;");
        previewPane.setCenter(placeholder);

        SplitPane splitPane = new SplitPane();
        splitPane.getItems().addAll(thumbsScroll, previewPane);
        splitPane.setDividerPositions(0.35);

        root.setTop(topBar);
        root.setCenter(splitPane);
    }

    private void configureEvents() {
        reloadButton.setOnAction(e -> loadImagesFromFacade());

        sortCombo.setOnAction(e -> {
            String selected = sortCombo.getSelectionModel().getSelectedItem();
            if ("Rating".equals(selected)) {
                facade.setSortStrategy(new SortByRating());
            } else {
                facade.setSortStrategy(new SortByDate());
            }
            loadImagesFromFacade();
        });

        filterCombo.setOnAction(e -> {
            currentFilter = filterCombo.getSelectionModel().getSelectedItem();
            updatePreview();
        });

        ratingCombo.setOnAction(e -> {
            if (selectedImage != null && ratingCombo.getValue() != null) {
                selectedImage.setRating(ratingCombo.getValue());
                List<GalleryImage> copy = new ArrayList<>(model.getImages());
                model.setImages(copy);
                updatePreview();
            }
        });

        captureButton.setOnAction(e -> {
            try {
                facade.captureImage();
                loadImagesFromFacade();
                statusLabel.setText("Captured image");
            } catch (IOException ex) {
                statusLabel.setText("Capture failed");
            }
        });
    }

    @Override
    public void onGalleryUpdated(List<GalleryImage> images) {
        thumbnailsPane.getChildren().clear();

        for (GalleryImage image : images) {
            ImageView thumbView = new ImageView(new Image(image.getPath().toUri().toString(), 160, 0, true, true));
            thumbView.setFitWidth(120);
            thumbView.setPreserveRatio(true);

            String labelText = image.getName() + " (" + image.getRating() + ")";
            VBox box = new VBox(5, thumbView, new Label(labelText));
            box.setAlignment(Pos.CENTER);
            box.setPadding(new Insets(5));
            box.setStyle("-fx-border-color: #cccccc; -fx-border-radius: 4;");

            box.setOnMouseClicked(e -> {
                selectedImage = image;
                ratingCombo.setDisable(false);
                ratingCombo.getSelectionModel().select(Integer.valueOf(selectedImage.getRating()));
                updatePreview();
            });

            thumbnailsPane.getChildren().add(box);
        }
    }

    private void updatePreview() {
        if (selectedImage == null) {
            return;
        }

        var displayable = FilterFactory.create(currentFilter, selectedImage);
        ImageView view = displayable.getView();

        BorderPane.setAlignment(view, Pos.CENTER);
        previewPane.setCenter(view);
    }
}
