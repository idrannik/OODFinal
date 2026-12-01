package com.example.controller;
import com.example.service.AudioHandler;
import com.example.service.Hints;
import com.example.view.InterfaceHandler;
import com.example.service.GameTimer;


import com.example.model.Difficulty;
import com.example.model.Player;

public class SoloGameHandler extends GameHandler implements Hints{
    private int remainingHints;
    private Player player;
    private int totalLevels;
    
    

    public SoloGameHandler(Difficulty difficulty, InterfaceHandler interfaceHandler, AudioHandler audioHandler) {
    super(difficulty, interfaceHandler, audioHandler);
    timer = new GameTimer(difficulty.getSeconds());
    timer.setOnExpire(this::endGame);

    }

    public void nextLevel(){
        
    }

    @Override 
    public void onMatch() {
        System.out.println("Match Found");
    }

    @Override 
    public void onMismatch() {
        System.out.println("Incorrect Match");
    }

    @Override 
        public void onBoardComplete(){
            if (getCurrentLevel() < totalLevels) {
            nextLevel();
        } else {
            endGame();
        }
    }

    @Override
    public void endGame() {
        //display results
        System.out.println("You win!");
    }

    public int getRemainingHints() {
        return remainingHints;
    }

    public void getHint() {

    }

}
