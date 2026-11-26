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


public class GameObject {
    public enum State {
        HIDDEN, REVEALED, MATCHED
    }
    public enum ObjectType {
        STAR, CIRCLE, TRIANGLE, HEART, GEM, DIAMOND, CROSS, MOON, 
    }
    private ObjectType type;
    private Image img;
    private Player owner;
    private State state = State.HIDDEN;

    public GameObject(ObjectType type) {
        this.type = type;
    }
    public State getState() {
        return state;
    }
    public void setTileState(State state) {
        this.state = state;
    }
    public ObjectType getType() {
        return type;
    }
    public void setObject(ObjectType type) {
        this.type = type;
    }


}
