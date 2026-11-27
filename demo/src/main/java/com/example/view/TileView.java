/**
* 
*
* 
* @Project CSCI 428
* @date 11/26/ 2026
*/

package com.example.view;

import com.example.model.GameObject;
import com.example.service.Animation;

import javafx.geometry.Insets;
import javafx.scene.Cursor;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class TileView extends StackPane {
    private final GameObject object;
    private final Rectangle card;
    private final ImageView imageView;
    
    
    public TileView(GameObject object){
        this.object = object;
        this.imageView = new ImageView(object.getImage());

        this.card = new Rectangle(100, 150, Color.LIGHTSTEELBLUE);

        this.setOnMouseClicked(event ->
            Animation.flipTile(this, imageView, !imageView.isVisible())     //move click handling to interfaceHandler eventually
        );

        imageView.setFitWidth(80);
        imageView.setFitHeight(80);
        imageView.setVisible(false);
        imageView.setPreserveRatio(true);

        card.setArcWidth(15);
        card.setArcHeight(15);

        this.setPadding(new Insets(10));
        this.setCursor(Cursor.HAND);

        this.getChildren().addAll(card, imageView);
    }


    public GameObject getGameObject(){
        return object;
    }

    public ImageView getImageView(){
        return imageView;
    }

    public Rectangle getCard(){
        return card;
    }
}
