package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ScoreController {

    @FXML private Label scoreLabel;

    public void setScore(int score, int total) {
        scoreLabel.setText("Your Score: " + score + "/" + total);
    }

    @FXML
    private void backToWelcome() {
        try {
            Main.loadWelcomeScene();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
