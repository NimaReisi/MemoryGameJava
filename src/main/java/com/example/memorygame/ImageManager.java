package com.example.memorygame;

import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;

import java.util.Objects;

public class ImageManager {
    private static final ImageManager instance = new ImageManager();
    private Image spriteSheet;
    private Image[] sprites;

    private ImageManager() {
        loadSpriteSheet();
        sliceSprites();
    }

    public static Image getSprite(int index) {
        return instance.sprites[index];
    }

    private void loadSpriteSheet() {
        spriteSheet = new Image(
                Objects.requireNonNull(getClass().getResourceAsStream("/Sprites/Memory Game Sprite Sheet (Animals).png"))
        );
    }

    private void sliceSprites() {
        sprites = new Image[36];
        int index = 0;
        int cellWidth = (int) spriteSheet.getWidth() / 6;
        int cellHeight = (int) spriteSheet.getHeight() / 6;
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 6; col++) {
                sprites[index] = new WritableImage(
                        spriteSheet.getPixelReader(),
                        col * cellWidth,
                        row * cellHeight,
                        cellWidth,
                        cellHeight
                );
                index++;
            }
        }
    }
}
