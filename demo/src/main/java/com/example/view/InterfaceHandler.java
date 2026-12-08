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
import com.example.model.Player;
import com.example.service.Animation;
import com.example.service.Hints;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.util.Duration;

public class InterfaceHandler {
    private final HashMap<GameObject, TileView> tileViews = new HashMap<>();
    private final Label timerLabel = new Label();
    private final HBox scoreBox = new HBox(15);
    private final VBox root = new VBox(10);
    private final Button hintButton = new Button("Hint");

    private final Button menuButton = new Button("Main Menu");
    private GameHandler currentGame;
    private Timeline intro;
    private Runnable onMainMenu;

    public InterfaceHandler(){
        root.setAlignment(Pos.CENTER);
        scoreBox.setAlignment(Pos.CENTER);

        menuButton.setOnAction(event -> {
            if (intro != null) intro.stop();
            if (currentGame != null) currentGame.stopGame();
            if (onMainMenu != null) onMainMenu.run();
        });

        hintButton.setOnAction(event -> {
        if (currentGame instanceof Hints) {
            Hints game = (Hints) currentGame;
            game.getHint();
            hintButton.setText("Hint (" + game.getRemainingHints() + ")");
        }
        });
    }

    public VBox getRoot() { 
        return root; 
    }

    public void showResults(String headline, GameHandler game) {
    if (intro != null) intro.stop();

    Label title = new Label(headline);
    title.setFont(Font.font(30));

    VBox scores = new VBox(5);
    scores.setAlignment(Pos.CENTER);
    for (Player p : game.getPlayers()) {
        scores.getChildren().add(new Label(
            p.getUsername() + ": " + p.getScore() + " points, " + p.getMatches() + " matches"));
    }

    root.getChildren().setAll(title, scores, menuButton);
}

    
    public void updateScores(GameHandler game) {
        scoreBox.getChildren().clear();
        for (Player p : game.getPlayers()) {
            Label label = new Label(p.getUsername() + ": " + p.getScore());
            label.setPadding(new Insets(5, 12, 5, 12));

            if (game.getPlayers().size() > 1 && p == game.getActivePlayer()) {
                label.setStyle("-fx-background-color: gold; -fx-background-radius: 8; -fx-font-weight: bold;");
            }
            scoreBox.getChildren().add(label);
        }
    }
    
    public void showLevel(GameHandler game) {
    currentGame = game;
    updateScores(game);
    root.getChildren().setAll(
        generateTimer(game),
        scoreBox,
        generateGrid(game.getBoard(), game),
        menuButton);
        if (game instanceof Hints) {
            hintButton.setText("Hint (" + ((Hints) game).getRemainingHints() + ")");
            root.getChildren().add(hintButton);
        }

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

       if (intro != null) intro.stop();
       intro = new Timeline(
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

    public void showHiddenTiles(boolean show) {
    for (TileView tile : tileViews.values()) {
        if (tile.getGameObject().getState() == GameObject.State.HIDDEN) {
            Animation.flipTile(tile, tile.getImageView(), show);
        }
    }
}

    public void setOnMainMenu(Runnable action) {
    onMainMenu = action;
}

}
