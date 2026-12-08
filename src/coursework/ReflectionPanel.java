package coursework;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

final class ReflectionPanel extends AssignmentPanel {
    private final Map<Method, List<Supplier<Object>>> editors = new LinkedHashMap<>();

    ReflectionPanel(String title) {
        super(title);
        JPanel form = new JPanel(new BorderLayout(8, 8));
        JComboBox<String> selector = new JComboBox<>();
        JPanel selection = new JPanel(new BorderLayout(8, 0));
        JLabel label = new JLabel("Аргументы метода");
        label.setLabelFor(selector);
        selection.add(label, BorderLayout.WEST);
        selection.add(selector, BorderLayout.CENTER);
        form.add(selection, BorderLayout.NORTH);

        CardLayout layout = new CardLayout();
        JPanel cards = new JPanel(layout);
        JButton run = new JButton("Вызвать все методы");
        form.add(cards, BorderLayout.CENTER);
        form.add(run, BorderLayout.SOUTH);
        setForm(form);

        try {
            for (Method method : AnnotationRunner.annotatedMethods(DemoMethods.class)) {
                JPanel fields = new JPanel(new GridLayout(0, 2, 8, 6));
                List<Supplier<Object>> arguments = new ArrayList<>();
                Class<?>[] types = method.getParameterTypes();
                for (int index = 0; index < types.length; index++) {
                    Class<?> type = types[index];
                    String field = "Аргумент " + (index + 1);
                    arguments.add(addArgument(fields, method.getName(), field,
                            ArgumentFactory.createArgument(type)));
                }
                editors.put(method, arguments);
                String card = Arrays.stream(types).map(Class::getSimpleName)
                        .collect(Collectors.joining(", ", method.getName() + "(", ")"));
                cards.add(fields, card);
                selector.addItem(card);
            }
        } catch (ReflectiveOperationException | IllegalArgumentException exception) {
            run.setEnabled(false);
            showError("Не удалось подготовить аргументы: " + exception.getMessage());
        }

        selector.addActionListener(event -> layout.show(cards, (String) selector.getSelectedItem()));
        run.addActionListener(event -> runMethods(selector));
    }

    private void runMethods(JComboBox<String> selector) {
        Map<Method, Object[]> values = new LinkedHashMap<>();
        try {
            for (var entry : editors.entrySet()) {
                try {
                    values.put(entry.getKey(), entry.getValue().stream().map(Supplier::get).toArray());
                } catch (IllegalArgumentException exception) {
                    selector.setSelectedIndex(values.size());
                    throw exception;
                }
            }
            showResult(AnnotationRunner.run(new DemoMethods(), values::get));
        } catch (InvocationTargetException exception) {
            showError("Ошибка вызванного метода: " + exception.getCause());
        } catch (ReflectiveOperationException | IllegalArgumentException exception) {
            showError(exception.getMessage());
        }
    }

    private static Supplier<Object> addArgument(JPanel fields, String method, String label, Object initial) {
        return switch (initial) {
            case Person person -> {
                JTextField name = addTextField(fields, label + " — имя", person.name());
                JTextField age = addTextField(fields, label + " — возраст", person.age());
                yield () -> new Person(name.getText(), parse(age, method, label + " — возраст",
                        "целое число", Integer::parseInt));
            }
            case Boolean value -> {
                JCheckBox input = new JCheckBox();
                input.setSelected(value);
                addField(fields, label + " (boolean)", input);
                yield input::isSelected;
            }
            case Integer value -> {
                JTextField input = addTextField(fields, label + " (int)", value);
                yield () -> parse(input, method, label, "целое число", Integer::parseInt);
            }
            case Double value -> {
                JTextField input = addTextField(fields, label + " (double)", value);
                yield () -> parse(input, method, label, "вещественное число", Double::parseDouble);
            }
            case String value -> addTextField(fields, label + " (String)", value)::getText;
            default -> throw new IllegalArgumentException("Тип поля не поддерживается: " + initial.getClass().getName());
        };
    }

    private static <T> T parse(JTextField input, String method, String label, String expected,
                               Function<String, T> parseValue) {
        try {
            return parseValue.apply(input.getText().strip());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(method + ", " + label + ": введите " + expected + ".", exception);
        }
    }

    private static JTextField addTextField(JPanel fields, String label, Object initial) {
        JTextField input = new JTextField(initial.toString());
        addField(fields, label, input);
        return input;
    }

    private static void addField(JPanel fields, String text, JComponent input) {
        JLabel label = new JLabel(text);
        label.setLabelFor(input);
        fields.add(label);
        fields.add(input);
    }
}
