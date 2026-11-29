package coursework.task1.strategy;

import coursework.output.Output;
import coursework.task1.Point;

/** Перемещение верхом на лошади. */
public class RideHorseStrategy implements MovementStrategy {

    @Override
    public String getName() {
        return "Верхом на лошади";
    }

    @Override
    public void move(Point from, Point to, Output output) {
        output.println("Едет на лошади из " + from + " в " + to + ".");
    }
}