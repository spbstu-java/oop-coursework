package app;

import lab4.StreamMethods;
import javax.swing.*;
import java.util.Arrays;
import java.util.List;

final class Lab4Panel extends TaskPanel {
    private static final String[] METHODS = {"1. Среднее значение", "2. Верхний регистр и префикс",
            "3. Квадраты неповторяющихся чисел", "4. Последний элемент", "5. Сумма чётных чисел", "6. Преобразование в Map"};
    private static final String[] EXAMPLES = {"2, 4, 6, 8, 10", "java, stream api, intellij", "2, 3, 2, 4, 5, 3, 6",
            "Анна, Иван, Олег", "1, 2, 3, 4, 5, 6, 7", "apple, ant, banana, berry, cat"};
    private final String[] values = EXAMPLES.clone();
    private final JComboBox<String> methods = new JComboBox<>(METHODS);
    private final JTextArea input = new JTextArea(EXAMPLES[0], 4, 40);
    private final JLabel hint = new JLabel("Целые числа через запятую или пробел.");
    private int current = 0;

    Lab4Panel() {
        super("Выберите один из шести методов Stream API и введите данные.");
        methods.setName("methods");
        input.setName("streamInput");
        input.setLineWrap(true);
        row("Метод:", methods);
        row("Формат ввода:", hint);
        row("Данные:", new JScrollPane(input));
        row("", button("Выполнить метод", "run", () -> execute(this::runMethod)));
        methods.addActionListener(e -> {
            values[current] = input.getText();
            current = methods.getSelectedIndex();
            input.setText(values[current]);
            hint.setText(current == 0 || current == 2 || current == 4
                    ? "Целые числа через запятую или пробел." : "Строки через запятую или с новой строки.");
        });
    }

    static List<Integer> numbers(String s) {
        if (s.isBlank()) return List.of();
        return Arrays.stream(s.trim().split("[\\s,]+"))
                .map(Integer::parseInt).toList();
    }
    static List<String> strings(String s) {
        if (s.isBlank()) return List.of();
        return Arrays.stream(s.split("[,\\r\\n]+"))
                .map(String::strip).filter(v -> !v.isEmpty()).toList();
    }

    private void runMethod() {
        String s = input.getText();
        Object result = switch (methods.getSelectedIndex()) {
            case 0 -> StreamMethods.getAverage(numbers(s));
            case 1 -> StreamMethods.addPrefixAndUppercase(strings(s));
            case 2 -> StreamMethods.getSquaresOfUniqueNumbers(numbers(s));
            case 3 -> StreamMethods.getLastElement(strings(s));
            case 4 -> StreamMethods.getSumOfEvenNumbers(numbers(s).stream().mapToInt(Integer::intValue).toArray());
            case 5 -> StreamMethods.convertToMap(strings(s));
            default -> throw new IllegalStateException("Неизвестный метод");
        };
        System.out.println(methods.getSelectedItem());
        System.out.println("Результат: " + result);
    }
}
