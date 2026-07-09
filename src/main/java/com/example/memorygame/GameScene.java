package com.example.memorygame;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class GameScene {
    private final Stage stage;
    private final NavigationManager nav = NavigationManager.getInstance();
    private final GameManager gameManager;
    private int elapsedSeconds;
    private Timeline timer;

    public GameScene(Stage stage) {
        this.stage = stage;
        this.gameManager = new GameManager();
        this.elapsedSeconds = 0;
    }

    public VBox createLayout() {
        VBox root = new VBox(25);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.getStyleClass().addAll("liquid-bg", "glass-panel");

        DropShadow titleShadow = new DropShadow(5.0, 0, 3.0, Color.color(0, 0, 0, 0.6));

        Label title = new Label("MEMORY GAME");
        title.setFont(Font.font("Tahoma", FontWeight.BOLD, 26));
        title.setTextFill(Color.WHITE);
        title.setEffect(titleShadow);

        Label movesLabel = new Label("Moves : " + gameManager.getMoves());
        labelStyle(titleShadow, movesLabel);

        Label timerLabel = new Label("Time : 00:00");
        labelStyle(titleShadow, timerLabel);

        timer = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    elapsedSeconds++;
                    int minutes = elapsedSeconds / 60;
                    int seconds = elapsedSeconds % 60;
                    timerLabel.setText(String.format("Time : %02d:%02d", minutes, seconds));
                })
        );
        timer.setCycleCount(Animation.INDEFINITE);
        timer.play();

        Label pairLabel = new Label("Pair : " + gameManager.getMatches() + " / " + gameManager.getTotalPairs());
        labelStyle(titleShadow, pairLabel);

        HBox infoBar = new HBox(60);
        infoBar.setAlignment(Pos.CENTER);
        infoBar.getChildren().addAll(movesLabel, timerLabel, pairLabel);

        GridPane board = new GridPane();
        board.setAlignment(Pos.CENTER);
        board.setHgap(10);
        board.setVgap(10);

        Card[][] cards = gameManager.getCards();
        for (int row = 0; row < cards.length; row++) {
            for (int col = 0; col < cards[0].length; col++) {
                Card card = cards[row][col];
                board.add(card.getButton(), col, row);

                card.getButton().setOnAction(e -> {
                    gameManager.cardClicked(card);
                    movesLabel.setText("Moves : " + gameManager.getMoves());
                    pairLabel.setText("Pair : " + gameManager.getMatches() + " / " + gameManager.getTotalPairs());

                    if (gameManager.hasWon()) {
                        if (timer != null) timer.stop();
                        nav.navigateDirectly(new WinScene(stage, gameManager.getMoves(), timerLabel.getText()).createLayout());
                    }
                });
            }
        }

        Button backButton = createGameButton("Back");
        Button restartButton = createGameButton("Restart");

        backButton.setOnAction(e -> {
            if (timer != null) timer.stop();
            nav.navigateTo(backButton, s -> new MainMenu().createLayout());
        });

        restartButton.setOnAction(e -> {
            if (timer != null) timer.stop();
            nav.navigateTo(restartButton, s -> new GameScene(s).createLayout());
        });

        HBox downBar = new HBox(15);
        downBar.setAlignment(Pos.CENTER);
        downBar.getChildren().addAll(backButton, restartButton);

        root.getChildren().addAll(title, infoBar, board, downBar);
        return root;
    }

    private Button createGameButton(String text) {
        Button btn = new Button(text);
        btn.getStyleClass().add("glass-button");
        btn.setPrefWidth(120);
        return btn;
    }

    private void labelStyle(DropShadow shadow, Label label) {
        label.setFont(Font.font("Tahoma", FontWeight.BOLD, 18));
        label.setTextFill(Color.WHITE);
        label.setEffect(shadow);
    }
}
