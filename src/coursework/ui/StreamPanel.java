package coursework.ui;

import coursework.lab4.StreamTasks;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.GridLayout;
import java.awt.event.ItemEvent;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.OptionalDouble;
import java.util.regex.Pattern;

@SuppressWarnings("serial")
public final class StreamPanel extends JPanel {
    private static final Pattern NUMBER_SEPARATOR =
            Pattern.compile("[,;\\s]+", Pattern.UNICODE_CHARACTER_CLASS);

    public StreamPanel() {
        JTextArea input = Ui.area(true);
        JTextArea output = Ui.area(false);

        JComboBox<Operation> operations = new JComboBox<>(Operation.values());
        operations.setFont(Ui.FONT);
        JLabel label = Ui.heading("Метод", 14);
        label.setLabelFor(operations);

        Operation initial = Operation.AVERAGE;
        JLabel hint = Ui.hint(initial.hint);
        input.setText(initial.example);

        Map<Operation, String> drafts = new EnumMap<>(Operation.class);
        operations.addItemListener(event -> {
            Operation operation = (Operation) event.getItem();
            if (event.getStateChange() == ItemEvent.DESELECTED) {
                drafts.put(operation, input.getText());
            } else {
                input.setText(drafts.getOrDefault(operation, operation.example));
                input.setCaretPosition(0);
                hint.setText(operation.hint);
                output.setText("");
            }
        });

        JButton run = Ui.button("Выполнить");
        run.addActionListener(event -> {
            Operation operation = operations.getItemAt(operations.getSelectedIndex());
            try {
                Ui.showResult(output, execute(operation, input.getText()));
            } catch (NumberFormatException e) {
                Ui.showResult(output, "Введите целые числа в диапазоне от "
                        + Integer.MIN_VALUE + " до " + Integer.MAX_VALUE + ".");
            } catch (NoSuchElementException e) {
                Ui.showResult(output, e.getMessage());
            }
        });

        JPanel controls = Ui.stack(Ui.row(label, operations, run), hint);
        JPanel fields = new JPanel(new GridLayout(2, 1, 0, 12));
        fields.setOpaque(false);
        fields.add(Ui.field("Входные данные", input));
        fields.add(Ui.field("Результат", output));
        Ui.page(this, "Stream API", Ui.body(controls, fields));
    }

    private static String execute(Operation operation, String text) {
        return switch (operation) {
            case AVERAGE -> {
                OptionalDouble result = StreamTasks.average(numbers(text));
                yield result.isPresent() ? Double.toString(result.getAsDouble()) : "Список чисел пуст.";
            }
            case UPPERCASE -> StreamTasks.uppercaseWithPrefix(text.lines().toList()).toString();
            case UNIQUE_SQUARES -> StreamTasks.uniqueSquares(numbers(text)).toString();
            case LAST -> StreamTasks.lastElement(text.lines().toList());
            case SUM_EVEN -> {
                int[] values = numbers(text).stream().mapToInt(Integer::intValue).toArray();
                yield Long.toString(StreamTasks.sumOfEvenNumbers(values));
            }
            case SPLIT_BY_FIRST -> StreamTasks.splitByFirstCharacter(text.lines().toList()).toString();
        };
    }

    private static List<Integer> numbers(String text) {
        return Arrays.stream(NUMBER_SEPARATOR.split(text))
                .filter(token -> !token.isEmpty())
                .map(Integer::parseInt)
                .toList();
    }

    private enum Operation {
        AVERAGE("Среднее арифметическое", "2, 4, 6, 8"),
        UPPERCASE("Верхний регистр и префикс", "яблоко\nгруша\nслива", InputType.LINES),
        UNIQUE_SQUARES("Квадраты неповторяющихся чисел", "2, 3, 2, 4, 5, 5"),
        LAST("Последний элемент", "первый\nвторой\nтретий", InputType.LINES),
        SUM_EVEN("Сумма чётных чисел", "1, 2, 3, 4, 5, 6"),
        SPLIT_BY_FIRST("Словарь по первому символу", "яблоко\nгруша\nгранат\nслива", InputType.LINES);

        private final String title;
        private final String example;
        private final String hint;

        Operation(String title, String example) {
            this(title, example, InputType.NUMBERS);
        }

        Operation(String title, String example, InputType type) {
            this.title = title;
            this.example = example;
            hint = switch (type) {
                case NUMBERS -> "Разделяй целые числа пробелами, запятыми или точками с запятой.";
                case LINES -> "Вводи каждый элемент с новой строки.";
            };
        }

        @Override
        public String toString() {
            return title;
        }
    }

    private enum InputType {
        NUMBERS, LINES
    }
}
