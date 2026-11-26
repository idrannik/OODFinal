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
import com.example.model.GameObject;
import com.example.service.GameTimer;

public abstract class GameHandler {
    private int currentLevel;
    private Board board;
    private GameObject firstSelected;
    private GameObject secondSelected;
    private boolean inputLocked;
    private GameTimer timer;

    private enum GameMode{
        SOLO, MULTIPLAYER
    }

    public void selectTile(){

    }

    public boolean checkMatch(GameObject obj){
        if(obj = other.obj){
            return true;
        }

        return false;
    }

    public abstract void endGame();

}
