/**
* Start menu shown before a game begins. Lays out the title and the mode
* buttons; what each button does is supplied from outside via the setOn... methods.
*
*
* @Project CSCI 428
* @date 12/04/2026
*/

package com.example.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class Menu extends VBox {
    private final Label title = new Label("Matching Game");
    private final Button soloButton = new Button("Solo");
    private final Button multiplayerButton = new Button("Two Players");
    private final Button quitButton = new Button("Quit");

    public Menu() {
        super(15);
        setAlignment(Pos.CENTER);
        setPadding(new Insets(20));

        title.setFont(Font.font(36));

        soloButton.setPrefWidth(200);
        multiplayerButton.setPrefWidth(200);
        quitButton.setPrefWidth(200);

        getChildren().addAll(title, soloButton, multiplayerButton, quitButton);
    }

    // TODO: call these from wherever the game is started (e.g. Main) to wire up each button

    public void setOnSolo(Runnable action) {
        soloButton.setOnAction(event -> action.run());
    }

    public void setOnMultiplayer(Runnable action) {
        multiplayerButton.setOnAction(event -> action.run());
    }

    public void setOnQuit(Runnable action) {
        quitButton.setOnAction(event -> action.run());
    }
}
