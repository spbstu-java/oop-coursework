package coursework.src;
import lab02.src.Runner;
import lab02.src.Target;
import javax.swing.*;
import java.awt.*;

public class Lab2Panel extends JPanel {
    private JTextArea outputArea;

    public Lab2Panel() {
        setLayout(new BorderLayout());
        JButton runBtn = new JButton("Запустить рефлексию");
        runBtn.addActionListener(e -> run());
        add(runBtn, BorderLayout.NORTH);
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
    }

    private void run() {
        outputArea.setText("");
        Target target = new Target();
        Runner runner = new Runner(target);
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        java.io.PrintStream ps = new java.io.PrintStream(baos);
        java.io.PrintStream oldOut = System.out;
        System.setOut(ps);
        try {
            runner.run();
        } catch (Exception ex) {
            outputArea.append("Ошибка: " + ex.getMessage() + "\n");
        }
        System.out.flush();
        System.setOut(oldOut);
        outputArea.append(baos.toString());
    }
}