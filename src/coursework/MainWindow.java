package coursework;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public final class MainWindow extends JFrame {
    private static final String[] LABS = {
        "1. Перемещение героя",
        "2. Вызов методов по аннотации",
        "3. Переводчик",
        "4. Методы Stream API"
    };

    public MainWindow() {
        super("Практические задания по Java");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel content = new JPanel(new BorderLayout(0, 14));
        content.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        setContentPane(content);

        JComboBox<String> selector = new JComboBox<>(LABS);
        JPanel selection = new JPanel(new BorderLayout(12, 0));
        JLabel caption = new JLabel("Задание");
        caption.setLabelFor(selector);
        selection.add(caption, BorderLayout.WEST);
        selection.add(selector, BorderLayout.CENTER);
        content.add(selection, BorderLayout.NORTH);

        CardLayout cards = new CardLayout();
        JPanel panels = new JPanel(cards);
        for (int index = 0; index < LABS.length; index++) {
            String number = "0" + (index + 1);
            panels.add(createPanel(number), number);
        }
        selector.addActionListener(event -> cards.show(panels, "0" + (selector.getSelectedIndex() + 1)));
        content.add(panels, BorderLayout.CENTER);

        setMinimumSize(new Dimension(720, 580));
        setSize(900, 700);
        setLocationRelativeTo(null);
    }

    private JPanel createPanel(String number) {
        try {
            return LabPanelLoader.create(number);
        } catch (ReflectiveOperationException | IOException | LinkageError exception) {
            exception.printStackTrace(System.err);
            JTextArea error = new JTextArea("Не удалось загрузить задание " + number
                    + ".\nПересоберите проект в IntelliJ IDEA и запустите конфигурацию Coursework.");
            error.setEditable(false);
            JPanel panel = new JPanel(new BorderLayout());
            panel.add(new JScrollPane(error), BorderLayout.CENTER);
            return panel;
        }
    }
}
