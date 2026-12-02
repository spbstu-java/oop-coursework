import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class CourseworkApp extends JFrame {
    private final JTextArea output = new JTextArea(12, 55);
    private final CardLayout cards = new CardLayout();
    private final JPanel tasks = new JPanel(cards);

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CourseworkApp().setVisible(true));
    }

    private CourseworkApp() {
        super("Курсовая работа — лабораторные 1–4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        String[] names = {"Перемещение героя", "Аннотации", "Переводчик", "Stream API"};
        JComboBox<String> selector = new JComboBox<>(names);
        selector.addActionListener(e -> cards.show(tasks, Objects.requireNonNull(selector.getSelectedItem()).toString()));
        JPanel top = new JPanel(new BorderLayout(8, 0));
        top.add(new JLabel("Задание:"), BorderLayout.WEST);
        top.add(selector, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        tasks.add(movementPanel(), names[0]);
        tasks.add(annotationPanel(), names[1]);
        tasks.add(translationPanel(), names[2]);
        tasks.add(streamPanel(), names[3]);
        add(tasks, BorderLayout.CENTER);

        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        JPanel bottom = new JPanel(new BorderLayout(5, 5));
        bottom.add(new JLabel("Результат:"), BorderLayout.NORTH);
        bottom.add(new JScrollPane(output), BorderLayout.CENTER);
        JButton clear = new JButton("Очистить результат");
        clear.addActionListener(e -> output.setText(""));
        bottom.add(clear, BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);

        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        pack();
        setMinimumSize(new Dimension(690, 540));
        setLocationRelativeTo(null);
    }

    private JPanel movementPanel() {
        JPanel panel = form();
        JTextField name = new JTextField("Иван", 18);
        JTextField x = new JTextField("0", 8);
        JTextField y = new JTextField("0", 8);
        JComboBox<String> strategy = new JComboBox<>(new String[]{"Пешком", "На машине", "На самолёте"});
        Hero[] hero = new Hero[1];
        addRow(panel, "Имя героя:", name);
        addRow(panel, "Целевой X:", x);
        addRow(panel, "Целевой Y:", y);
        addRow(panel, "Способ перемещения:", strategy);
        JButton move = new JButton("Переместить");
        move.addActionListener(e -> run(() -> {
            int targetX = Integer.parseInt(x.getText().trim());
            int targetY = Integer.parseInt(y.getText().trim());
            if (hero[0] == null) {
                if (name.getText().isBlank()) throw new IllegalArgumentException("Введите имя героя.");
                hero[0] = new Hero(name.getText().trim(), new Point(0, 0), new WalkStrategy());
            }
            MoveStrategy selected = switch (strategy.getSelectedIndex()) {
                case 1 -> new CarStrategy();
                case 2 -> new PlaneStrategy();
                default -> new WalkStrategy();
            };
            hero[0].setMoveStrategy(selected);
            append(hero[0].move(new Point(targetX, targetY)) + "\n");
        }));
        JButton reset = new JButton("Начать с точки (0, 0)");
        reset.addActionListener(e -> {
            hero[0] = null;
            append("Положение героя сброшено.\n");
        });
        addButtons(panel, move, reset);
        return panel;
    }

    private JPanel annotationPanel() {
        JPanel panel = form();
        panel.add(new JLabel("Вызов аннотированных protected и private методов класса Zebra."));
        JTextField textArgument = new JTextField("водопой", 18);
        JTextField numberArgument = new JTextField("6", 8);
        addRow(panel, "Строковый аргумент:", textArgument);
        addRow(panel, "Целочисленный аргумент:", numberArgument);
        JButton invoke = new JButton("Выполнить");
        invoke.addActionListener(e -> run(() -> {
            java.util.function.Consumer<String> show = message -> append(message + "\n");
            AnnotationMethodInvoker.invokeAnnotatedMethods(new Zebra(show), show,
                    textArgument.getText(), Integer.parseInt(numberArgument.getText().trim()));
        }));
        addButtons(panel, invoke);
        return panel;
    }

    private JPanel translationPanel() {
        JPanel panel = form();
        JTextField dictionaryPath = new JTextField("oop-lab-03/dictionary.txt", 32);
        JTextField textPath = new JTextField(32);
        JTextArea text = new JTextArea(6, 40);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        JButton chooseDictionary = new JButton("Выбрать словарь");
        chooseDictionary.addActionListener(e -> chooseFile(dictionaryPath));
        JButton chooseText = new JButton("Выбрать текст");
        chooseText.addActionListener(e -> chooseFile(textPath));
        addRow(panel, "Файл словаря:", dictionaryPath, chooseDictionary);
        addRow(panel, "Файл текста:", textPath, chooseText);
        panel.add(new JLabel("Текст для перевода (можно ввести вручную):"));
        panel.add(new JScrollPane(text));
        JButton load = new JButton("Загрузить текст из файла");
        load.addActionListener(e -> run(() -> {
            if (textPath.getText().isBlank()) throw new IllegalArgumentException("Выберите файл текста.");
            text.setText(Files.readString(Path.of(textPath.getText().trim()), StandardCharsets.UTF_8));
            append("Текст загружен из файла.\n");
        }));
        JButton translate = new JButton("Перевести");
        translate.addActionListener(e -> run(() -> {
            if (dictionaryPath.getText().isBlank()) throw new IllegalArgumentException("Выберите файл словаря.");
            Dictionary dictionary = new Dictionary(Path.of(dictionaryPath.getText().trim()));
            append(dictionary.translate(text.getText()) + "\n");
        }));
        addButtons(panel, load, translate);
        return panel;
    }

    private JPanel streamPanel() {
        JPanel panel = form();
        String[] operations = {
                "Среднее значение чисел", "Строки в верхнем регистре с _new_",
                "Квадраты уникальных чисел", "Последний элемент коллекции",
                "Сумма чётных чисел", "Строки в Map"
        };
        JComboBox<String> method = new JComboBox<>(operations);
        JTextField input = new JTextField(38);
        JLabel hint = new JLabel("Числа через запятую или пробел, например: 1, 2, 3");
        method.addActionListener(e -> hint.setText(switch (method.getSelectedIndex()) {
            case 1, 3, 5 -> "Строки через запятую, например: cat, dog, bird";
            default -> "Числа через запятую или пробел, например: 1, 2, 3";
        }));
        addRow(panel, "Метод:", method);
        addRow(panel, "Входные данные:", input);
        panel.add(hint);
        JButton execute = new JButton("Выполнить метод");
        execute.addActionListener(e -> run(() -> {
            String value = input.getText();
            Object result = switch (method.getSelectedIndex()) {
                case 0 -> StreamTasks.average(numbers(value));
                case 1 -> StreamTasks.uppercaseWithPrefix(strings(value));
                case 2 -> StreamTasks.squaresOfUnique(numbers(value));
                case 3 -> StreamTasks.lastElement(strings(value));
                case 4 -> StreamTasks.sumEven(numbers(value).stream().mapToInt(Integer::intValue).toArray());
                case 5 -> StreamTasks.stringsToMap(strings(value));
                default -> throw new IllegalStateException("Неизвестный метод");
            };
            append(operations[method.getSelectedIndex()] + ": " + result + "\n");
        }));
        addButtons(panel, execute);
        return panel;
    }

    private static List<Integer> numbers(String input) {
        if (input.isBlank()) return List.of();
        return Arrays.stream(input.trim().split("[,\\s]+"))
                .map(Integer::parseInt).toList();
    }

    private static List<String> strings(String input) {
        if (input.isBlank()) return List.of();
        List<String> result = new ArrayList<>();
        for (String item : input.split(",", -1)) {
            if (item.trim().isEmpty()) throw new IllegalArgumentException("Пустой элемент списка строк.");
            result.add(item.trim());
        }
        return result;
    }

    private static JPanel form() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 5));
        return panel;
    }

    private static void addRow(JPanel panel, String label, JComponent... fields) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row.add(new JLabel(label));
        for (JComponent field : fields) row.add(field);
        panel.add(row);
    }

    private static void addButtons(JPanel panel, JButton... buttons) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
        for (JButton button : buttons) row.add(button);
        panel.add(row);
    }

    private void chooseFile(JTextField field) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            field.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void append(String message) {
        output.append(message);
        output.setCaretPosition(output.getDocument().getLength());
    }

    private void run(Task task) {
        try {
            task.execute();
        } catch (Exception e) {
            append("Ошибка: " + (e.getMessage() == null ? e.getClass().getSimpleName() : e.getMessage()) + "\n");
        }
    }

    @FunctionalInterface
    private interface Task {
        void execute() throws Exception;
    }
}
