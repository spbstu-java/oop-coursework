package lab01.src;

public class Hero {
    private String name;
    private MoveStrategy moveStrategy;

    public Hero(String name, MoveStrategy moveStrategy) {
        this.name = name;
        this.moveStrategy = moveStrategy;
    }

    public void setMoveStrategy(MoveStrategy moveStrategy) {
        this.moveStrategy = moveStrategy;
    }

    public void move(String from, String to) {
        System.out.print("[" + name + "] ");
        moveStrategy.move(from, to);
    }
}