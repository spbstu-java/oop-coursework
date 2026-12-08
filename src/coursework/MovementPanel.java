package coursework;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

final class MovementPanel extends AssignmentPanel {
    private final JTextField name = new JTextField("Артур");
    private final JTextField startX = new JTextField("0");
    private final JTextField startY = new JTextField("0");
    private final JTextField targetX = new JTextField();
    private final JTextField targetY = new JTextField();
    private final JComboBox<Hero.TravelMode> mode = new JComboBox<>(Hero.TravelMode.values());
    private Hero hero = new Hero("Артур", new Hero.Point(0, 0), Hero.TravelMode.WALKING);

    MovementPanel(String title) {
        super(title);
        JPanel fields = new JPanel(new GridLayout(0, 2, 8, 6));
        addField(fields, "Имя героя", name);
        addField(fields, "Начальная координата X", startX);
        addField(fields, "Начальная координата Y", startY);
        JButton reset = new JButton("Задать героя и начальную позицию");
        reset.addActionListener(event -> resetHero());
        fields.add(new JLabel());
        fields.add(reset);

        addField(fields, "Способ перемещения", mode);
        mode.addActionListener(event -> {
            hero.setStrategy(selectedMode());
            showStatus("Выбран способ перемещения.");
        });
        addField(fields, "Координата назначения X", targetX);
        addField(fields, "Координата назначения Y", targetY);
        JButton move = new JButton("Переместиться");
        move.addActionListener(event -> moveHero());
        fields.add(new JLabel());
        fields.add(move);
        setForm(fields);
        showStatus("");
    }

    private void resetHero() {
        try {
            String heroName = name.getText().strip();
            if (heroName.isEmpty()) {
                throw new IllegalArgumentException("Введите имя героя.");
            }
            Hero.Point start = new Hero.Point(
                    coordinate(startX, "Начальная координата X"),
                    coordinate(startY, "Начальная координата Y"));
            hero = new Hero(heroName, start, selectedMode());
            showStatus("Начальная позиция задана.");
        } catch (IllegalArgumentException exception) {
            showError(exception.getMessage());
        }
    }

    private void moveHero() {
        try {
            Hero.Point destination = new Hero.Point(
                    coordinate(targetX, "Координата назначения X"),
                    coordinate(targetY, "Координата назначения Y"));
            showStatus(hero.move(destination));
        } catch (IllegalArgumentException exception) {
            showError(exception.getMessage());
        }
    }

    private void showStatus(String message) {
        String status = hero.status() + "\nСпособ перемещения: " + selectedMode();
        showResult(message.isEmpty() ? status : message + "\n\n" + status);
    }

    private Hero.TravelMode selectedMode() {
        return (Hero.TravelMode) mode.getSelectedItem();
    }

    private static int coordinate(JTextField field, String label) {
        try {
            return Integer.parseInt(field.getText().strip());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(label + " — введите целое число.", exception);
        }
    }

    private static void addField(JPanel fields, String text, JComponent input) {
        JLabel label = new JLabel(text);
        label.setLabelFor(input);
        fields.add(label);
        fields.add(input);
    }
}
