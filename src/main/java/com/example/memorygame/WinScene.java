package com.example.memorygame;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class WinScene {
    private final Stage stage;
    private final int moves;
    private final String time;
    private final NavigationManager nav = NavigationManager.getInstance();
    private static final AnimationManager animationManager = new AnimationManager();

    public WinScene(Stage stage, int moves, String time) {
        this.stage = stage;
        this.moves = moves;
        this.time = time;
    }

    public StackPane createLayout() {
        StackPane root = new StackPane();
        Pane effectLayer = new Pane();
        effectLayer.setMouseTransparent(true);

        VBox content = new VBox(25);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));
        content.getStyleClass().addAll("liquid-bg", "glass-panel");

        DropShadow titleShadow = new DropShadow(6.0, 0, 3.0, Color.color(0, 0, 0, 0.7));

        Label title = new Label("CONGRATULATIONS!");
        title.setFont(Font.font("Tahoma", FontWeight.BOLD, 32));
        title.setTextFill(Color.WHITE);
        title.setEffect(titleShadow);

        Label movesLabel = new Label("Moves : " + moves);
        labelStyle(titleShadow, movesLabel);

        Label timeLabel = new Label(time);
        labelStyle(titleShadow, timeLabel);

        Button restartButton = createWinButton("Restart");
        Button menuButton = createWinButton("Main Menu");

        restartButton.setOnAction(e -> nav.navigateTo(restartButton, s -> new GameScene(s).createLayout()));
        menuButton.setOnAction(e -> nav.navigateTo(menuButton, s -> new MainMenu().createLayout()));

        HBox buttons = new HBox(15);
        buttons.setAlignment(Pos.CENTER);
        buttons.getChildren().addAll(restartButton, menuButton);

        content.getChildren().addAll(title, movesLabel, timeLabel, buttons);
        root.getChildren().addAll(content, effectLayer);

        animationManager.victoryAnimation(title, effectLayer);

        return root;
    }

    private Button createWinButton(String text) {
        Button btn = new Button(text);
        btn.getStyleClass().add("glass-button");
        btn.setPrefWidth(120);
        return btn;
    }

    private void labelStyle(DropShadow shadow, Label label) {
        label.setFont(Font.font("Tahoma", FontWeight.BOLD, 20));
        label.setTextFill(Color.WHITE);
        label.setEffect(shadow);
    }
}
