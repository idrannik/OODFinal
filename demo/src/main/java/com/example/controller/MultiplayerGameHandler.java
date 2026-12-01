package com.example.controller;
import com.example.model.Difficulty;
import com.example.model.Player;
import com.example.service.AudioHandler;
import com.example.view.InterfaceHandler;


public class MultiplayerGameHandler extends GameHandler {
    private Player player1;
    private Player player2;
    private Player activePlayer;
    private boolean turnTimerEnabled;
    
    public MultiplayerGameHandler(Difficulty difficulty, InterfaceHandler interfaceHandler, AudioHandler audioHandler) {
    super(difficulty, interfaceHandler, audioHandler);

    }

     public void switchTurn(){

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
        
    }

    @Override
    public void endGame() {
        //determine winner and display results

    }

}
