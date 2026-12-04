/**
* Controls core game state and logic, managing mode selection (solo vs. multiplayer),
* turn-switching flow, and overall victory conditions.
*
* 
* @Project CSCI 428
* @date 11/26/ 2026
*/

package com.example.controller;

import java.util.List;

import com.example.model.Board;
import com.example.model.Difficulty;
import com.example.model.GameObject;
import com.example.model.Player;
import com.example.service.Animation;
import com.example.service.AudioHandler;
import com.example.service.GameTimer;
import com.example.view.InterfaceHandler;
import com.example.view.TileView;

import javafx.animation.PauseTransition;
import javafx.util.Duration;


public abstract class GameHandler {
    protected  AudioHandler audioHandler;
    private int currentLevel = 1;
    private Board board;
    protected InterfaceHandler interfaceHandler;
    protected GameObject firstSelected;
    protected GameObject secondSelected;
    protected boolean inputLocked = false;
    protected GameTimer timer;

    public GameHandler(Difficulty difficulty, InterfaceHandler interfaceHandler, AudioHandler audioHandler){
        this.board = new Board(difficulty);
        this.currentLevel = 1;
        this.interfaceHandler = interfaceHandler;
        this.audioHandler = audioHandler;
    }

    public void selectTile(GameObject object){
        if (inputLocked || object.getState() != GameObject.State.HIDDEN) {
            return;
        }

        object.setTileState(GameObject.State.REVEALED);
        TileView tile = interfaceHandler.getTileView(object);
        Animation.flipTile(tile, tile.getImageView(), true);
        audioHandler.playFlipFx();

        if(firstSelected == null) {
            firstSelected = object;
        } else {
            secondSelected = object;
            inputLocked = true;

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
        inputLocked = true;
        TileView tile1 = interfaceHandler.getTileView(firstSelected);
        TileView tile2 = interfaceHandler.getTileView(secondSelected);

        firstSelected.setTileState(GameObject.State.MATCHED);
        secondSelected.setTileState(GameObject.State.MATCHED);

        audioHandler.playMatchFx();
        Animation.pulseTile(tile1);
        Animation.pulseTile(tile2);

        Animation.fadeOut(tile1);
        Animation.fadeOut(tile2);
        onMatch();
        resetSelection();
        if(board.isComplete()) {
            onBoardComplete();
        }
    }

    public void handleMismatch() {
        inputLocked = true;
        TileView tile1 = interfaceHandler.getTileView(firstSelected);
        TileView tile2 = interfaceHandler.getTileView(secondSelected);

        firstSelected.setTileState(GameObject.State.HIDDEN);
        secondSelected.setTileState(GameObject.State.HIDDEN);
        
        audioHandler.playMismatchFx();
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

    protected void loadLevel(Difficulty difficulty) {
        board = new Board(difficulty);
        board.generateBoard();
        resetSelection();
    }

    protected void incrementLevel() {
        currentLevel++;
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

    public void setInputLocked(boolean locked) {
        this.inputLocked = locked;
    }

    public int getCurrentLevel(){
        return currentLevel;
    }

    public GameTimer getTimer() {
        return timer;
    }
    
    public void stopGame() {
    inputLocked = true;
    if (timer != null) timer.stopTimer();
}

    public abstract void onMatch();

    public abstract void onMismatch();

    public abstract void onBoardComplete();

    public abstract void endGame();

    public abstract List<Player> getPlayers();

    public abstract Player getActivePlayer();



}
