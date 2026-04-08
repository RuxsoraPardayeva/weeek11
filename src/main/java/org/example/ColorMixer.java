package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ColorMixer extends Application {
    @Override
    public void start(Stage stage){
        double R=0.5;
        double G=1;
        double B=1;

        Rectangle rect = new Rectangle(200, 200);
        Color color = new Color(R,G,B,1);
        rect.setFill(color);

        Text statusText = new Text("R: "+R+".xx  "+"G: "+G+".xx  "+"B: "+B+".xx");
        statusText.setFill(Color.BLACK);
        VBox vbox = new VBox(8);
        vbox.setPadding(new Insets(20));
        vbox.setAlignment(Pos.CENTER);
        vbox.getChildren().addAll(rect,statusText);
        Text hex = new Text(String.format("#%02x%02x%02x", R, G, B));
        hex.setFill(Color.BLACK);




        // Scene
        Scene scene = new Scene(vbox, 400, 400);


        stage.setTitle("ColorMixer");
        stage.setScene(scene);
        stage.show();
    }
}
