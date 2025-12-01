package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class WelcomeController {

    @FXML private Button startButton;

    @FXML
    private void handleStartQuiz() {
        try {
            Main.loadLoginScene();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
