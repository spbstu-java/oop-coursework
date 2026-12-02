package coursework.ui;

import coursework.lab1.Flying;
import coursework.lab1.Hero;
import coursework.lab1.HorseRiding;
import coursework.lab1.MovementStrategy;
import coursework.lab1.Walking;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.util.List;

@SuppressWarnings("serial")
public final class MovementPanel extends JPanel {
    public MovementPanel() {
        List<MovementStrategy> strategies = List.of(new Walking(), new HorseRiding(), new Flying());
        Hero hero = new Hero(strategies.getFirst());

        JComboBox<String> choices = new JComboBox<>(new String[]{"Пешком", "На лошади", "Полёт"});
        choices.setFont(Ui.FONT);
        JLabel label = Ui.heading("Способ перемещения", 14);
        label.setLabelFor(choices);
        JTextArea output = Ui.area(false);

        JButton move = Ui.button("Переместиться");
        move.addActionListener(event -> {
            hero.setMovementStrategy(strategies.get(choices.getSelectedIndex()));
            Ui.showResult(output, hero.move());
        });

        JPanel controls = Ui.row(label, choices, move);
        Ui.page(this, "Способы перемещения", Ui.body(controls, Ui.field("Результат", output)));
    }
}
