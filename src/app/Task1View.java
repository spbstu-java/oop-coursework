package app;

import lab1.FlyStrategy;
import lab1.Hero;
import lab1.HorseRideStrategy;
import lab1.MoveStrategy;
import lab1.Point;
import lab1.WalkStrategy;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class Task1View implements Task {

    private final TextField nameField = new TextField("Иван");
    private final ComboBox<String> strategyBox = new ComboBox<>();
    private final TextField fromXField = new TextField("0");
    private final TextField fromYField = new TextField("0");
    private final TextField toXField = new TextField("10");
    private final TextField toYField = new TextField("10");

    public Task1View() {
        strategyBox.getItems().addAll("Пешком", "На лошади", "Полёт");
        strategyBox.getSelectionModel().selectFirst();
    }

    @Override
    public String getName() {
        return "Лабораторная 1 — стратегии перемещения";
    }

    @Override
    public Node createInputView() {
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);

        grid.add(new Label("Имя героя:"), 0, 0);
        grid.add(nameField, 1, 0, 3, 1);

        grid.add(new Label("Способ перемещения:"), 0, 1);
        grid.add(strategyBox, 1, 1, 3, 1);

        grid.add(new Label("Из X:"), 0, 2);
        grid.add(fromXField, 1, 2);

        grid.add(new Label("Y:"), 2, 2);
        grid.add(fromYField, 3, 2);

        grid.add(new Label("В X:"), 0, 3);
        grid.add(toXField, 1, 3);

        grid.add(new Label("Y:"), 2, 3);
        grid.add(toYField, 3, 3);

        VBox box = new VBox(8, new Label("Входные данные для перемещения героя"), grid);
        box.setPadding(new Insets(0));
        return box;
    }

    @Override
    public String execute() {
        try {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                return "Ошибка: имя героя не может быть пустым.";
            }

            MoveStrategy strategy = createStrategy(strategyBox.getValue());
            Point from = new Point(
                    parseDouble(fromXField, "X1"),
                    parseDouble(fromYField, "Y1")
            );
            Point to = new Point(
                    parseDouble(toXField, "X2"),
                    parseDouble(toYField, "Y2")
            );

            Hero hero = new Hero(name, strategy);

            return OutputCapture.capture(() -> hero.move(from, to));
        } catch (Exception e) {
            return "Ошибка: " + e.getMessage();
        }
    }

    private static MoveStrategy createStrategy(String name) {
        if ("На лошади".equals(name)) {
            return new HorseRideStrategy();
        }
        if ("Полёт".equals(name)) {
            return new FlyStrategy();
        }
        return new WalkStrategy();
    }

    private static double parseDouble(TextField field, String label) {
        try {
            return Double.parseDouble(field.getText().trim().replace(',', '.'));
        } catch (Exception e) {
            throw new IllegalArgumentException(label + " должно быть числом.");
        }
    }
}