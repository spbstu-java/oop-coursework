package app;

import javax.swing.*;
import java.awt.*;

public final class CourseworkApp extends JFrame {
    public CourseworkApp() {
        super("Курсовая работа по ООП — Егоров Глеб");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(780, 620));
        setSize(930, 760);
        setLocationRelativeTo(null);
        String[] names = {"1. Паттерн «Стратегия»", "2. Аннотации и Reflection API",
                "3. Переводчик", "4. Stream API"};
        JComboBox<String> tasks = new JComboBox<>(names);
        tasks.setName("tasks");
        JPanel cards = new JPanel(new CardLayout());
        cards.add(new Lab1Panel(), "0");
        cards.add(new Lab2Panel(), "1");
        cards.add(new Lab3Panel(), "2");
        cards.add(new Lab4Panel(), "3");
        tasks.addActionListener(e -> ((CardLayout) cards.getLayout()).show(cards, String.valueOf(tasks.getSelectedIndex())));
        JPanel top = new JPanel(new BorderLayout(12, 8));
        top.setBorder(BorderFactory.createEmptyBorder(12, 16, 8, 16));
        JLabel title = new JLabel("Лабораторные работы 1–4");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        top.add(title, BorderLayout.NORTH);
        top.add(new JLabel("Выберите задание:"), BorderLayout.WEST);
        top.add(tasks, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);
        add(cards, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) { }
            new CourseworkApp().setVisible(true);
        });
    }
}
