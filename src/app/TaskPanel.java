package app;

import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

abstract class TaskPanel extends JPanel {
    final JPanel form = new JPanel(new GridBagLayout());
    final JTextArea output = new JTextArea(12, 65);
    private int row;

    TaskPanel(String description) {
        super(new BorderLayout(8, 10));
        setBorder(BorderFactory.createEmptyBorder(8, 16, 16, 16));
        JPanel upper = new JPanel(new BorderLayout(0, 8));
        upper.add(new JLabel(description), BorderLayout.NORTH);
        upper.add(form, BorderLayout.CENTER);
        JScrollPane formScroll = new JScrollPane(upper);
        formScroll.setBorder(null);
        formScroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        formScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        add(formScroll, BorderLayout.NORTH);
        output.setName("output");
        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        JScrollPane scroll = new JScrollPane(output);
        scroll.setBorder(BorderFactory.createTitledBorder("Результат выполнения (только чтение)"));
        add(scroll, BorderLayout.CENTER);
        JButton clear = button("Очистить результат", "clear", () -> output.setText(""));
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        bottom.add(clear);
        add(bottom, BorderLayout.SOUTH);
    }

    void row(String label, Component field) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = row++;
        c.insets = new Insets(3, 0, 3, 8);
        c.anchor = GridBagConstraints.WEST;
        form.add(new JLabel(label), c);
        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        form.add(field, c);
    }

    static JTextField field(String value, String name) {
        JTextField f = new JTextField(value, 24);
        f.setName(name);
        return f;
    }

    static JButton button(String label, String name, Runnable action) {
        JButton b = new JButton(label);
        b.setName(name);
        b.addActionListener(e -> action.run());
        return b;
    }

    static int integer(JTextField f) { return Integer.parseInt(f.getText().trim()); }

    @FunctionalInterface interface Action { void run() throws Exception; }

    void execute(Action action) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream previousOut = System.out;
        PrintStream previousErr = System.err;
        try (PrintStream capture = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setOut(capture);
            System.setErr(capture);
            try { action.run(); }
            catch (NumberFormatException e) { capture.println("Ошибка: проверьте формат числовых данных."); }
            catch (java.util.NoSuchElementException e) { capture.println("Ошибка: коллекция пуста."); }
            catch (Exception e) { capture.println("Ошибка: " + (e.getMessage() == null ? e.getClass().getSimpleName() : e.getMessage())); }
            finally { System.setOut(previousOut); System.setErr(previousErr); }
        }
        output.setText(buffer.toString(StandardCharsets.UTF_8));
        output.setCaretPosition(0);
    }
}
