package com.example.memorygame;

import javafx.animation.PauseTransition;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Objects;

public class NavigationManager {
    private static NavigationManager instance;
    private Stage stage;
    private final AnimationManager animationManager = new AnimationManager();
    private static final String CSS_PATH = "/styles/style.css";

    private NavigationManager() {}

    public static NavigationManager getInstance() {
        if (instance == null) {
            instance = InstanceHolder.MANAGER;
        }
        return instance;
    }

    // کلاس داخلی برای Thread-Safe بودن سینگلتون (Lazy Initialization)
    private static class InstanceHolder {
        private static final NavigationManager MANAGER = new NavigationManager();
    }

    public void init(Stage stage) {
        this.stage = stage;
    }

    public void navigateTo(Button triggerButton, SceneTarget target) {
        if (triggerButton != null) {
            animationManager.animateButton(triggerButton);
        }

        PauseTransition pause = new PauseTransition(Duration.millis(120));
        pause.setOnFinished(event -> switchScene(target.createLayout(stage)));
        pause.play();
    }

    public void navigateDirectly(Pane root) {
        switchScene(root);
    }

    private void switchScene(Pane root) {
        Scene scene = stage.getScene();
        if (scene == null) {
            scene = new Scene(root, 1000, 700);
        } else {
            scene.setRoot(root);
        }

        if (!scene.getStylesheets().contains(Objects.requireNonNull(getClass().getResource(CSS_PATH)).toExternalForm())) {
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource(CSS_PATH)).toExternalForm());
        }

        stage.setScene(scene);
        stage.show();
    }

    @FunctionalInterface
    public interface SceneTarget {
        Pane createLayout(Stage stage);
    }
}
