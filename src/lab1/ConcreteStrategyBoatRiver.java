package lab1;

public class ConcreteStrategyBoatRiver implements MoveStrategy {
    @Override
    public String move(String from, String to) {
        return "Герой плывёт по реке на лодке из " + from + " в " + to;
    }
}
