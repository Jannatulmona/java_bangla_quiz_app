package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        loadWelcomeScene();
    }

    public static void loadWelcomeScene() throws Exception {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("/welcome-view.fxml"));
        Scene scene = new Scene(loader.load());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Welcome");
        primaryStage.show();
    }

    public static void loadLoginScene() throws Exception {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("/login-view.fxml"));
        Scene scene = new Scene(loader.load());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Login");
    }

    public static void loadQuizScene(String userName) throws Exception {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("/quiz-view.fxml"));
        Scene scene = new Scene(loader.load());
        QuizController controller = loader.getController();
        controller.setUserName(userName);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Quiz");
    }

    public static void showScoreScene(int score, int total) {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("/score-view.fxml"));
            Scene scene = new Scene(loader.load());
            ScoreController controller = loader.getController();
            controller.setScore(score, total);
            primaryStage.setScene(scene);
            primaryStage.setTitle("Score");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
