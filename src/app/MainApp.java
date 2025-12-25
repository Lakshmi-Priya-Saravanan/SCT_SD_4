package app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        Label title = new Label("E-Commerce Product Extractor");

        TextField urlField = new TextField();
        urlField.setPromptText("Enter product listing URL");

        Button extractBtn = new Button("Extract Data");

        Label status = new Label();

        extractBtn.setOnAction(e -> {
            try {
                ProductScraper scraper = new ProductScraper();
                List<String[]> products =
                        scraper.extractProducts(urlField.getText());

                CSVWriterUtil.writeToCSV(products);
                status.setText("Data extracted and saved to products.csv");

            } catch (Exception ex) {
                status.setText("Error extracting data");
            }
        });

        VBox layout = new VBox(10, title, urlField, extractBtn, status);
        layout.setStyle("-fx-padding: 20");

        stage.setTitle("SCT_SD_4");
        stage.setScene(new Scene(layout, 400, 250));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}

