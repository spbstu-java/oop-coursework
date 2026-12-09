package lab1;

public class ConcreteStrategyWalk implements MoveStrategy {
    @Override
    public String move(String from, String to) {
        return "Герой идёт пешком из " + from + " в " + to;
    }
}
