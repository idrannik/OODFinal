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

public class AudioHandler {
    private MediaPlayer bgMusic = new MediaPlayer(null);        //These methods work just need to add sounds
    private AudioClip flipFx = new AudioClip(null);
    private AudioClip matchFx = new AudioClip(null);
    private AudioClip mismatchFx = new AudioClip(null);
    private AudioClip turnFx = new AudioClip(null);
    
    private Double musicVolume;
    private Double fxVolume;
    private boolean muted = false;

    public void playBgMusic(){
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
