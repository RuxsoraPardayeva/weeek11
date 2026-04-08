package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class DiogonalLine extends Application {

    @Override
    public void start(Stage stage) {

        // Root pane
        Pane pane = new Pane();

        // Create line from top-left
        Line line = new Line();
        line.setStartX(0);
        line.setStartY(0);

        // Bind end points to pane size
        line.endXProperty().bind(pane.widthProperty());
        line.endYProperty().bind(pane.heightProperty());

        // Style the line
        line.setStroke(Color.GREEN);
        line.setStrokeWidth(3);

        // Add to pane
        pane.getChildren().add(line);

        // Scene setup
        Scene scene = new Scene(pane, 400, 300);
        stage.setTitle("Resize-Aware Diagonal Line");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}