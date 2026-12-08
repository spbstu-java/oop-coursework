package coursework;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

final class StreamsPanel extends AssignmentPanel {
    private enum Operation {
        AVERAGE("Среднее значение", true),
        UPPERCASE("Верхний регистр с префиксом new", false),
        UNIQUE_SQUARES("Квадраты уникальных элементов", true),
        LAST("Последний элемент коллекции", false),
        EVEN_SUM("Сумма чётных чисел", true),
        TO_MAP("Строки в Map", false);

        private final String label;
        private final boolean numeric;

        Operation(String label, boolean numeric) {
            this.label = label;
            this.numeric = numeric;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private final JComboBox<Operation> operations = new JComboBox<>(Operation.values());
    private final JTextArea input = new JTextArea(5, 48);
    private final JLabel inputLabel = new JLabel();

    StreamsPanel(String title) {
        super(title);
        JPanel fields = new JPanel(new BorderLayout(8, 8));
        JPanel methodRow = new JPanel(new BorderLayout(8, 0));
        JLabel methodLabel = new JLabel("Метод");
        methodLabel.setLabelFor(operations);
        methodRow.add(methodLabel, BorderLayout.WEST);
        methodRow.add(operations, BorderLayout.CENTER);
        fields.add(methodRow, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new BorderLayout(0, 4));
        inputLabel.setLabelFor(input);
        inputPanel.add(inputLabel, BorderLayout.NORTH);
        inputPanel.add(new JScrollPane(input), BorderLayout.CENTER);
        fields.add(inputPanel, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.TRAILING, 8, 0));
        JButton run = new JButton("Выполнить метод");
        run.addActionListener(event -> execute());
        actions.add(run);
        fields.add(actions, BorderLayout.SOUTH);

        operations.addActionListener(event -> {
            updateInputLabel();
            showResult("");
        });
        updateInputLabel();
        setForm(fields);
    }

    private void updateInputLabel() {
        inputLabel.setText(selected().numeric
                ? "Целые числа через пробел, запятую или перенос строки"
                : "Один элемент на строку");
    }

    private void execute() {
        try {
            String text = input.getText();
            Object result = switch (selected()) {
                case AVERAGE -> StreamTasks.average(numbers(text));
                case UPPERCASE -> StreamTasks.uppercaseWithPrefix(text.lines().toList());
                case UNIQUE_SQUARES -> StreamTasks.squaresOfUnique(numbers(text));
                case LAST -> StreamTasks.lastElement(text.lines().toList());
                case EVEN_SUM -> StreamTasks.sumOfEven(numbers(text).stream()
                        .mapToInt(Integer::intValue).toArray());
                case TO_MAP -> StreamTasks.stringsToMap(text.lines().toList());
            };
            showResult(result.toString());
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            showResult("");
            showError(exception.getMessage());
        }
    }

    private Operation selected() {
        return (Operation) operations.getSelectedItem();
    }

    private static List<Integer> numbers(String text) {
        return Arrays.stream(text.split("(?U)[\\s,]+"))
                .filter(token -> !token.isEmpty())
                .map(StreamsPanel::parseNumber)
                .toList();
    }

    private static int parseNumber(String token) {
        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("«" + token + "» — ожидалось целое число в диапазоне int.",
                    exception);
        }
    }
}
