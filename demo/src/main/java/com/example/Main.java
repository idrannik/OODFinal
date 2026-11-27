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
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

import com.example.service.Animation;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;


public class Main extends Application {
@Override
public void start(Stage primaryStage) {
Image image = new Image(
    getClass().getResourceAsStream("/imgs/star.png")
);
ImageView cardImage = new ImageView(image);
cardImage.setFitWidth(80);
cardImage.setFitHeight(80);
cardImage.setVisible(false);
cardImage.setPreserveRatio(true);

StackPane cardContainer = new StackPane();
cardContainer.setPrefHeight(80);
cardContainer.setPrefWidth(80);
cardContainer.setPadding(new Insets(20, 20, 20, 20));
cardContainer.setCursor(Cursor.HAND);
Pane pane = new Pane();
pane.setPrefWidth(1000);
pane.setPrefHeight(700);
pane.setPadding(new Insets(5, 5, 5, 5));

Rectangle card = new Rectangle(100, 150, Color.DARKSLATEBLUE);
cardContainer.getChildren().addAll(card, cardImage);
cardContainer.setOnMouseClicked(event -> Animation.flipTile(cardContainer, cardImage, !cardImage.isVisible()));
pane.getChildren().add(cardContainer);

Text text = new Text("<---- Click me!");
text.setLayoutX(160);
text.setLayoutY(100);
pane.getChildren().add(text);

Button shake = new Button ("Shake");
shake.setOnAction(event -> Animation.shakeTile(cardContainer));
shake.setLayoutX(20);
shake.setLayoutY(200);
pane.getChildren().add(shake);

Button pulse = new Button("Pulse");
pulse.setOnAction(event -> Animation.pulseTile(cardContainer));
pulse.setLayoutX(80);
pulse.setLayoutY(200);
pane.getChildren().add(pulse);

Button fadeIn = new Button("Fade In");
fadeIn.setOnAction(event -> Animation.fadeIn(cardContainer));
fadeIn.setLayoutX(150);
fadeIn.setLayoutY(200);
pane.getChildren().add(fadeIn);

Button fadeOut = new Button("Fade out");
fadeOut.setOnAction(event -> Animation.fadeOut(cardContainer));
fadeOut.setLayoutX(220);
fadeOut.setLayoutY(200);
pane.getChildren().add(fadeOut);

Scene scene = new Scene(pane);
primaryStage.setTitle("Matching Game");
primaryStage.setScene(scene);
primaryStage.show();
}
public static void main(String[] args) {
launch(args);
}
}
