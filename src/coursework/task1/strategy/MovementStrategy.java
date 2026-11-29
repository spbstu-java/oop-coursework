package coursework.task1.strategy;

import coursework.output.Output;
import coursework.task1.Point;

/**
 * Стратегия перемещения героя.
 * Каждая реализация определяет свой способ попасть из точки from в точку to.
 */
public interface MovementStrategy {

    /**
     * Человекочитаемое название способа перемещения.
     *
     * @return имя стратегии
     */
    String getName();

    /**
     * Перемещает героя между двумя точками.
     *
     * @param from   точка отправления
     * @param to     точка назначения
     * @param output приёмник вывода
     */
    void move(Point from, Point to, Output output);
}