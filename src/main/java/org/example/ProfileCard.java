package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ProfileCard extends Application {

    @Override
    public void start(Stage stage) {
        // Root layout
        BorderPane root = new BorderPane();

        // ===== TOP =====
        Label nameLabel = new Label("Ruxshona Karimova"); // fictional name
        nameLabel.setTextFill(javafx.scene.paint.Color.WHITE);
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        HBox topBox = new HBox(nameLabel);
        topBox.setPadding(new Insets(12));
        topBox.setStyle("-fx-background-color: #2C3E50;");
        topBox.setAlignment(Pos.CENTER_LEFT);

        // ===== CENTER =====
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        // Row 1
        grid.add(new Label("Department:"), 0, 0);
        grid.add(new Label("Computer Science"), 1, 0);

        // Row 2
        grid.add(new Label("Year:"), 0, 1);
        grid.add(new Label("2nd Year"), 1, 1);

        // Row 3
        grid.add(new Label("GPA:"), 0, 2);
        grid.add(new Label("3.8"), 1, 2);

        // ===== BOTTOM =====
        Label footer = new Label("New Uzbekistan University");
        footer.setPadding(new Insets(8));
        footer.setStyle("-fx-background-color: #ECF0F1; -fx-font-size: 13;");
        footer.setMaxWidth(Double.MAX_VALUE);
        footer.setAlignment(Pos.CENTER);

        // ===== SET REGIONS =====
        root.setTop(topBox);
        root.setCenter(grid);
        root.setBottom(footer);

        // Scene
        Scene scene = new Scene(root, 400, 250);
        stage.setTitle("Profile Card");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}