package com.example.memorygame;

import javafx.animation.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class AnimationManager {

    private static final SoundManager soundManager = new SoundManager();

    public void animateButton(Button button) {
        soundManager.playClickSound();

        FadeTransition ft = new FadeTransition(Duration.millis(120), button);
        ft.setFromValue(1.0);
        ft.setToValue(0.5);
        ft.setCycleCount(2);
        ft.setAutoReverse(true);

        ScaleTransition st = new ScaleTransition(Duration.millis(120), button);
        st.setFromX(1.0);
        st.setFromY(1.0);
        st.setToX(0.92);
        st.setToY(0.92);
        st.setCycleCount(2);
        st.setAutoReverse(true);

        ParallelTransition pt = new ParallelTransition(ft, st);
        pt.play();
    }

    public void flipAnimation(Button button, Runnable middleAction) {
        soundManager.playCardFlip();
        ScaleTransition close =  new ScaleTransition(Duration.millis(150), button);
        close.setFromX(1);
        close.setToX(0);
        close.setOnFinished(e -> {
            middleAction.run();
            ScaleTransition open = new ScaleTransition(Duration.millis(150), button);
            open.setFromX(0);
            open.setToX(1);
            open.play();
        });
        close.play();
    }

    public void victoryAnimation(Label title, Pane root) {
        soundManager.playVictorySound();
        ScaleTransition titleTransition = new ScaleTransition(Duration.millis(120), title);
        titleTransition.setFromX(1);
        titleTransition.setFromY(1);

        titleTransition.setToX(1.2);
        titleTransition.setToY(1.2);

        titleTransition.setCycleCount(4);
        titleTransition.setAutoReverse(true);
        titleTransition.play();

        for (int i = 0; i < 60; i++) {
            Rectangle confetti = new Rectangle(5,10);
            confetti.setFill(randomColor());
            root.getChildren().add(confetti);

            TranslateTransition fall = new TranslateTransition(Duration.seconds(2 + Math.random() * 2), confetti);
            RotateTransition rotate = new RotateTransition(Duration.seconds(3), confetti);
            ParallelTransition animation = new ParallelTransition(fall, rotate);

            rotate.setByAngle(360 + Math.random() * 1080);

            confetti.setLayoutX(Math.random() * 800);
            confetti.setLayoutY(-20);
            fall.setFromY(0);
            fall.setToY(700);

            animation.setDelay(Duration.millis(Math.random() * 1500));
            animation.play();
        }
    }

    private Color randomColor() {
        return Color.color(
                Math.random(),
                Math.random(),
                Math.random()
        );
    }
}

