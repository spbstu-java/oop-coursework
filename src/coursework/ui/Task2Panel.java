package coursework.ui;

import coursework.output.Output;
import coursework.task2.AnnotatedClass;
import coursework.task2.AnnotatedMethodInvoker;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;

/** Задание 2: автоматический вызов аннотированных protected/private методов. */
public final class Task2Panel implements TaskPanel {

    private static final String TITLE = "2. Аннотация и рефлексия";

    private final Output output;
    private final JPanel view = new JPanel(new BorderLayout(0, 8));

    public Task2Panel(Output output) {
        this.output = output;

        JLabel description = new JLabel("<html><body style=\"width: 780px\">Класс <b>AnnotatedClass</b> "
                + "содержит public, protected и private методы. Методы, помеченные аннотацией "
                + "<b>@Repeat(n)</b>, вызываются рефлексией n раз. Аргументы подбираются по типам "
                + "параметров, поэтому код вызывателя не зависит от количества и типов параметров "
                + "методов.</body></html>");

        JButton runButton = new JButton("Выполнить демонстрацию");
        runButton.addActionListener(e -> run());
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 4));
        controls.add(runButton);

        view.add(description, BorderLayout.NORTH);
        view.add(controls, BorderLayout.CENTER);
    }

    @Override
    public String getTitle() {
        return TITLE;
    }

    @Override
    public JComponent getView() {
        return view;
    }

    private void run() {
        output.println();
        output.println("=== Задание 2: автоматический вызов аннотированных protected/private методов ===");
        AnnotatedClass instance = new AnnotatedClass(output);
        try {
            AnnotatedMethodInvoker.invokeAnnotatedProtectedAndPrivate(AnnotatedClass.class, instance, output);
        } catch (ReflectiveOperationException e) {
            output.println("Ошибка рефлексионного вызова: " + e.getMessage());
        }
    }
}