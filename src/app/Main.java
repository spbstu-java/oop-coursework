package app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        CourseworkApp coursework = new CourseworkApp();
        stage.setTitle("Курсовая работа");
        stage.setScene(new Scene(coursework.getView(), 950, 620));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}