package lab01.src;

public class FlyStrategy implements MoveStrategy {
    @Override
    public void move(String from, String to) {
        System.out.println("Герой летит из \"" + from + "\" в \"" + to + "\"");
    }
}