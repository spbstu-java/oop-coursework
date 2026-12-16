package coursework.src;
import javax.swing.*;

public class MainApp {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        JFrame frame = new JFrame("Курсовая работа");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(850, 600);
        frame.setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Лабораторная 1", new Lab1Panel());
        tabs.addTab("Лабораторная 2", new Lab2Panel());
        tabs.addTab("Лабораторная 3", new Lab3Panel());
        tabs.addTab("Лабораторная 4", new Lab4Panel());

        frame.add(tabs);
        frame.setVisible(true);
    }
}