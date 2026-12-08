/**
* Coordinates audio playback, controlling background music, flip sound effects, match
* alerts, and global mute settings.
*
* 
* @Project CSCI 428
* @date 11/26/ 2026
*/


package com.example.service;
import javafx.scene.media.AudioClip;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.Media;

public class AudioHandler {
    private MediaPlayer bgMusic = new MediaPlayer(new Media(getClass().getResource("/audio/Soundtrack.mp3").toExternalForm()));        //These methods work just need to add sounds
    private AudioClip flipFx = new AudioClip(getClass().getResource("/audio/flip.mp3").toExternalForm());
    private AudioClip matchFx = new AudioClip(getClass().getResource("/audio/match.mp3").toExternalForm());
    private AudioClip mismatchFx = new AudioClip(getClass().getResource("/audio/shake.mp3").toExternalForm());
    private AudioClip turnFx = new AudioClip(getClass().getResource("/audio/turn.mp3").toExternalForm());
    
    private Double musicVolume = 0.1;;
    private Double fxVolume = 0.4;
    private boolean muted = false;

    public void playBgMusic(){
        bgMusic.setCycleCount(MediaPlayer.INDEFINITE);
        bgMusic.play();
    }

    public void stopBgMusic(){
        bgMusic.stop();
    }    

    public void playFlipFx(){
        if(!muted) {                // audio clip does not have an isMute method
            flipFx.play();
        }
    }

    public void playMatchFx(){
        if(!muted){
            matchFx.play();
        }
    }

    public void playMismatchFx(){
        if (!muted){
            mismatchFx.play();
        }
    }

    public void playTurnFx(){
        if(!muted){
            turnFx.play();
        }
    }

    public void toggleMute(){
        muted = !muted;
        bgMusic.setMute(!bgMusic.isMute());
    }

    public void setMusicVolume(Double volume){
       bgMusic.setVolume(volume);
       musicVolume = volume;
    }

    public void setFxVolume(Double volume){
        flipFx.setVolume(volume);
        matchFx.setVolume(volume);
        mismatchFx.setVolume(volume);
        fxVolume = volume;
    }

}
