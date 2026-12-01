/**
* Manages countdown timers for overall round limits in solo mode and per-turn action
* limits in multiplayer mode.
*
* 
* @Project CSCI 428
* @date 11/26/ 2026
*/


package com.example.service;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

public class GameTimer {
    private int remainingSeconds;
    private int initialSeconds;
    private Timeline timeline;

    public GameTimer(int seconds){
        initialSeconds = seconds;
        remainingSeconds = seconds;

        timeline = new Timeline(
            new KeyFrame(Duration.seconds(1), event -> {
                if (remainingSeconds > 0) {
                    remainingSeconds--;
                }
                if (remainingSeconds == 0){
                    stopTimer();
                }
            })
        );

        timeline.setCycleCount(Timeline.INDEFINITE);
    }


    public void startTimer(){
        if(remainingSeconds > 0){
            timeline.play();
        }
    }

    public void pauseTimer(){
        timeline.pause();
    }

    public void stopTimer(){
        timeline.stop();
    }

    public void resetTimer(){
        stopTimer();
        remainingSeconds = initialSeconds;
    }

    public int getSeconds(){
        return remainingSeconds;
    }

}
