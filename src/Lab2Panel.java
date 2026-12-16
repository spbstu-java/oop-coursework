package coursework.src;
import lab02.src.Runner;
import lab02.src.Target;
import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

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
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        PrintStream oldOut = System.out;
        System.setOut(ps);
        runner.run();
        System.out.flush();
        System.setOut(oldOut);
        outputArea.append(baos.toString());
    }
}