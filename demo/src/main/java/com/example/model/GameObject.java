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
        STAR("/imgs/star.png"), 
        CIRCLE("/imgs/circle.png"),
        TRIANGLE("/imgs/triangle.png"),
        HEART("/imgs/heart.png"),
        GEM("/imgs/gem.png"),
        DIAMOND("/imgs/diamond.png"),
        CROSS("/imgs/cross.png"),
        MOON("/imgs/moon.png"),
        SUN("/imgs/sun.png"),
        PUZZLE("/imgs/puzzle.png"),
        FLOWER("/imgs/flower.png"),
        PIZZA("/imgs/pizza.png");

        private final String imagePath;

        ObjectType(String imagePath) {
            this.imagePath = imagePath;
        }

        public String getImagePath() {
            return imagePath;
        }

    }
    private final ObjectType type;
    private final Image img;
    private Player owner;
    private State state = State.HIDDEN;

    public GameObject(ObjectType type) {
        this.type = type;
        this.img = new Image (getClass().getResourceAsStream(type.getImagePath()));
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

    public Image getImage() {
        return img;
    }

    public boolean matches(GameObject object){
        return object != null && object.getType() == this.type;
    }

}
