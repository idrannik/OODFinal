package com.example.controller;
import java.util.List;

import com.example.model.Difficulty;
import com.example.model.Player;
import com.example.service.AudioHandler;
import com.example.service.GameTimer;
import com.example.view.InterfaceHandler;

import javafx.animation.PauseTransition;
import javafx.util.Duration;


public class MultiplayerGameHandler extends GameHandler {
    private Player player1;
    private Player player2;
    private Player activePlayer;
    private boolean turnTimerEnabled;
    
    public MultiplayerGameHandler(Difficulty difficulty, InterfaceHandler interfaceHandler, AudioHandler audioHandler) {
    super(difficulty, interfaceHandler, audioHandler);
    timer = new GameTimer(difficulty.getSeconds());
        timer.setOnExpire(this::endGame);
        player1 = new Player("Player 1");
        player2 = new Player("Player 2");
        activePlayer = player1;
        System.out.println("Active Player: " + activePlayer.getUsername());
    }

     public void switchTurn(){
        activePlayer = (activePlayer == player1) ? player2 : player1;
        audioHandler.playTurnFx();
        System.out.println("Active Player: " + activePlayer.getUsername());
    }


        public void nextLevel(){
        Difficulty current = getBoard().getDifficulty();
        
        int nextIndex = current.ordinal() + 1;
        if (nextIndex >= Difficulty.values().length) {
            endGame();
            return;
        }
        Difficulty next = Difficulty.values()[nextIndex];
        incrementLevel();
        loadLevel(next);
        timer = new GameTimer(next.getSeconds());
        timer.setOnExpire(this::endGame);
        interfaceHandler.showLevel(this);
    }

    @Override 
    public void onMatch() {
        System.out.println("Match Found\n");
        activePlayer.addScore(100);
        activePlayer.addMatch();
        interfaceHandler.updateScores(this);
        System.out.println(activePlayer.getUsername() + ":\n");
        System.out.println("Score:" + activePlayer.getScore());
        System.out.println("Matches:" +activePlayer.getMatches());

    }

    @Override 
    public void onMismatch() {
        System.out.println("Incorrect Match\n");
        activePlayer.subScore(20);
        System.out.println(activePlayer.getUsername() + ":\n");
        System.out.println("Score:" + activePlayer.getScore());
        System.out.println("Matches:" +activePlayer.getMatches());
        switchTurn();
        interfaceHandler.updateScores(this);
    }

    @Override 
        public void onBoardComplete(){
        timer.stopTimer();
        inputLocked = true;

        PauseTransition pause = new PauseTransition(Duration.millis(800));
        pause.setOnFinished(e -> nextLevel());
        pause.play();
    }

@Override
public void endGame() {
    inputLocked = true;
    timer.stopTimer();

    String headline;
    if (player1.getScore() == player2.getScore()) {
        headline = "It's a tie!";
    } else {
        Player winner = (player1.getScore() > player2.getScore()) ? player1 : player2;
        headline = winner.getUsername() + " wins!";
    }
    interfaceHandler.showResults(headline, this);
}

    @Override
    public List<Player> getPlayers() { return List.of(player1, player2); }

    @Override
    public Player getActivePlayer() { return activePlayer; }

}
