package coursework;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

final class CourseworkPanel extends JPanel {
    CourseworkPanel() {
        super(new BorderLayout(0, 12));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        String[] assignments = {
                "1. Перемещение героя",
                "2. Аннотация и рефлексия",
                "3. Переводчик",
                "4. Stream API"
        };
        JComboBox<String> selector = new JComboBox<>(assignments);
        JLabel label = new JLabel("Задание");
        label.setLabelFor(selector);
        JPanel navigation = new JPanel(new BorderLayout(8, 0));
        navigation.add(label, BorderLayout.WEST);
        navigation.add(selector, BorderLayout.CENTER);
        add(navigation, BorderLayout.NORTH);

        CardLayout cardLayout = new CardLayout();
        JPanel forms = new JPanel(cardLayout);
        forms.add(new MovementPanel(assignments[0]), assignments[0]);
        forms.add(new ReflectionPanel(assignments[1]), assignments[1]);
        forms.add(new TranslationPanel(assignments[2]), assignments[2]);
        forms.add(new StreamsPanel(assignments[3]), assignments[3]);
        selector.addActionListener(event ->
                cardLayout.show(forms, (String) selector.getSelectedItem()));
        add(forms, BorderLayout.CENTER);
    }
}

abstract class AssignmentPanel extends JPanel {
    private final JPanel form = new JPanel(new BorderLayout());
    private final JTextArea result = new JTextArea(8, 54);
    private final JTextArea errors = new JTextArea(3, 54);

    AssignmentPanel(String title) {
        super(new BorderLayout(0, 12));
        form.setBorder(BorderFactory.createTitledBorder(title));
        add(form, BorderLayout.CENTER);

        JPanel output = new JPanel(new GridLayout(0, 2, 8, 0));
        output.add(outputPane("Результат", result));
        output.add(outputPane("Ошибки", errors));
        add(output, BorderLayout.SOUTH);
    }

    protected final void setForm(JPanel fields) {
        form.removeAll();
        form.add(fields, BorderLayout.NORTH);
    }

    protected final void showResult(String message) {
        result.setText(message);
        errors.setText("");
    }

    protected final void showError(String message) {
        errors.setText(message);
    }

    private static JScrollPane outputPane(String title, JTextArea area) {
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.getAccessibleContext().setAccessibleName(title);
        JScrollPane pane = new JScrollPane(area);
        pane.setBorder(BorderFactory.createTitledBorder(title));
        return pane;
    }
}
