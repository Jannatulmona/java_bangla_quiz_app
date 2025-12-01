package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class QuizController {

    @FXML private Label questionLabel;
    @FXML private Button optionA, optionB, optionC, optionD;

    private String userName;
    private int current = 0;
    private int score = 0;

    private String[][] questions = {
            {"What is 2 + 2?", "3", "4", "5", "6", "B"},
            {"Capital of France?", "London", "Paris", "Berlin", "Rome", "B"},
            {"Java is a?", "OS", "Language", "Coffee", "IDE", "B"},
            {"Which planet is known as Red Planet?", "Earth", "Mars", "Jupiter", "Venus", "B"},
            {"What is 10 / 2?", "2", "5", "10", "20", "B"}
    };

    public void setUserName(String name) {
        this.userName = name;
        loadQuestion();
    }

    private void loadQuestion() {
        if(current < questions.length) {
            questionLabel.setText(questions[current][0]);
            optionA.setText(questions[current][1]);
            optionB.setText(questions[current][2]);
            optionC.setText(questions[current][3]);
            optionD.setText(questions[current][4]);
        } else {
            Main.showScoreScene(score, questions.length);
        }
    }

    @FXML
    private void handleOption(javafx.event.ActionEvent event) {
        Button btn = (Button) event.getSource();
        String selected = btn.getText();
        String correctOption = "";

        switch (questions[current][5]) {
            case "A": correctOption = questions[current][1]; break;
            case "B": correctOption = questions[current][2]; break;
            case "C": correctOption = questions[current][3]; break;
            case "D": correctOption = questions[current][4]; break;
        }

        if(selected.equals(correctOption)) score++;

        current++;
        loadQuestion();
    }
}
