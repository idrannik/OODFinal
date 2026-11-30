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

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;

public class InterfaceHandler {
    private final HashMap<GameObject, TileView> tileViews = new HashMap<>();

    public GridPane generateGrid(Board board, GameHandler game){
        tileViews.clear();
        GridPane grid = new GridPane();

        for(int i = 0; i < board.getTiles().size(); i++){
            TileView tile = new TileView(board.getTiles().get(i));

            int columns = board.getColumns();

            int row = i / columns;
            int column = i % columns;

            grid.add(tile, column, row);
            tileViews.put(tile.getGameObject(), tile);

            tile.setOnMouseClicked(event ->
            game.selectTile(tile.getGameObject()));
        }

        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);

        return grid;
    }

     public TileView getTileView(GameObject object) {
        return tileViews.get(object);
    }

}
