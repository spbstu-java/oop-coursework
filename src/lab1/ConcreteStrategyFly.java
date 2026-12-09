package lab1;

public class ConcreteStrategyFly implements MoveStrategy {
    @Override
    public String move(String from, String to) {
        return "Герой летит на драконе из " + from + " в " + to;
    }
}
