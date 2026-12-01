/**
* Handles screen navigation and UI scene switching between the start menu, active
* gameplay views, and the game-over screen.
*
* 
* @Project CSCI 428
* @date 11/26/ 2026
*/

package com.example.view;

import java.util.HashMap;

import com.example.controller.GameHandler;
import com.example.model.Board;
import com.example.model.GameObject;
import com.example.view.InterfaceHandler;
import com.example.service.Animation;
import javafx.util.Duration;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class InterfaceHandler {
    private final HashMap<GameObject, TileView> tileViews = new HashMap<>();
    private final Label timerLabel = new Label();
    private final VBox root = new VBox(10);

    public InterfaceHandler(){
        root.setAlignment(Pos.CENTER);
    }

    public VBox getRoot() { 
        return root; 
    }

    public void showLevel(GameHandler game) {
        root.getChildren().setAll(
            generateTimer(game),
            generateGrid(game.getBoard(), game)
        );
    }
    
    public GridPane generateGrid(Board board, GameHandler game){
        game.setInputLocked(true);
        tileViews.clear();
        GridPane grid = new GridPane();

        for(int i = 0; i < board.getTiles().size(); i++){
            TileView tile = new TileView(board.getTiles().get(i));

            int columns = board.getColumns();

            int row = i / columns;
            int column = i % columns;

            grid.add(tile, column, row);
            tileViews.put(tile.getGameObject(), tile);

            tile.setOpacity(0.0);
            PauseTransition delay = new PauseTransition(
                Duration.millis(i * 50)
            );

            delay.setOnFinished(event -> Animation.fadeIn(tile));  // fade-in tiles in when drawn after delay
            delay.play();

            tile.setOnMouseClicked(event ->
            game.selectTile(tile.getGameObject()));
        }

        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);

        Timeline intro = new Timeline(
            new KeyFrame(Duration.millis(1700), event -> revealAllTiles()),     // pre-game memorization section
            new KeyFrame(Duration.millis(4000), event -> hideAllTiles()),
            new KeyFrame(Duration.millis(4300), event -> {
                game.setInputLocked(false);
                game.getTimer().startTimer();
            })
        );

        intro.play();
        return grid;
    }

    public Label generateTimer(GameHandler game) {
        timerLabel.textProperty().unbind();

        timerLabel.textProperty().bind(
            game.getTimer().secondsProperty().asString("Time: %d")
        );

        return timerLabel;
    }

     public TileView getTileView(GameObject object) {
        return tileViews.get(object);
    }

    public void revealAllTiles() {
        for (TileView tile : tileViews.values()){
            Animation.flipTile(tile, tile.getImageView(), true);
        }
    }

    public void hideAllTiles() {
        for (TileView tile : tileViews.values()){
        Animation.flipTile(tile, tile.getImageView(), false);
        }
    }

}
