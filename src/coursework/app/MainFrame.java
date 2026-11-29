package coursework.app;

import coursework.output.Output;
import coursework.output.TextAreaOutput;
import coursework.ui.Task1Panel;
import coursework.ui.Task2Panel;
import coursework.ui.Task3Panel;
import coursework.ui.Task4Panel;
import coursework.ui.TaskPanel;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

/** Главное окно: список заданий, панель ввода и общая область вывода. */
public final class MainFrame extends JFrame {

    private final JTextArea outputArea = new JTextArea(14, 90);
    private JSplitPane splitPane;

    public MainFrame() {
        super("Курсовая работа по ООП: задания 1–4");
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(false);
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        outputArea.setBorder(BorderFactory.createEmptyBorder(4, 6, 4, 6));

        Output output = new TextAreaOutput(outputArea);
        List<TaskPanel> panels = List.of(
                new Task1Panel(output),
                new Task2Panel(output),
                new Task3Panel(output),
                new Task4Panel(output));

        setContentPane(buildContent(panels));
        output.println("Выберите задание в списке, введите входные данные и нажмите кнопку выполнения.");
        output.println("Результат печатается только в этой области, защищённой от редактирования.");

        pack();
        splitPane.setDividerLocation(0.55);
        setMinimumSize(new Dimension(960, 720));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private JComponent buildContent(List<TaskPanel> panels) {
        JPanel cards = new JPanel(new CardLayout());
        List<String> titles = new ArrayList<>();
        for (TaskPanel panel : panels) {
            cards.add(panel.getView(), panel.getTitle());
            titles.add(panel.getTitle());
        }

        JComboBox<String> selector = new JComboBox<>(titles.toArray(new String[0]));
        selector.addActionListener(e -> {
            String title = (String) selector.getSelectedItem();
            ((CardLayout) cards.getLayout()).show(cards, title);
        });

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        header.add(new JLabel("Задание:"));
        header.add(selector);

        JPanel taskPanel = new JPanel(new BorderLayout());
        taskPanel.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        taskPanel.add(header, BorderLayout.NORTH);
        taskPanel.add(cards, BorderLayout.CENTER);

        JScrollPane outputScroll = new JScrollPane(outputArea);
        outputScroll.setBorder(BorderFactory.createTitledBorder("Вывод (только для чтения)"));

        JButton clearButton = new JButton("Очистить вывод");
        clearButton.addActionListener(e -> outputArea.setText(""));
        JPanel outputToolbar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
        outputToolbar.add(clearButton);

        JPanel outputPanel = new JPanel(new BorderLayout(0, 4));
        outputPanel.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));
        outputPanel.add(outputToolbar, BorderLayout.NORTH);
        outputPanel.add(outputScroll, BorderLayout.CENTER);

        splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, taskPanel, outputPanel);
        splitPane.setResizeWeight(0.55);
        splitPane.setDividerSize(8);
        splitPane.setBorder(null);
        return splitPane;
    }
}