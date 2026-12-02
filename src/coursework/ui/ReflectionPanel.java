package coursework.ui;

import coursework.lab2.RepeatInvoker;
import coursework.lab2.Workshop;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;
import java.text.ParseException;
import java.util.function.Consumer;

@SuppressWarnings("serial")
public final class ReflectionPanel extends JPanel {
    public ReflectionPanel() {
        JTextArea output = Ui.area(false);
        JSpinner runs = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        runs.setFont(Ui.FONT);
        JLabel label = Ui.heading("Число демонстраций", 14);
        label.setLabelFor(runs);

        JButton run = Ui.button("Выполнить");
        run.addActionListener(event -> {
            try {
                runs.commitEdit();
            } catch (ParseException e) {
                Ui.showResult(output, "Введите целое число от 1 до 10.");
                return;
            }

            StringBuilder result = new StringBuilder();
            Consumer<String> writeLine = message -> result.append(message).append('\n');
            Workshop workshop = new Workshop(writeLine);
            int count = (Integer) runs.getValue();
            for (int runNumber = 1; runNumber <= count; runNumber++) {
                if (count > 1) {
                    result.append("Демонстрация ").append(runNumber).append('\n');
                }
                RepeatInvoker.invokeRepeatedly(workshop, writeLine);
                if (runNumber < count) {
                    result.append('\n');
                }
            }
            Ui.showResult(output, result.toString());
        });

        JPanel controls = Ui.stack(
                Ui.row(label, runs, run),
                Ui.hint("Число вызовов каждого метода задаёт аннотация @Repeat.")
        );
        Ui.page(this, "Аннотации и рефлексия", Ui.body(controls, Ui.field("Результат", output)));
    }
}
