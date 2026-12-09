package coursework;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import lab4.InputLists;
import lab4.StreamTasks;

public class Lab4Panel extends JPanel {

    private enum Task {
        AVERAGE(
                "Среднее значение",
                "average",
                "Среднее значение списка целых чисел",
                "1, 2, 3, 4, 5"
        ),
        UPPER(
                "Регистр и префикс",
                "upperCaseWithPrefix",
                "Все строки переводятся в верхний регистр, к каждой добавляется префикс _new_",
                "life, cat, Сметана"
        ),
        SQUARES(
                "Квадраты уникальных",
                "squaresOfUnique",
                "Квадраты элементов, которые встречаются в списке один раз",
                "1, 2, 2, 3, 4, 1, 4, 5, 1"
        ),
        LAST(
                "Последний элемент",
                "last",
                "Последний элемент коллекции. Для пустой коллекции метод бросает исключение",
                "1, 2, 3, 4, 5"
        ),
        SUM(
                "Сумма чётных",
                "sumOfEven",
                "Сумма чётных чисел. Если чётных чисел нет, результат 0",
                "1, 2, 3, 4, 5, 6"
        ),
        MAP(
                "Строки в Map",
                "toMapByFirstChar",
                "Первый символ строки становится ключом, остальные символы значением",
                "life, cat, Сметана"
        );

        private final String title;
        private final String method;
        private final String hint;
        private final String sample;

        Task(String title, String method, String hint, String sample) {
            this.title = title;
            this.method = method;
            this.hint = hint;
            this.sample = sample;
        }
    }

    private final JTextField[] fields = new JTextField[Task.values().length];
    private final JCheckBox emptyCollection = new JCheckBox("Пустая коллекция");
    private final OutputArea output = new OutputArea();

    public Lab4Panel() {
        super(new BorderLayout(0, 8));
        setBorder(new EmptyBorder(12, 12, 12, 12));

        emptyCollection.addActionListener(event -> fields[Task.LAST.ordinal()].setEnabled(!emptyCollection.isSelected()));

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(3, 4, 3, 4);
        constraints.anchor = GridBagConstraints.WEST;
        constraints.fill = GridBagConstraints.HORIZONTAL;

        Task[] tasks = Task.values();
        for (int i = 0; i < tasks.length; i++) {
            Task task = tasks[i];
            JTextField field = new JTextField(task.sample, 24);
            field.setToolTipText("Значения через запятую");
            fields[i] = field;

            JLabel label = new JLabel(task.title);
            label.setToolTipText(task.hint);

            JButton run = new JButton("Выполнить");
            run.addActionListener(event -> run(task));

            JPanel fieldCell = new JPanel(new BorderLayout(8, 0));
            fieldCell.setOpaque(false);
            fieldCell.add(field, BorderLayout.CENTER);
            if (task == Task.LAST) {
                fieldCell.add(emptyCollection, BorderLayout.EAST);
            }

            constraints.gridy = i;
            constraints.gridx = 0;
            constraints.weightx = 0;
            form.add(label, constraints);
            constraints.gridx = 1;
            constraints.weightx = 1;
            form.add(fieldCell, constraints);
            constraints.gridx = 2;
            constraints.weightx = 0;
            form.add(run, constraints);
        }

        JButton runAll = new JButton("Выполнить все");
        runAll.addActionListener(event -> {
            for (Task task : Task.values()) {
                run(task);
            }
        });
        JButton examples = new JButton("Примеры");
        examples.addActionListener(event -> restoreExamples());
        JButton clear = new JButton("Очистить");
        clear.addActionListener(event -> output.setText(""));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttons.setOpaque(false);
        buttons.add(runAll);
        buttons.add(examples);
        buttons.add(clear);

        constraints.gridy = tasks.length;
        constraints.gridx = 0;
        constraints.gridwidth = 3;
        constraints.weightx = 1;
        form.add(buttons, constraints);

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(Ui.header(
                "Задание 4. Stream API",
                "С использованием только Stream API реализовать следующие методы:\n" +
                        "-\tметод, возвращающий среднее значение списка целых чисел;\n" +
                        "-\tметод, приводящий все строки в списке в верхний регистр и добавляющий к ним префикс «_new_»;\n" +
                        "-\tметод, возвращающий список квадратов всех встречающихся только один раз элементов списка;\n" +
                        "-\tметод, принимающий на вход коллекцию и возвращающий ее последний элемент или кидающий исключение, если коллекция пуста;\n" +
                        "-\tметод, принимающий на вход массив целых чисел, возвращающий сумму чётных чисел или 0, если чётных чисел нет;\n" +
                        "-\tметод, преобразовывающий все строки в списке в Map, где первый символ – ключ, оставшиеся – значение;"
        ), BorderLayout.NORTH);
        top.add(form, BorderLayout.CENTER);

        add(top, BorderLayout.NORTH);
        add(Ui.scroll(output, "Результат"), BorderLayout.CENTER);
    }

    private void restoreExamples() {
        for (Task task : Task.values()) {
            fields[task.ordinal()].setText(task.sample);
        }
        emptyCollection.setSelected(false);
        fields[Task.LAST.ordinal()].setEnabled(true);
    }

    private void run(Task task) {
        String raw = fields[task.ordinal()].getText();
        output.appendLine(task.title + " (" + task.method + ")");
        try {
            switch (task) {
                case AVERAGE:
                    List<Integer> numbers = InputLists.integers(raw);
                    output.appendLine("Вход: " + numbers);
                    output.appendLine("Результат: " + StreamTasks.average(numbers));
                    break;
                case UPPER:
                    List<String> words = InputLists.strings(raw);
                    output.appendLine("Вход: " + words);
                    output.appendLine("Результат: " + StreamTasks.upperCaseWithPrefix(words));
                    break;
                case SQUARES:
                    List<Integer> unique = InputLists.integers(raw);
                    output.appendLine("Вход: " + unique);
                    output.appendLine("Результат: " + StreamTasks.squaresOfUnique(unique));
                    break;
                case LAST:
                    if (emptyCollection.isSelected()) {
                        output.appendLine("Вход: []");
                        output.appendLine("Исключение: " + emptyLast());
                    } else {
                        List<String> items = InputLists.strings(raw);
                        output.appendLine("Вход: " + items);
                        output.appendLine("Результат: " + StreamTasks.last(items));
                    }
                    break;
                case SUM:
                    int[] values = InputLists.ints(raw);
                    output.appendLine("Вход: " + Arrays.toString(values));
                    output.appendLine("Результат: " + StreamTasks.sumOfEven(values));
                    break;
                case MAP:
                    List<String> lines = InputLists.strings(raw);
                    output.appendLine("Вход: " + lines);
                    output.appendLine("Результат: " + StreamTasks.toMapByFirstChar(lines));
                    break;
                default:
                    break;
            }
        } catch (RuntimeException exception) {
            output.appendLine("Исключение: " + message(exception));
        }
        output.appendLine("");
    }

    private static String emptyLast() {
        try {
            StreamTasks.last(Collections.emptyList());
        } catch (NoSuchElementException exception) {
            return exception.getMessage();
        }
        return "пустая коллекция вернула значение";
    }

    private static String message(Throwable exception) {
        String text = exception.getMessage();
        if (text == null || text.isEmpty()) {
            return exception.getClass().getSimpleName();
        }
        return text;
    }
}
