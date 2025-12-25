package app;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        Label title = new Label("E-Commerce Product Extractor");

        TextField fileField = new TextField();
        fileField.setPromptText("Enter HTML file path (e.g. products.html)");

        Button extractBtn = new Button("Extract Data");

        Label status = new Label();

        extractBtn.setOnAction(e -> {
            try {
                String path = fileField.getText();

                if (path.isEmpty()) {
                    status.setText("Please enter a file path");
                    return;
                }

                ProductScraper.extractProducts(path);
                status.setText("Data extracted and saved to products.csv");

            } catch (Exception ex) {
                status.setText("Error extracting data");
            }
        });

        VBox layout = new VBox(10, title, fileField, extractBtn, status);
        layout.setPadding(new Insets(15));

        stage.setScene(new Scene(layout, 400, 250));
        stage.setTitle("SCT_SD_4");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
