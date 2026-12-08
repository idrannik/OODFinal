package com.example.controller;
import java.util.List;

import com.example.model.Difficulty;
import com.example.model.Player;
import com.example.service.AudioHandler;
import com.example.service.GameTimer;
import com.example.service.Hints;
import com.example.view.InterfaceHandler;

import javafx.animation.PauseTransition;
import javafx.util.Duration;

public class SoloGameHandler extends GameHandler implements Hints{
    private int remainingHints = 2;
    private Player player = new Player("Player 1");
    

    public SoloGameHandler(Difficulty difficulty, InterfaceHandler interfaceHandler, AudioHandler audioHandler) {
        super(difficulty, interfaceHandler, audioHandler);
        timer = new GameTimer(difficulty.getSeconds());
        timer.setOnExpire(this::endGame);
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
        System.out.println(player.getUsername() + ":\n");
        player.addScore(100);
        player.addMatch();
        interfaceHandler.updateScores(this);
        System.out.println("Score:" + player.getScore());
        System.out.println("Matches:" +player.getMatches());
    }

    @Override 
    public void onMismatch() {
        System.out.println("Incorrect Match\n");
        player.subScore(20);
        interfaceHandler.updateScores(this);
        System.out.println("Score:" + player.getScore());
        System.out.println("Matches:" +player.getMatches());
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
        String headline = getBoard().isComplete() ? "You win!" : "Time's up!";
        interfaceHandler.showResults(headline, this);
    }

    public int getRemainingHints() {
        return remainingHints;
    }

    @Override
    public void getHint() {
        if (inputLocked || remainingHints <= 0) return;
        remainingHints--;

        inputLocked = true;
        interfaceHandler.showHiddenTiles(true);

        PauseTransition pause = new PauseTransition(Duration.millis(450));
        pause.setOnFinished(event -> {
            interfaceHandler.showHiddenTiles(false);
            inputLocked = false;
        });
        pause.play();
    }

    
    @Override
    public List<Player> getPlayers() { return List.of(player); }

    @Override
    public Player getActivePlayer() { return player; }
}
