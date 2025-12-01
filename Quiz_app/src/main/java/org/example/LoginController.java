package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML private TextField nameField;
    @FXML private Button startButton;

    @FXML
    private void handleStartQuiz() throws Exception {
        String name = nameField.getText().trim();
        if(name.isEmpty()) return;

        // DB connection check
        DBConnection.getConnection();

        Main.loadQuizScene(name);
    }
}
