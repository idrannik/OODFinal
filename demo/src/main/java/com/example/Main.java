/**
* 
*
* 
* @Project CSCI 428
* @date 11/26/ 2026
*/

package com.example;

import com.example.controller.MultiplayerGameHandler;
import com.example.controller.SoloGameHandler;
import com.example.model.Difficulty;
import com.example.service.AudioHandler;
import com.example.view.InterfaceHandler;
import com.example.view.MainMenu;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class Main extends Application {
@Override
public void start(Stage primaryStage) {

StackPane pane = new StackPane();
pane.setAlignment(Pos.CENTER);
pane.setPrefWidth(1000);
pane.setPrefHeight(1000);
pane.setPadding(new Insets(5, 5, 5, 5));




AudioHandler audioHandler = new AudioHandler();
audioHandler.playBgMusic();
audioHandler.setMusicVolume(0.1);

InterfaceHandler ui = new InterfaceHandler();

MainMenu mainMenu = new MainMenu();
mainMenu.setOnSolo(() -> {
    SoloGameHandler game = new SoloGameHandler(Difficulty.EASY, ui, audioHandler);
    game.getBoard().generateBoard();
    ui.showLevel(game);
    pane.getChildren().setAll(ui.getRoot());   // replace menu with game
});


mainMenu.setOnQuit(Platform::exit);

mainMenu.setOnMulti(() -> {
    MultiplayerGameHandler game = new MultiplayerGameHandler(Difficulty.EASY, ui, audioHandler);
    game.getBoard().generateBoard();
    ui.showLevel(game);
    pane.getChildren().setAll(ui.getRoot());   // replace menu with game
});
    
    
pane.getChildren().add(mainMenu);
ui.setOnMainMenu(() -> pane.getChildren().setAll(mainMenu));

Scene scene = new Scene(pane);
primaryStage.setTitle("Matching Game");
primaryStage.setScene(scene);
primaryStage.show();
}
public static void main(String[] args) {
launch(args);
}
}
