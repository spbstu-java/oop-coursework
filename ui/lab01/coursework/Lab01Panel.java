package coursework;

import javax.swing.JComboBox;
import javax.swing.JTextField;
import org.laba.Flying;
import org.laba.Hero;
import org.laba.HorseRiding;
import org.laba.Locomotion;
import org.laba.Walking;

public final class Lab01Panel extends LabPanel {
    private final JTextField name = new JTextField("Артур");
    private final JComboBox<String> movement = new JComboBox<>(
            new String[]{"Пешком", "На лошади", "Лететь"});
    private Hero hero;

    public Lab01Panel() {
        super("Переместить героя");
        name.setName("heroName");
        movement.setName("movement");
        row("Имя героя", name);
        row("Способ перемещения", movement);
    }

    @Override
    protected Job prepare() {
        String selectedName = name.getText().strip();
        if (selectedName.isEmpty()) {
            throw new IllegalArgumentException("Введите имя героя.");
        }
        Locomotion strategy = switch (movement.getSelectedIndex()) {
            case 0 -> new Walking();
            case 1 -> new HorseRiding();
            case 2 -> new Flying();
            default -> throw new IllegalArgumentException("Выберите способ перемещения.");
        };
        return () -> {
            if (hero == null || !hero.name.equals(selectedName)) {
                hero = new Hero(selectedName);
            }
            hero.setLocomotion(strategy);
            return "Герой: " + hero.name + "\n" + ConsoleCapture.read(hero::move);
        };
    }
}
