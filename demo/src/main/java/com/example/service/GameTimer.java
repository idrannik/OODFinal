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
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.util.Duration;


public class GameTimer {
    private IntegerProperty  remainingSeconds;
    private int initialSeconds;
    private Timeline timeline;
    private Runnable onExpire;

    public GameTimer(int seconds){
        initialSeconds = seconds;
        remainingSeconds = new SimpleIntegerProperty(seconds);

        timeline = new Timeline(
            new KeyFrame(Duration.seconds(1), event -> {
                remainingSeconds.set(remainingSeconds.get() - 1);
                if (remainingSeconds.get() <= 0) {
                    stopTimer();
                
                    if (onExpire != null) {
                        onExpire.run();
                    }
                }  
            })
        );

        timeline.setCycleCount(Timeline.INDEFINITE);
    }


    public void startTimer(){
        if(remainingSeconds.get() > 0){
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
        remainingSeconds.set(initialSeconds);
    }

    public void addTime(int seconds){
        remainingSeconds.set(remainingSeconds.get() + seconds);
    }

    public void setOnExpire(Runnable onExpire) {
        this.onExpire = onExpire;
    }

    public int getSeconds(){
        return remainingSeconds.get();
    }

    public IntegerProperty secondsProperty(){
        return remainingSeconds;
    }



}
