/**
* Represents an individual grid tile, tracking its hidden object content, visual state (facedown, flipped, matched), 
* and click event handlers.
*
* 
* @Project CSCI 428
* @date 11/26/ 2026
*/

package com.example.model;
import	javafx.scene.image.Image;


public class GameObject<T> {
    private boolean faceup;
    private String type;
    private Image img;
    private String owner;
    private String matchState;

    public GameObject(boolean faceup, String type) {
        this.faceup = faceup;
        this.type = type;
    }
    public boolean isFaceup() {
        return faceup;
    }
    public void setFaceup(boolean faceup) {
        this.faceup = faceup;
    }
    public String getType() {
        return type;
    }
    public void setObject(String type) {
        this.type = type;
    }


}
