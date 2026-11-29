package coursework.ui;

import coursework.output.Output;
import coursework.task4.StreamTasks;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.TreeMap;

/** Задание 4: методы Stream API с вводом исходных данных. */
public final class Task4Panel implements TaskPanel {

    private static final String TITLE = "4. Методы Stream API";

    private final Output output;
    private final JPanel view = new JPanel(new GridBagLayout());

    private final JTextField averageField = new JTextField("1, 2, 3, 4, 5", 40);
    private final JTextField prefixField = new JTextField("hello, stream, api", 40);
    private final JTextField squaresField = new JTextField("1, 2, 2, 3, 4, 4, 5", 40);
    private final JTextField lastField = new JTextField("1, 2, 3", 40);
    private final JTextField evenField = new JTextField("1, 2, 3, 4, 5, 6", 40);
    private final JTextField mapField = new JTextField("apple, banana, avocado, berry", 40);

    public Task4Panel(Output output) {
        this.output = output;
        buildView();
    }

    @Override
    public String getTitle() {
        return TITLE;
    }

    @Override
    public JComponent getView() {
        return view;
    }

    private void buildView() {
        GridBagConstraints c = grid(0, 0);
        c.gridwidth = 3;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        view.add(new JLabel("<html><body style=\"width: 780px\">Введите данные в нужной строке и нажмите "
                + "«Выполнить» — результат появится в области вывода. Пустое поле в строке "
                + "«Последний элемент» показывает исключение для пустой коллекции.</body></html>"), c);

        addRow(1, "Среднее значение списка целых чисел:", averageField, this::runAverage);
        addRow(2, "Верхний регистр с префиксом _new_:", prefixField, this::runPrefix);
        addRow(3, "Квадраты уникальных элементов:", squaresField, this::runSquares);
        addRow(4, "Последний элемент коллекции:", lastField, this::runLast);
        addRow(5, "Сумма чётных чисел массива:", evenField, this::runEven);
        addRow(6, "Map: первый символ → остаток строки:", mapField, this::runMap);

        c = grid(0, 7);
        c.gridwidth = 3;
        c.weighty = 1;
        c.fill = GridBagConstraints.BOTH;
        view.add(new JPanel(), c);
    }

    private void addRow(int row, String label, JTextField field, Runnable action) {
        view.add(new JLabel(label), grid(0, row));
        GridBagConstraints c = grid(1, row);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        view.add(field, c);

        JButton button = new JButton("Выполнить");
        button.addActionListener(e -> action.run());
        view.add(button, grid(2, row));
    }

    private void runAverage() {
        try {
            List<Integer> numbers = parseInts(averageField.getText());
            output.println("Среднее значение " + numbers + " = " + StreamTasks.average(numbers));
        } catch (IllegalArgumentException e) {
            output.println("Ошибка: " + e.getMessage());
        }
    }

    private void runPrefix() {
        try {
            List<String> strings = parseStrings(prefixField.getText());
            output.println("Строки с префиксом: " + StreamTasks.toUpperCaseWithPrefix(strings));
        } catch (IllegalArgumentException e) {
            output.println("Ошибка: " + e.getMessage());
        }
    }

    private void runSquares() {
        try {
            List<Integer> numbers = parseInts(squaresField.getText());
            output.println("Квадраты уникальных " + numbers + " = " + StreamTasks.squaresOfUnique(numbers));
        } catch (IllegalArgumentException e) {
            output.println("Ошибка: " + e.getMessage());
        }
    }

    private void runLast() {
        try {
            String raw = lastField.getText().trim();
            List<Integer> items = raw.isEmpty() ? List.of() : parseInts(raw);
            output.println("Последний элемент " + items + " = " + StreamTasks.last(items));
        } catch (NoSuchElementException e) {
            output.println("Ошибка: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            output.println("Ошибка: " + e.getMessage());
        }
    }

    private void runEven() {
        try {
            int[] values = parseInts(evenField.getText()).stream()
                    .mapToInt(Integer::intValue)
                    .toArray();
            output.println("Сумма чётных " + java.util.Arrays.toString(values) + " = "
                    + StreamTasks.sumOfEven(values));
        } catch (IllegalArgumentException e) {
            output.println("Ошибка: " + e.getMessage());
        }
    }

    private void runMap() {
        try {
            List<String> strings = parseStrings(mapField.getText());
            output.println("Map строк " + strings + " = "
                    + new TreeMap<>(StreamTasks.toCharMap(strings)));
        } catch (IllegalArgumentException e) {
            output.println("Ошибка: " + e.getMessage());
        }
    }

    private static List<Integer> parseInts(String raw) {
        String text = raw.trim();
        if (text.isEmpty()) {
            throw new IllegalArgumentException("введите числа через запятую.");
        }
        List<Integer> numbers = new ArrayList<>();
        for (String token : text.split("[,;\\s]+")) {
            try {
                numbers.add(Integer.parseInt(token));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("«" + token + "» не является целым числом.");
            }
        }
        return numbers;
    }

    private static List<String> parseStrings(String raw) {
        String text = raw.trim();
        if (text.isEmpty()) {
            throw new IllegalArgumentException("введите строки через запятую.");
        }
        List<String> strings = new ArrayList<>();
        for (String token : text.split(",", -1)) {
            String value = token.trim();
            if (value.isEmpty()) {
                throw new IllegalArgumentException("пустая строка недопустима.");
            }
            strings.add(value);
        }
        return strings;
    }

    private static GridBagConstraints grid(int x, int y) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = x;
        c.gridy = y;
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;
        return c;
    }
}