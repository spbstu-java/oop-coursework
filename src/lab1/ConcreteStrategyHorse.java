package lab1;

public class ConcreteStrategyHorse implements MoveStrategy {
    @Override
    public String move(String from, String to) {
        return "Герой едет на лошади из " + from + " в " + to;
    }
}
