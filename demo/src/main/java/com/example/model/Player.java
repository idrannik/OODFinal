/**
* Tracks individual player data, including name or ID, current score, matched pair count,
* and active turn status.
*
* 
* @Project CSCI 428
* @date 11/26/ 2026
*/

package com.example.model;
import	javafx.scene.image.Image;

public class Player {
    private String id;
    private String username;
    private int score;
    private int matches;
    private Image avatar;

    public Player(String username) {
        this.username = username;
        this.score = 0;
        this.matches = 0;
    }

    public Player(int score, int matches) {
        this.score = score;
        this.matches = matches;
    }

    public void addScore(int points){
        this.score += points;
    }

    public void subScore(int points){
        this.score = Math.max(0, score - points);
    }

    public int getScore() {
        return score;
    }
    public void setScore(int score) {
        this.score = score;
    }

    public int getMatches() {
        return matches;
    }
    public void setMatches(int matches) {
        this.matches = matches;
    }

    public void addMatch(){
        this.matches++;
    }

    public void resetScore() {
        this.score = 0;
        this.matches = 0;
    }

    public String getUsername() {
        return username;
    }
    
}
