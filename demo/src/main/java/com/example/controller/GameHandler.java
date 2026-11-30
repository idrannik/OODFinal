/**
* Controls core game state and logic, managing mode selection (solo vs. multiplayer),
* turn-switching flow, and overall victory conditions.
*
* 
* @Project CSCI 428
* @date 11/26/ 2026
*/

package com.example.controller;

import com.example.model.Board;
import com.example.model.Difficulty;
import com.example.model.GameObject;
import com.example.service.GameTimer;
import com.example.view.TileView;

import javafx.animation.PauseTransition;

import com.example.view.InterfaceHandler;
import com.example.service.Animation;
import javafx.util.Duration;


public abstract class GameHandler {
    private int currentLevel;
    private Board board;
    private InterfaceHandler interfaceHandler;
    private GameObject firstSelected;
    private GameObject secondSelected;
    private boolean inputLocked = false;
    private GameTimer timer;

    private enum GameMode{
        SOLO, MULTIPLAYER
    }

    public GameHandler(Difficulty difficulty, InterfaceHandler interfaceHandler){
        this.board = new Board(difficulty);
        this.currentLevel = 1;
        this.interfaceHandler = interfaceHandler;
    }

    public void selectTile(GameObject object){
        if (inputLocked || object.getState() != GameObject.State.HIDDEN) {
            return;
        }

        object.setTileState(GameObject.State.REVEALED);
        TileView tile = interfaceHandler.getTileView(object);
        Animation.flipTile(tile, tile.getImageView(), true);

        if(firstSelected == null) {
            firstSelected = object;
        } else {
            secondSelected = object;
            inputLocked = true;
            checkMatch();

            PauseTransition pause = new PauseTransition(Duration.millis(400));
           pause.setOnFinished(event -> {
                if (checkMatch()) {
                    handleMatch();
                } else {
                    handleMismatch();
                }
            });

            pause.play();
        }

    }

    public boolean checkMatch(){
        return firstSelected.matches(secondSelected);
    }

    public void handleMatch() {
        TileView tile1 = interfaceHandler.getTileView(firstSelected);
        TileView tile2 = interfaceHandler.getTileView(secondSelected);

        firstSelected.setTileState(GameObject.State.MATCHED);
        secondSelected.setTileState(GameObject.State.MATCHED);

        Animation.pulseTile(tile1);
        Animation.pulseTile(tile2);

        Animation.fadeOut(tile1);
        Animation.fadeOut(tile2);
        onMatch();
        resetSelection();
    }

    public void handleMismatch() {
        TileView tile1 = interfaceHandler.getTileView(firstSelected);
        TileView tile2 = interfaceHandler.getTileView(secondSelected);

        firstSelected.setTileState(GameObject.State.HIDDEN);
        secondSelected.setTileState(GameObject.State.HIDDEN);
        
        Animation.shakeTile(tile1);
        Animation.shakeTile(tile2);

        PauseTransition pause = new PauseTransition(Duration.millis(350));

        pause.setOnFinished(event -> {
            Animation.flipTile(tile1, tile1.getImageView(), false);
            Animation.flipTile(tile2, tile2.getImageView(), false);
        });

        pause.play();
        onMismatch();
        resetSelection();
    }

      public void resetSelection(){
        firstSelected = null;
        secondSelected = null;
        inputLocked = false;
    }

    public boolean isInputLocked(){
        return inputLocked;
    }

    public Board getBoard() {
        return board;
    }

    public abstract void onMatch();

    public abstract void onMismatch();

    public abstract void onBoardComplete();

    public abstract void endGame();

}
