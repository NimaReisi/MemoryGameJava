package com.example.memorygame;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class SoundManager {
    private MediaPlayer createPlayer(String path) {
        try {
            java.net.URL url = getClass().getClassLoader().getResource("Sounds/" + path);
            if (url == null) {
                url = getClass().getResource("/Sounds/" + path);
            }

            if (url == null) throw new Exception("فایل پیدا نشد!");

            return new MediaPlayer(new Media(url.toExternalForm()));
        } catch (Exception e) {
            System.err.println("Could not load sound: " + path);
            return null;
        }
    }

    private final MediaPlayer clickPlayer = createPlayer("Click.mp3");
    private final MediaPlayer flipPlayer = createPlayer("Flip.mp3");
    private final MediaPlayer victoryPlayer = createPlayer("victory.mp3");

    public void playClickSound() {
        if (clickPlayer != null) { clickPlayer.stop(); clickPlayer.play(); }
    }

    public void playCardFlip() {
        if (flipPlayer != null) { flipPlayer.stop(); flipPlayer.play(); }
    }

    public void playVictorySound() {
        if (victoryPlayer != null) { victoryPlayer.stop(); victoryPlayer.play(); }
    }
}