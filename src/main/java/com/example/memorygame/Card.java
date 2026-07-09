package com.example.memorygame;

import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class Card {
    private final Button button;
    private final int spriteIndex;
    private boolean flipped;
    private boolean matched;
    private final AnimationManager animationManager;
    private final ImageView imageView;

    public Card(int spriteIndex) {
        this.spriteIndex = spriteIndex;
        imageView = new ImageView(ImageManager.getSprite(spriteIndex));
        imageView.setFitWidth(50);
        imageView.setFitHeight(50);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);
        button = createButton();
        flipped = false;
        matched = false;
        animationManager = new AnimationManager();
    }

    public Button getButton() { return button; }
    public int getSpriteIndex() { return spriteIndex; }
    public boolean isFlipped() { return flipped; }
    public boolean isMatched() { return matched; }

    public void setFlipped(boolean flipped) { this.flipped = flipped; }
    public void setMatched(boolean matched) { this.matched = matched; }

    public void flip() {
        if (matched)
            return;

        if (!flipped) {
            animationManager.flipAnimation(button, () -> {
                button.setText("");
                button.setGraphic(imageView);
            });
        } else {
            animationManager.flipAnimation(button, () -> {
                button.setGraphic(null);
                button.setText("?");
            });
        }
        flipped = !flipped;
    }

    public void hide() {
        button.setDisable(true);
        button.setVisible(false);
    }

    private Button createButton() {
        Button button = new Button("?");
        button.setMinSize(70, 70);
        button.setPrefSize(70, 70);
        button.setMaxSize(70, 70);
        button.setFont(
                Font.font("Tahoma", FontWeight.BOLD, 24)
        );
        button.getStyleClass().add("glass-button");
        return button;
    }
}
