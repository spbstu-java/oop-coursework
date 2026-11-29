package coursework.task1;

import coursework.output.Output;
import coursework.task1.strategy.MovementStrategy;

/**
 * Герой игры. Умеет перемещаться между двумя точками,
 * при этом способ перемещения (стратегия) может быть выбран и
 * изменён в ходе выполнения программы.
 */
public class Hero {

    private final String name;
    private final Output output;
    private MovementStrategy strategy;

    public Hero(String name, MovementStrategy strategy, Output output) {
        if (output == null) {
            throw new IllegalArgumentException("Приёмник вывода не может быть null.");
        }
        this.name = name;
        this.output = output;
        setStrategy(strategy);
    }

    /** Позволяет выбрать или сменить способ перемещения в любой момент. */
    public void setStrategy(MovementStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Стратегия перемещения не может быть null.");
        }
        this.strategy = strategy;
    }

    public MovementStrategy getStrategy() {
        return strategy;
    }

    /** Перемещает героя между двумя точками выбранным способом. */
    public void move(Point from, Point to) {
        output.print(name + " ");
        strategy.move(from, to, output);
    }
}