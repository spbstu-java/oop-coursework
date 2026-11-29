package coursework;

import java.awt.CardLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import org.example.StreamTasks;

public final class Lab04Panel extends LabPanel {
    private static final String NUMBER_HINT = "Разделяйте целые числа пробелом, запятой или переносом строки.";
    private static final String TEXT_HINT = "Вводите по одному элементу на строку. Пустое поле задаёт пустой список.";

    private enum Operation {
        AVERAGE("Среднее значение", "1, 2, 3, 4, 5", NUMBER_HINT),
        PREFIX("Верхний регистр и префикс _new_", "hello\nworld\njava", TEXT_HINT),
        SQUARES("Квадраты неповторяющихся чисел", "1, 2, 2, 3, 4, 4, 5", NUMBER_HINT),
        LAST("Последний элемент", "Alex\nBob\nDan", TEXT_HINT),
        EVEN_SUM("Сумма чётных чисел", "1, 2, 3, 4, 5, 6", NUMBER_HINT),
        MAP("Преобразование строк в Map", "apple\nbanana\ngrape",
                "Вводите по одной непустой строке на элемент. Первые символы должны различаться.");

        private final String label;
        private final String example;
        private final String hint;

        Operation(String label, String example, String hint) {
            this.label = label;
            this.example = example;
            this.hint = hint;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private final JComboBox<Operation> operation = new JComboBox<>(Operation.values());
    private final List<JTextArea> inputs = new ArrayList<>();
    private final JLabel hint = new JLabel(NUMBER_HINT);

    public Lab04Panel() {
        super("Выполнить");
        operation.setName("streamMethod");
        CardLayout layout = new CardLayout();
        JPanel editors = new JPanel(layout);
        for (Operation item : Operation.values()) {
            JTextArea input = inputArea("stream" + item.name(), item.example, 5);
            input.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
            input.getAccessibleContext().setAccessibleName("Входные данные");
            inputs.add(input);
            editors.add(new JScrollPane(input), item.name());
        }
        operation.addActionListener(event -> {
            Operation item = selectedOperation();
            layout.show(editors, item.name());
            hint.setText(item.hint);
        });
        row("Метод", operation);
        row("Входные данные", editors);
        row("Формат ввода", hint);
    }

    private Operation selectedOperation() {
        return (Operation) operation.getSelectedItem();
    }

    @Override
    protected Job prepare() {
        Operation item = selectedOperation();
        String text = inputs.get(item.ordinal()).getText();
        return () -> switch (item) {
            case AVERAGE -> "Среднее: " + StreamTasks.average(numbers(text));
            case PREFIX -> "Строки: " + StreamTasks.addPrefix(lines(text));
            case SQUARES -> "Квадраты: " + StreamTasks.uniqueSquares(numbers(text));
            case LAST -> "Последний элемент: " + StreamTasks.getLastElement(lines(text));
            case EVEN_SUM -> "Сумма чётных: " + StreamTasks.sumEven(
                    numbers(text).stream().mapToInt(Integer::intValue).toArray());
            case MAP -> "Map: " + StreamTasks.stringsToMap(mapInput(text));
        };
    }

    private static List<Integer> numbers(String input) {
        if (input.isBlank()) {
            return List.of();
        }
        List<Integer> numbers = new ArrayList<>();
        for (String token : input.strip().split("\\s*,\\s*|\\s+", -1)) {
            try {
                numbers.add(Integer.valueOf(token));
            } catch (NumberFormatException exception) {
                String value = token.isEmpty() ? "пустой элемент" : "«" + token + "»";
                throw new IllegalArgumentException("Ожидалось целое число типа int, получено: " + value + ".");
            }
        }
        return numbers;
    }

    private static List<String> lines(String text) {
        return text.isEmpty() ? List.of() : List.of(text.split("\\R", -1));
    }

    private static List<String> mapInput(String text) {
        List<String> values = lines(text);
        Set<Character> keys = new HashSet<>();
        for (int index = 0; index < values.size(); index++) {
            String value = values.get(index);
            if (value.isEmpty()) {
                throw new IllegalArgumentException("Пустой элемент в строке " + (index + 1) + ".");
            }
            if (!keys.add(value.charAt(0))) {
                throw new IllegalArgumentException("Повторяется ключ «" + value.charAt(0)
                        + "» в строке " + (index + 1) + ".");
            }
        }
        return values;
    }
}
