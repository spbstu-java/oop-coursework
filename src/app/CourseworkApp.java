package app;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

public class CourseworkApp {

    private final BorderPane root = new BorderPane();
    private final VBox workArea = new VBox(15);
    private final Map<Task, TextArea> resultsCache = new HashMap<>();
    private final ToggleGroup navGroup = new ToggleGroup();

    private int runCount = 1;

    public CourseworkApp() {
        // Создаем задания
        Task[] tasks = {
                new Task1View(),
                new Task2View(),
                new Task3View(),
                new Task4View()
        };

        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #eef2f5;"); // Светло-серый фон приложения

        root.setTop(createHeader());

        HBox navBar = new HBox(10);
        navBar.setPadding(new Insets(15, 0, 20, 0));

        for (Task task : tasks) {
            ToggleButton btn = new ToggleButton(task.getName());
            btn.setToggleGroup(navGroup);
            btn.setUserData(task);
            btn.setStyle(
                    "-fx-background-radius: 20; " +
                            "-fx-padding: 10 20; " +
                            "-fx-font-size: 14px; " +
                            "-fx-cursor: hand; " +
                            "-fx-background-color: white; " +
                            "-fx-text-fill: #333;"
            );

            btn.selectedProperty().addListener((obs, oldVal, newVal) -> {
                if (newVal) {
                    btn.setStyle(
                            "-fx-background-radius: 20; " +
                                    "-fx-padding: 10 20; " +
                                    "-fx-font-size: 14px; " +
                                    "-fx-cursor: hand; " +
                                    "-fx-background-color: #3498db; " +
                                    "-fx-text-fill: white; " +
                                    "-fx-font-weight: bold;"
                    );
                    showTask(task);
                } else {
                    btn.setStyle(
                            "-fx-background-radius: 20; " +
                                    "-fx-padding: 10 20; " +
                                    "-fx-font-size: 14px; " +
                                    "-fx-cursor: hand; " +
                                    "-fx-background-color: white; " +
                                    "-fx-text-fill: #333;"
                    );
                }
            });

            navBar.getChildren().add(btn);
        }

        VBox centerLayout = new VBox(10, navBar, workArea);
        VBox.setVgrow(workArea, Priority.ALWAYS);
        root.setCenter(centerLayout);

        ((ToggleButton) navBar.getChildren().get(0)).setSelected(true);
    }

    public BorderPane getView() {
        return root;
    }

    private Node createHeader() {
        Label title = new Label("Учебный комплекс: Лабораторные работы");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label subtitle = new Label("ООП: Изучение паттернов, аннотаций, структур данных и Stream API");
        subtitle.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");

        VBox header = new VBox(5, title, subtitle);
        header.setPadding(new Insets(0, 0, 10, 0));
        return header;
    }

    private void showTask(Task task) {
        workArea.getChildren().clear();

        VBox inputCard = new VBox(15);
        inputCard.setPadding(new Insets(20));
        inputCard.setStyle(
                "-fx-background-color: white; " +
                        "-fx-background-radius: 12; " +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.05), 10, 0, 0, 5);"
        );
        Label inputTitle = new Label("Параметры задания");
        inputTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #34495e;");

        ScrollPane inputScroll = new ScrollPane(task.createInputView());
        inputScroll.setFitToWidth(true);
        inputScroll.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");
        VBox.setVgrow(inputScroll, Priority.ALWAYS);

        inputCard.getChildren().addAll(inputTitle, inputScroll);

        VBox outputCard = new VBox(15);
        outputCard.setPadding(new Insets(20));
        outputCard.setStyle(
                "-fx-background-color: white; " +
                        "-fx-background-radius: 12; " +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.05), 10, 0, 0, 5);"
        );
        Label outputTitle = new Label("Результат выполнения");
        outputTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #34495e;");

        TextArea resultArea = resultsCache.computeIfAbsent(task, k -> {
            TextArea area = new TextArea();
            area.setEditable(false);
            area.setWrapText(true);
            area.setStyle("-fx-font-family: 'Consolas', monospace; -fx-font-size: 13px;");
            return area;
        });
        VBox.setVgrow(resultArea, Priority.ALWAYS);
        outputCard.getChildren().addAll(outputTitle, resultArea);

        Button runButton = new Button("Запустить код");
        runButton.setStyle(
                "-fx-background-color: #2ecc71; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 14px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-padding: 10 30; " +
                        "-fx-background-radius: 8; " +
                        "-fx-cursor: hand;"
        );

        Label statusLabel = new Label();
        statusLabel.setStyle("-fx-text-fill: #95a5a6; -fx-font-size: 12px;");

        runButton.setOnAction(e -> {
            String text;
            try {
                text = task.execute();
            } catch (Exception ex) {
                text = "Ошибка выполнения: " + ex.getMessage();
            }
            resultArea.appendText("\n--- Запуск #" + runCount + " [" + LocalTime.now().withNano(0) + "] ---\n" + text + "\n");
            runCount++;
            statusLabel.setText("Успешно выполнено");
        });

        HBox actionBox = new HBox(15, runButton, statusLabel);
        actionBox.setAlignment(Pos.CENTER_LEFT);
        actionBox.setPadding(new Insets(10, 0, 0, 0));

        HBox cardsLayout = new HBox(20, inputCard, outputCard);
        HBox.setHgrow(inputCard, Priority.ALWAYS);
        HBox.setHgrow(outputCard, Priority.ALWAYS);
        inputCard.setPrefWidth(400);
        outputCard.setPrefWidth(400);
        VBox.setVgrow(cardsLayout, Priority.ALWAYS);

        workArea.getChildren().addAll(cardsLayout, actionBox);
    }
}