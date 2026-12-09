package lab1;

public class ConcreteStrategyRaftLake implements MoveStrategy {
    @Override
    public String move(String from, String to) {
        return "Герой плывёт на плоту с " + from + " к " + to;
    }
}
