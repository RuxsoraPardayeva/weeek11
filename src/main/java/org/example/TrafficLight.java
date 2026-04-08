package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class TrafficLight extends Application {

    @Override
    public void start(Stage stage) {
        // Create circles
        Circle redLight = new Circle(30);
        redLight.setFill(Color.RED);
        redLight.setStroke(Color.DARKGRAY);
        redLight.setStrokeWidth(2);
        redLight.setOpacity(1.0); // active

        Circle yellowLight = new Circle(30);
        yellowLight.setFill(Color.YELLOW);
        yellowLight.setStroke(Color.DARKGRAY);
        yellowLight.setStrokeWidth(2);
        yellowLight.setOpacity(0.3); // dim

        Circle greenLight = new Circle(30);
        greenLight.setFill(Color.GREEN);
        greenLight.setStroke(Color.DARKGRAY);
        greenLight.setStrokeWidth(2);
        greenLight.setOpacity(0.3); // dim

        // Text below lights
        Text statusText = new Text("Stop");
        statusText.setFill(Color.WHITE);
        statusText.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        // VBox layout
        VBox root = new VBox(5);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(redLight, yellowLight, greenLight, statusText);

        // Scene setup
        Scene scene = new Scene(root, 200, 300);
        scene.setFill(Color.DARKGRAY);

        stage.setTitle("Traffic Light");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}