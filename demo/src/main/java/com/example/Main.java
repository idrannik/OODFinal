/**
* Manages countdown timers for overall round limits in solo mode and per-turn action
* limits in multiplayer mode.
*
* 
* @Project CSCI 428
* @date 11/26/ 2026
*/

package com.example;

import com.example.model.GameObject;
import com.example.service.Animation;
import com.example.view.TileView;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;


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

Rectangle card = new Rectangle(100, 150, Color.LIGHTSTEELBLUE);
cardContainer.getChildren().addAll(card, cardImage);
cardContainer.setOnMouseClicked(event -> Animation.flipTile(cardContainer, cardImage, !cardImage.isVisible()));

GameObject object = new GameObject(GameObject.ObjectType.CROSS);       // tile view card creation
TileView tile = new TileView(object);

GameObject object2 = new GameObject(GameObject.ObjectType.MOON);
TileView tile2 = new TileView(object2);

Text text = new Text("<---- Click me!");
text.setLayoutX(500);
text.setLayoutY(100);
pane.getChildren().add(text);

Button shake = new Button ("Shake");
shake.setOnAction(event -> Animation.shakeTile(cardContainer));
shake.setLayoutX(20);
shake.setLayoutY(250);
pane.getChildren().add(shake);

Button pulse = new Button("Pulse");
pulse.setOnAction(event -> Animation.pulseTile(cardContainer));
pulse.setLayoutX(80);
pulse.setLayoutY( 250);
pane.getChildren().add(pulse);

Button fadeIn = new Button("Fade In");
fadeIn.setOnAction(event -> Animation.fadeIn(cardContainer));
fadeIn.setLayoutX(150);
fadeIn.setLayoutY(250);
pane.getChildren().add(fadeIn);

Button fadeOut = new Button("Fade out");
fadeOut.setOnAction(event -> Animation.fadeOut(cardContainer));
fadeOut.setLayoutX(220);
fadeOut.setLayoutY(250);
pane.getChildren().add(fadeOut);

GridPane grid = new GridPane();
grid.add(cardContainer, 0, 0);
grid.add(tile, 1, 0);
grid.add(tile2, 2, 0);
grid.setHgap(10);
grid.setVgap(10);
grid.setPadding(new Insets(20));
grid.setAlignment(Pos.CENTER);
pane.getChildren().add(grid);

Scene scene = new Scene(pane);
primaryStage.setTitle("Matching Game");
primaryStage.setScene(scene);
primaryStage.show();
}
public static void main(String[] args) {
launch(args);
}
}
