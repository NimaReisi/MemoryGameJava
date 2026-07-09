package com.example.memorygame;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image; // ایمپورت برای آیکون
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.InputStream; // اینم ایمپورت InputStream که شاکی نشی!

public class MainMenu {
    private final NavigationManager nav = NavigationManager.getInstance();
    private Stage stage;

    public void show(Stage stage) throws Exception {
        this.stage = stage;

        stage.setTitle("Memory Game");
        stage.setResizable(false);

        InputStream stream = getClass().getResourceAsStream("/Sprites/Icon.jpg");
        stage.getIcons().add(new Image(stream));

        nav.init(stage);
        nav.navigateDirectly(createLayout());
        stage.setOnCloseRequest(e -> {
            Platform.exit();
            System.exit(0);
        });
    }

    public VBox createLayout() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.getStyleClass().addAll("liquid-bg", "glass-panel");

        Label title = new Label("MEMORY GAME");
        title.setFont(Font.font("Tahoma", FontWeight.BOLD, 26));
        title.setTextFill(Color.WHITE);

        DropShadow titleShadow = new DropShadow(5.0, 0, 3.0, Color.color(0, 0, 0, 0.6));
        title.setEffect(titleShadow);

        Button playButton = createMenuButton("Play");
        Button aboutButton = createMenuButton("About");
        Button exitButton = createMenuButton("Exit");

        playButton.setOnAction(e -> nav.navigateTo(playButton, s -> new GameScene(s).createLayout()));
        aboutButton.setOnAction(e -> nav.navigateTo(aboutButton, s -> new AboutScene(s).createLayout()));
        exitButton.setOnAction(e -> {
            Platform.exit();
            System.exit(0);
        });

        root.getChildren().addAll(title, playButton, aboutButton, exitButton);
        return root;
    }

    private Button createMenuButton(String text) {
        Button btn = new Button(text);
        btn.getStyleClass().add("glass-button");
        btn.setPrefWidth(120);
        return btn;
    }
}