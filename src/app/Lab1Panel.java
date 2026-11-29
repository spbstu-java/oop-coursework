package app;

import lab1.*;
import javax.swing.*;

final class Lab1Panel extends TaskPanel {
    private Hero hero = new Hero(new Point(0, 0), new WalkStrategy());
    private final JComboBox<String> strategy = new JComboBox<>(new String[]{"Пешком", "На лошади", "Полет"});
    private final JTextField x = field("3", "x");
    private final JTextField y = field("4", "y");
    private final JLabel position = new JLabel(hero.getPosition().toString());

    Lab1Panel() {
        super("Выберите способ перемещения и координаты точки назначения.");
        strategy.setName("strategy");
        row("Текущая позиция:", position);
        row("Стратегия:", strategy);
        row("Координата X:", x);
        row("Координата Y:", y);
        JPanel buttons = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        buttons.add(button("Переместить героя", "run", () -> execute(this::move)));
        buttons.add(button("Сбросить позицию", "reset", () -> execute(() -> {
            hero = new Hero(new Point(0, 0), new WalkStrategy());
            strategy.setSelectedIndex(0);
            position.setText(hero.getPosition().toString());
            System.out.println("Герой создан. Начальная позиция: " + hero.getPosition());
        })));
        row("", buttons);
        output.setText("Герой создан. Начальная позиция: " + hero.getPosition());
    }

    private void move() {
        int destX = integer(x), destY = integer(y);
        MovementStrategy selected = switch (strategy.getSelectedIndex()) {
            case 1 -> new HorseStrategy();
            case 2 -> new FlyStrategy();
            default -> new WalkStrategy();
        };
        hero.setMovementStrategy(selected);
        hero.move(new Point(destX, destY));
        position.setText(hero.getPosition().toString());
    }
}
