package coursework;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import lab2.AnnotatedMethodCaller;
import lab2.Knitter;

public class Lab2Panel extends JPanel {

    private final JTextField nameField = new JTextField("Мастерская «Петля»", 28);
    private final OutputArea output = new OutputArea();

    public Lab2Panel() {
        super(new BorderLayout(0, 8));
        setBorder(new EmptyBorder(12, 12, 12, 12));

        JButton run = new JButton("Выполнить");
        run.addActionListener(event -> run());
        nameField.addActionListener(event -> run());
        JButton clear = new JButton("Очистить");
        clear.addActionListener(event -> output.setText(""));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttons.setOpaque(false);
        buttons.add(run);
        buttons.add(clear);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(4, 4, 4, 4);
        constraints.anchor = GridBagConstraints.WEST;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.gridy = 0;
        constraints.gridx = 0;
        constraints.weightx = 0;
        form.add(new JLabel("Мастерская"), constraints);
        constraints.gridx = 1;
        constraints.weightx = 1;
        form.add(nameField, constraints);
        constraints.gridy = 1;
        constraints.gridx = 0;
        constraints.gridwidth = 2;
        form.add(buttons, constraints);

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(Ui.header(
                "Задание 2. Аннотация @Repeat и вызов скрытых методов",
                "Написать аннотацию с целочисленным параметром. Создать класс, содержащий публичные, " +
                        "защищенные и приватные методы (2–3 каждого вида) с параметрами, аннотировать любые из них. " +
                        "Вызвать из другого класса все аннотированные защищенные и приватные методы столько раз, сколько " +
                        "указано в параметре аннотации. Вызывающий методы код не должен зависеть от количества и типов " +
                        "параметров этих методов. Запрещается передавать вместо объектов null-ссылки, кроме случаев " +
                        "обработки специфичных вариантов поведения."
        ), BorderLayout.NORTH);
        top.add(form, BorderLayout.CENTER);

        add(top, BorderLayout.NORTH);
        add(Ui.scroll(output, "Результат"), BorderLayout.CENTER);
    }

    private void run() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            output.showText("Укажите название мастерской.");
            return;
        }
        output.setText("");
        output.appendLine("Мастерская: " + name);
        output.appendLine("");
        try {
            new AnnotatedMethodCaller().invokeAnnotated(new Knitter(name), output::appendLine);
        } catch (RuntimeException exception) {
            output.appendLine("Исключение: " + message(exception));
        }
    }

    private static String message(Throwable exception) {
        String text = exception.getMessage();
        if (text == null || text.isEmpty()) {
            return exception.getClass().getSimpleName();
        }
        return text;
    }
}
