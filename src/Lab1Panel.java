package coursework.src;
import javax.swing.*;
import lab01.src.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class Lab1Panel extends JPanel {
    private JTextField nameField, fromField, toField;
    private JComboBox<String> strategyBox;
    private JTextArea outputArea;

    public Lab1Panel() {
        setLayout(new BorderLayout(0, 15));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel topPanel = new JPanel(new BorderLayout(0, 10));
        topPanel.setOpaque(false);
        JPanel inputGrid = new JPanel(new GridLayout(4, 2, 10, 5));
        inputGrid.setOpaque(false);

        nameField = new JTextField("Артур");
        fromField = new JTextField("Деревня");
        toField = new JTextField("Замок");
        strategyBox = new JComboBox<>(new String[]{"Пешком", "На лошади", "Лететь"});

        inputGrid.add(new JLabel("Имя героя:"));
        inputGrid.add(nameField);
        inputGrid.add(new JLabel("Откуда:"));
        inputGrid.add(fromField);
        inputGrid.add(new JLabel("Куда:"));
        inputGrid.add(toField);
        inputGrid.add(new JLabel("Способ перемещения:"));
        inputGrid.add(strategyBox);
        topPanel.add(inputGrid, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttonPanel.setOpaque(false);
        JButton runBtn = new JButton("Переместить");
        JButton clearBtn = new JButton("Очистить лог");
        clearBtn.addActionListener(e -> outputArea.setText(""));
        buttonPanel.add(runBtn);
        buttonPanel.add(clearBtn);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setMargin(new Insets(15, 15, 15, 15));
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 215)),
                " Лог перемещения ",
                0, 0,
                new Font("Segoe UI", Font.BOLD, 13),
                new Color(0, 122, 255)
        ));
        add(scrollPane, BorderLayout.CENTER);
        runBtn.addActionListener(e -> run());
    }

    private void run() {
        String name = nameField.getText();
        String from = fromField.getText();
        String to = toField.getText();
        String strategy = (String) strategyBox.getSelectedItem();
        Hero hero = new Hero(name, getStrategy(strategy));
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        PrintStream oldOut = System.out;
        System.setOut(ps);
        hero.move(from, to);
        System.out.flush();
        System.setOut(oldOut);
        outputArea.append(baos.toString());
        fromField.setText(to);
    }

    private MoveStrategy getStrategy(String s) {
        if (s.equals("На лошади")) return new HorseStrategy();
        if (s.equals("Лететь")) return new FlyStrategy();
        return new WalkStrategy();
    }
}