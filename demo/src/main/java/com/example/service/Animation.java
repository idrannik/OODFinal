/**
* Provides reusable visual transition routines for tile-flip rotations, highlight pulses, and
* match fade-out animations.
*
* 
* @Project CSCI 428
* @date 11/26/ 2026
*/

package com.example.service;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.Node;
import javafx.util.Duration;
import	javafx.scene.image.ImageView;

public class Animation {
    private static final int duration = 300;

    public static void flipTile(Node node, ImageView image, Boolean reveal){        
        ScaleTransition flip1 = new ScaleTransition(Duration.millis(150), node);
        ScaleTransition flip2 = new ScaleTransition(Duration.millis(150), node);
        flip1.setFromX(1.0);
        flip1.setToX(0.0);
        flip2.setFromX(0.0);
        flip2.setToX(1.0);
        flip1.setOnFinished(event -> {
            image.setVisible(reveal);
            flip2.play();
        });
        flip1.play();

    }

    public static void shakeTile(Node node){    // incorrect guess
        TranslateTransition shake = new TranslateTransition(Duration.millis(50), node);
        shake.setFromX(3);
        shake.setToX(-3);
        shake.setAutoReverse(true);
        shake.setCycleCount(5);
        shake.setOnFinished(event -> node.setTranslateX(0));
        shake.play();

        
    }

    public static void pulseTile(Node node){    // correct guess
        ScaleTransition pulse = new ScaleTransition(Duration.millis(150), node);
        pulse.setFromX(1.0);
        pulse.setFromY(1.0);
        pulse.setToX(1.2);
        pulse.setToY(1.2);
        pulse.setAutoReverse(true);
        pulse.setCycleCount(2);
        pulse.play();

    }

    public static void fadeIn(Node node){
        FadeTransition in = new FadeTransition(Duration.millis(duration), node);
        in.setFromValue(0.0);
        in.setToValue(1.0);
        in.play();
    }

    public static void fadeOut(Node node){
        FadeTransition out = new FadeTransition(Duration.millis(duration), node);
        out.setFromValue(1.0);
        out.setToValue(0.1);
        out.play();
    }

}
