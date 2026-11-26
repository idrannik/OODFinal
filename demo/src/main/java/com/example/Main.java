/**
* Manages countdown timers for overall round limits in solo mode and per-turn action
* limits in multiplayer mode.
*
* 
* @Project CSCI 428
* @date 11/26/ 2026
*/

package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
public class Main extends Application {
@Override
public void start(Stage primaryStage) {
Object<T> obj1 = new Object(false, Circle circle);
Pane pane = new Pane();
pane.setPrefWidth(1000);
pane.setPrefHeight(700);
pane.setPadding(new Insets(5, 5, 5, 5));
Text text1 = new Text(20, 20, "Matching Game");
text1.setFont(Font.font("Courier", FontWeight.EXTRA_BOLD , FontPosture.ITALIC, 15));
text1.setTextAlignment(TextAlignment.JUSTIFY);
pane.getChildren().add(text1);
Scene scene = new Scene(pane);
primaryStage.setTitle("Matching Game");
primaryStage.setScene(scene);
primaryStage.show();
}
public static void main(String[] args) {
launch(args);
}
}
