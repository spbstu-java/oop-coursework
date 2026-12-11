package lab1;

public interface MoveStrategy {
    String getName();

    void move(Point from, Point to);
}