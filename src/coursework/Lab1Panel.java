package coursework;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import lab1.Hero;
import lab1.StrategyChoice;

public class Lab1Panel extends JPanel {

    private final Hero hero = new Hero();
    private final JComboBox<StrategyChoice> strategies = new JComboBox<StrategyChoice>(StrategyChoice.values());
    private final JTextField fromField = new JTextField(16);
    private final JTextField toField = new JTextField(16);
    private final OutputArea output = new OutputArea();

    public Lab1Panel() {
        super(new BorderLayout(0, 8));
        setBorder(new EmptyBorder(12, 12, 12, 12));

        strategies.addActionListener(event -> fillPlaces());
        fillPlaces();
        fromField.addActionListener(event -> move());
        toField.addActionListener(event -> move());

        JButton move = new JButton("Переместить");
        move.addActionListener(event -> move());
        JButton finish = new JButton("Завершить путь");
        finish.addActionListener(event -> output.appendLine("Герой добрался до места назначения!"));
        JButton clear = new JButton("Очистить");
        clear.addActionListener(event -> output.setText(""));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttons.setOpaque(false);
        buttons.add(move);
        buttons.add(finish);
        buttons.add(clear);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(4, 4, 4, 4);
        constraints.anchor = GridBagConstraints.WEST;
        constraints.fill = GridBagConstraints.HORIZONTAL;

        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.weightx = 0;
        form.add(new JLabel("Способ"), constraints);
        constraints.gridx = 1;
        constraints.gridwidth = 3;
        constraints.weightx = 1;
        form.add(strategies, constraints);

        constraints.gridwidth = 1;
        constraints.gridy = 1;
        constraints.gridx = 0;
        constraints.weightx = 0;
        form.add(new JLabel("Откуда"), constraints);
        constraints.gridx = 1;
        constraints.weightx = 1;
        form.add(fromField, constraints);
        constraints.gridx = 2;
        constraints.weightx = 0;
        form.add(new JLabel("Куда"), constraints);
        constraints.gridx = 3;
        constraints.weightx = 1;
        form.add(toField, constraints);

        constraints.gridy = 2;
        constraints.gridx = 0;
        constraints.gridwidth = 4;
        constraints.weightx = 1;
        form.add(buttons, constraints);

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(Ui.header(
                "Задание 1. Стратегия перемещения",
                "В компьютерной игре герой (класс Hero) может перемещаться между двумя точками (метод move) " +
                        "различными способами: идти пешком, ехать на лошади, лететь и т. п. " +
                        "Реализовать классы, позволяющие пользователю выбирать и менять в ходе " +
                        "выполнения программы способ перемещения героя, используя паттерн “стратегия” " +
                        "([strategy](https://ru.wikipedia.org/wiki/Стратегия_(шаблон_проектирования))). " +
                        "Продемонстрировать работу реализованных классов. \n"
        ), BorderLayout.NORTH);
        top.add(form, BorderLayout.CENTER);

        add(top, BorderLayout.NORTH);
        add(Ui.scroll(output, "Результат"), BorderLayout.CENTER);
    }

    private void fillPlaces() {
        StrategyChoice choice = (StrategyChoice) strategies.getSelectedItem();
        if (choice == null) {
            return;
        }
        fromField.setText(choice.from());
        toField.setText(choice.to());
    }

    private void move() {
        StrategyChoice choice = (StrategyChoice) strategies.getSelectedItem();
        if (choice == null) {
            output.appendLine("Выберите способ перемещения.");
            return;
        }
        String from = fromField.getText().trim();
        String to = toField.getText().trim();
        if (from.isEmpty() || to.isEmpty()) {
            output.appendLine("Укажите, откуда и куда перемещается герой.");
            return;
        }
        hero.setMoveStrategy(choice.strategy());
        output.appendLine(hero.moveStr(from, to));
    }
}
