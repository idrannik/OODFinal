package com.example.controller;
import com.example.service.Hints;
import com.example.model.Player;

public class SoloGameHandler extends GameHandler implements Hints{
    private int remainingHints;
    private Player player;
    private int totalLevels;
    public void nextLevel(){

    }

    @Override
    public void endGame() {
        //display results

    }

    public int getRemainingHints() {
        return remainingHints;
    }

    public void getHint() {

    }

}
