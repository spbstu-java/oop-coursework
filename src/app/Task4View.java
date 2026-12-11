package app;

import lab4.StreamMethods;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task4View implements Task {

    private final ComboBox<String> methodBox = new ComboBox<>();
    private final TextArea inputArea = new TextArea();
    private final Label hint = new Label();

    public Task4View() {
        methodBox.getItems().addAll(
                "avg — среднее списка целых",
                "decorateWithPrefix — добавить new + upper",
                "uniqueSquares — квадраты уникальных чисел",
                "tail — последний элемент",
                "sumOfEven — сумма чётных массива",
                "splitByFirstChar — разбить по первому символу"
        );
        methodBox.getSelectionModel().selectFirst();

        inputArea.setPrefRowCount(5);
        inputArea.setWrapText(true);

        methodBox.valueProperty().addListener((obs, oldValue, newValue) -> updateHint());
        updateHint();
    }

    @Override
    public String getName() {
        return "Лабораторная 4 — Stream API";
    }

    @Override
    public Node createInputView() {
        VBox box = new VBox(8,
                new Label("Метод:"),
                methodBox,
                hint,
                inputArea
        );
        box.setPadding(new Insets(0));
        return box;
    }

    @Override
    public String execute() {
        int methodIndex = methodBox.getSelectionModel().getSelectedIndex();

        try {
            return switch (methodIndex) {
                case 0 -> {
                    List<Integer> values = parseInts(inputArea.getText());
                    yield "Среднее значение: " + StreamMethods.avg(values);
                }
                case 1 -> {
                    List<String> values = parseStrings(inputArea.getText());
                    yield "Результат: " + StreamMethods.decorateWithPrefix(values);
                }
                case 2 -> {
                    List<Integer> values = parseInts(inputArea.getText());
                    yield "Результат: " + StreamMethods.uniqueSquares(values);
                }
                case 3 -> {
                    List<String> values = parseStrings(inputArea.getText());
                    yield "Последний элемент: " + StreamMethods.tail(values);
                }
                case 4 -> {
                    int[] array = parseInts(inputArea.getText())
                            .stream()
                            .mapToInt(Integer::intValue)
                            .toArray();
                    yield "Сумма чётных элементов: " + StreamMethods.sumOfEven(array);
                }
                case 5 -> {
                    List<String> values = parseStrings(inputArea.getText());
                    yield "Результат: " + StreamMethods.splitByFirstChar(values);
                }
                default -> "Метод не выбран.";
            };
        } catch (NoSuchElementException e) {
            return "Ошибка: коллекция пуста.";
        } catch (Exception e) {
            return "Ошибка: " + e.getMessage();
        }
    }

    private void updateHint() {
        int index = methodBox.getSelectionModel().getSelectedIndex();

        String text = switch (index) {
            case 0 -> "Введите целые числа через пробел или запятую: 1, 2, 3, 4";
            case 1 -> "Введите строки через запятую или с новой строки: apple, box";
            case 2 -> "Введите целые числа: 1, 2, 2, 3, 4";
            case 3 -> "Введите строки, последняя будет результатом: one, two, three";
            case 4 -> "Введите целые числа: 1, 2, 3, 4, 5";
            case 5 -> "Введите строки: apple, apricot, box";
            default -> "";
        };

        hint.setText(text);
        inputArea.setPromptText(text);
    }

    private static List<Integer> parseInts(String text) {
        Matcher matcher = Pattern.compile("-?\\d+").matcher(text);
        List<Integer> result = new ArrayList<>();

        while (matcher.find()) {
            result.add(Integer.parseInt(matcher.group()));
        }

        return result;
    }

    private static List<String> parseStrings(String text) {
        return Arrays.stream(text.split("[,;\\n\\r]+"))
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .toList();
    }
}