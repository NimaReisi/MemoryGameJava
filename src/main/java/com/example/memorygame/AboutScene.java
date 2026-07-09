package com.example.memorygame;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.scene.control.Hyperlink;
import java.awt.Desktop;
import java.net.URI;

public class AboutScene {
    private final Stage stage;
    private final NavigationManager nav = NavigationManager.getInstance();

    public AboutScene(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        nav.navigateDirectly(createLayout());
    }

    public VBox createLayout() {
        VBox root = new VBox(12);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.getStyleClass().addAll("liquid-bg", "glass-panel");

        DropShadow textShadow = new DropShadow(5.0, 0, 3.0, Color.color(0, 0, 0, 0.6));

        Label title = new Label("ABOUT");
        title.setFont(Font.font("Tahoma", FontWeight.BOLD, 32));
        title.setTextFill(Color.WHITE);
        title.setEffect(textShadow);

        Button backButton = new Button("Back");
        backButton.setPrefWidth(120);
        backButton.getStyleClass().add("glass-button");

        Hyperlink github = new Hyperlink("GitHub");
        github.setOnAction(e -> openLink("https://github.com/NimaReisi"));

        Hyperlink instagram = new Hyperlink("Instagram");
        instagram.setOnAction(e -> openLink("https://instagram.com/nimareisi.ir"));

        backButton.setOnAction(e -> nav.navigateTo(backButton, s -> new MainMenu().createLayout()));

        VBox.setMargin(backButton, new Insets(20, 0, 0, 0));

        root.getChildren().addAll(
                title,
                createStyledLabel("Created by", 16, FontWeight.NORMAL, textShadow),
                createStyledLabel("Nima Reisi", 22, FontWeight.BOLD, textShadow),
                createStyledLabel("Memory Game", 18, FontWeight.NORMAL, textShadow),
                createStyledLabel("Version 1.0", 16, FontWeight.NORMAL, textShadow),
                createStyledLabel("Thank you for playing!", 16, FontWeight.NORMAL, textShadow),
                createStyledLink("GitHub", "https://github.com/NimaReisi", textShadow),
                createStyledLink("Instagram", "https://instagram.com/nimareisi.ir", textShadow),
                backButton
        );

        return root;
    }

    private Label createStyledLabel(String text, double size, FontWeight weight, DropShadow shadow) {
        Label label = new Label(text);
        label.setFont(Font.font("Tahoma", weight, size));
        label.setTextFill(Color.WHITE);
        label.setEffect(shadow);
        return label;
    }

    private void openLink(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Hyperlink createStyledLink(String text, String url, DropShadow shadow) {
        Hyperlink link = new Hyperlink(text);
        link.setFont(Font.font("Tahoma", FontWeight.BOLD, 18));
        link.setTextFill(Color.WHITE);
        link.setUnderline(false);
        link.setEffect(shadow);
        link.getStyleClass().add("glass-link");

        link.setOnAction(e -> openLink(url));

        return link;
    }
}
