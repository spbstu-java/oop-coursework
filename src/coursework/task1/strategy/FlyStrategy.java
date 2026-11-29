package coursework.task1.strategy;

import coursework.output.Output;
import coursework.task1.Point;

/** Перемещение по воздуху. */
public class FlyStrategy implements MovementStrategy {

    @Override
    public String getName() {
        return "Полёт";
    }

    @Override
    public void move(Point from, Point to, Output output) {
        output.println("Летит из " + from + " в " + to + ".");
    }
}