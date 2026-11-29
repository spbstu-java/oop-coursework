package coursework.task1.strategy;

import coursework.output.Output;
import coursework.task1.Point;

/** Перемещение пешком. */
public class WalkStrategy implements MovementStrategy {

    @Override
    public String getName() {
        return "Пешком";
    }

    @Override
    public void move(Point from, Point to, Output output) {
        output.println("Идёт пешком из " + from + " в " + to + ".");
    }
}