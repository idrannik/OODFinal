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
import com.example.service.AudioHandler;
import com.example.view.InterfaceHandler;
import com.example.view.TileView;
import com.example.controller.SoloGameHandler;
import com.example.model.Board;
import com.example.model.Difficulty;
import com.example.service.AudioHandler;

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
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;


public class Main extends Application {
@Override
public void start(Stage primaryStage) {
// Image image = new Image(
//     getClass().getResourceAsStream("/imgs/star.png")
// );
// ImageView cardImage = new ImageView(image);
// cardImage.setFitWidth(80);
// cardImage.setFitHeight(80);
// cardImage.setVisible(false);
// cardImage.setPreserveRatio(true);


// StackPane cardContainer = new StackPane();
// cardContainer.setPrefHeight(80);
// cardContainer.setPrefWidth(80);
// cardContainer.setPadding(new Insets(20, 20, 20, 20));
// cardContainer.setCursor(Cursor.HAND);

Pane pane = new Pane();
pane.setPrefWidth(1000);
pane.setPrefHeight(800);
pane.setPadding(new Insets(5, 5, 5, 5));


AudioHandler audioHandler = new AudioHandler();
audioHandler.playBgMusic();
audioHandler.setMusicVolume(0.1);

InterfaceHandler ui = new InterfaceHandler();

SoloGameHandler game = new SoloGameHandler(Difficulty.MEDIUM, ui, audioHandler);

game.getBoard().generateBoard();

GridPane grid = ui.generateGrid(game.getBoard(), game);

pane.getChildren().add(grid);

VBox layout = new VBox(10);
layout.setAlignment(Pos.CENTER);
layout.getChildren().addAll(
    ui.generateTimer(game),
    grid
);

pane.getChildren().add(layout);


// Board board = new Board(Difficulty.EASY);
// board.generateBoard();

// InterfaceHandler ui = new InterfaceHandler();
// pane.getChildren().add(ui.generateGrid(board));

// Rectangle card = new Rectangle(100, 150, Color.LIGHTSTEELBLUE);
// cardContainer.getChildren().addAll(card, cardImage);
// cardContainer.setOnMouseClicked(event -> Animation.flipTile(cardContainer, cardImage, !cardImage.isVisible()));
// cardContainer.setLayoutX(750);
// cardContainer.setLayoutY(150);
// pane.getChildren().add(cardContainer);

// Text text = new Text("<---- Click me!");
// text.setLayoutX(600);
// text.setLayoutY(100);
// pane.getChildren().add(text);

// Button shake = new Button ("Shake");
// shake.setOnAction(event -> Animation.shakeTile(cardContainer));
// shake.setLayoutX(700);
// shake.setLayoutY(400);
// pane.getChildren().add(shake);

// Button pulse = new Button("Pulse");
// pulse.setOnAction(event -> Animation.pulseTile(cardContainer));
// pulse.setLayoutX(770);
// pulse.setLayoutY( 400);
// pane.getChildren().add(pulse);

// Button fadeIn = new Button("Fade In");
// fadeIn.setOnAction(event -> Animation.fadeIn(cardContainer));
// fadeIn.setLayoutX(830);
// fadeIn.setLayoutY(400);
// pane.getChildren().add(fadeIn);

// Button fadeOut = new Button("Fade out");
// fadeOut.setOnAction(event -> Animation.fadeOut(cardContainer));
// fadeOut.setLayoutX(900);
// fadeOut.setLayoutY(400);
// pane.getChildren().add(fadeOut);


Scene scene = new Scene(pane);
primaryStage.setTitle("Matching Game");
primaryStage.setScene(scene);
primaryStage.show();
}
public static void main(String[] args) {
launch(args);
}
}
