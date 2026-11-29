package coursework.ui;

import coursework.output.Output;
import coursework.task1.Hero;
import coursework.task1.Point;
import coursework.task1.strategy.FlyStrategy;
import coursework.task1.strategy.MovementStrategy;
import coursework.task1.strategy.RideHorseStrategy;
import coursework.task1.strategy.WalkStrategy;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

/** Задание 1: выбор и смена стратегии перемещения героя. */
public final class Task1Panel implements TaskPanel {

    private static final String TITLE = "1. Стратегия перемещения героя";

    private final Output output;
    private final JPanel view = new JPanel(new GridBagLayout());

    private final JTextField nameField = new JTextField("Роман", 16);
    private final JTextField fromXField = new JTextField("0", 4);
    private final JTextField fromYField = new JTextField("0", 4);
    private final JTextField toXField = new JTextField("5", 4);
    private final JTextField toYField = new JTextField("3", 4);

    private final List<MovementStrategy> strategies = List.of(
            new WalkStrategy(), new RideHorseStrategy(), new FlyStrategy());
    private final JComboBox<MovementStrategy> strategyBox =
            new JComboBox<>(strategies.toArray(new MovementStrategy[0]));

    private Hero hero;
    private String heroName;

    public Task1Panel(Output output) {
        this.output = output;
        strategyBox.setRenderer(new StrategyRenderer());
        buildView();
    }

    @Override
    public String getTitle() {
        return TITLE;
    }

    @Override
    public JComponent getView() {
        return view;
    }

    private void buildView() {
        view.add(new JLabel("Имя героя:"), grid(0, 0));
        GridBagConstraints c = grid(1, 0);
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        view.add(nameField, c);

        view.add(new JLabel("Откуда (x, y):"), grid(0, 1));
        c = grid(1, 1);
        c.gridwidth = 2;
        view.add(coordinateRow(fromXField, fromYField), c);

        view.add(new JLabel("Куда (x, y):"), grid(0, 2));
        c = grid(1, 2);
        c.gridwidth = 2;
        view.add(coordinateRow(toXField, toYField), c);

        view.add(new JLabel("Способ перемещения:"), grid(0, 3));
        c = grid(1, 3);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        view.add(strategyBox, c);

        JButton moveButton = new JButton("Переместить");
        moveButton.addActionListener(e -> moveHero());
        view.add(moveButton, grid(2, 3));

        JLabel hint = new JLabel("<html><body style=\"width: 640px\">Герой создаётся один раз. "
                + "Способ перемещения берётся из списка при каждом нажатии, поэтому стратегию можно "
                + "менять между перемещениями.</body></html>");
        c = grid(0, 4);
        c.gridwidth = 3;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        view.add(hint, c);

        c = grid(0, 5);
        c.gridwidth = 3;
        c.weighty = 1;
        c.fill = GridBagConstraints.BOTH;
        view.add(new JPanel(), c);
    }

    private void moveHero() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            output.println("Ошибка: имя героя не может быть пустым.");
            return;
        }

        Point from;
        Point to;
        try {
            from = new Point(parseCoordinate(fromXField, "X отправления"),
                    parseCoordinate(fromYField, "Y отправления"));
            to = new Point(parseCoordinate(toXField, "X назначения"),
                    parseCoordinate(toYField, "Y назначения"));
        } catch (IllegalArgumentException e) {
            output.println("Ошибка: " + e.getMessage());
            return;
        }

        MovementStrategy strategy = (MovementStrategy) strategyBox.getSelectedItem();
        if (strategy == null) {
            output.println("Ошибка: выберите способ перемещения.");
            return;
        }

        if (hero == null || !name.equals(heroName)) {
            hero = new Hero(name, strategy, output);
            heroName = name;
        } else {
            hero.setStrategy(strategy);
        }
        output.println("Текущий способ перемещения: " + strategy.getName() + ".");
        hero.move(from, to);
    }

    private static int parseCoordinate(JTextField field, String name) {
        String text = field.getText().trim();
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(name + " должно быть целым числом.");
        }
    }

    private static JPanel coordinateRow(JTextField xField, JTextField yField) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        row.add(new JLabel("x ="));
        row.add(xField);
        row.add(new JLabel("y ="));
        row.add(yField);
        return row;
    }

    private static GridBagConstraints grid(int x, int y) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = x;
        c.gridy = y;
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;
        return c;
    }

    /** Показывает в списке название стратегии, а не имя класса. */
    private static final class StrategyRenderer extends DefaultListCellRenderer {

        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            setText(value instanceof MovementStrategy strategy
                    ? strategy.getName()
                    : String.valueOf(value));
            return this;
        }
    }
}