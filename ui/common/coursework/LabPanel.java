package coursework;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.util.concurrent.ExecutionException;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingWorker;

public abstract class LabPanel extends JPanel {
    private final JPanel form = new JPanel();
    private final JButton run;
    private final JTextArea output = new JTextArea();

    protected LabPanel(String action) {
        super(new BorderLayout(0, 12));
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        run = new JButton(action);
        run.addActionListener(event -> execute());

        JPanel controls = new JPanel(new BorderLayout(0, 10));
        controls.add(form, BorderLayout.CENTER);
        JPanel actions = new JPanel(new BorderLayout());
        actions.add(run, BorderLayout.WEST);
        controls.add(actions, BorderLayout.SOUTH);
        add(controls, BorderLayout.NORTH);

        output.setName("output");
        output.setEditable(false);
        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        output.setMargin(new java.awt.Insets(8, 8, 8, 8));
        output.getAccessibleContext().setAccessibleName("Результат");

        JPanel result = new JPanel(new BorderLayout(0, 5));
        JLabel heading = new JLabel("Результат");
        heading.setLabelFor(output);
        result.add(heading, BorderLayout.NORTH);
        result.add(new JScrollPane(output), BorderLayout.CENTER);
        add(result, BorderLayout.CENTER);
    }

    protected final void row(String label, JComponent control) {
        JLabel caption = new JLabel(label);
        Dimension size = caption.getPreferredSize();
        caption.setPreferredSize(new Dimension(170, size.height));
        caption.setLabelFor(control instanceof JScrollPane scroll
                ? scroll.getViewport().getView() : control);
        JPanel row = new JPanel(new BorderLayout(10, 0));
        row.add(caption, BorderLayout.WEST);
        row.add(control, BorderLayout.CENTER);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, row.getPreferredSize().height));
        row.setAlignmentX(LEFT_ALIGNMENT);
        if (form.getComponentCount() > 0) {
            form.add(Box.createVerticalStrut(7));
        }
        form.add(row);
    }

    protected final JTextArea inputArea(String name, String initial, int rows) {
        JTextArea area = new JTextArea(initial, rows, 32);
        area.setName(name);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createEmptyBorder(4, 5, 4, 5));
        return area;
    }

    @FunctionalInterface
    protected interface Job {
        String run() throws Exception;
    }

    protected abstract Job prepare();

    private void execute() {
        Job job;
        try {
            job = prepare();
        } catch (IllegalArgumentException exception) {
            showError(exception);
            return;
        }
        run.setEnabled(false);
        output.setText("Выполняется…");
        new SwingWorker<String, Void>() {
            @Override
            protected String doInBackground() throws Exception {
                return job.run();
            }

            @Override
            protected void done() {
                try {
                    output.setText(get());
                } catch (ExecutionException exception) {
                    showError(exception.getCause());
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    showError(exception);
                } finally {
                    output.setCaretPosition(0);
                    run.setEnabled(true);
                }
            }
        }.execute();
    }

    private void showError(Throwable exception) {
        String message = exception.getMessage();
        output.setText("Ошибка. " + (message == null ? exception.getClass().getSimpleName() : message));
        output.setCaretPosition(0);
    }
}
