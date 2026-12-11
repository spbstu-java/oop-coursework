package lab1;

public class Hero {
    private final String name;
    private MoveStrategy MoveStrategy;

    public Hero(String name, MoveStrategy MoveStrategy) {
        this.name = name;
        this.MoveStrategy = MoveStrategy;
    }

    public String getName() {
        return name;
    }

    public MoveStrategy getMoveStrategy() {
        return MoveStrategy;
    }

    public void setMoveStrategy(MoveStrategy MoveStrategy) {
        this.MoveStrategy = MoveStrategy;
        System.out.printf("У героя \"%s\" был изменен способ перемещения на \"%s\"%n", name, MoveStrategy.getName());
    }

    public void move(Point from, Point to) {
        if (MoveStrategy == null) {
            throw new IllegalStateException("Способ перемещения не задан");
        }
        System.out.printf("Герой %s \"(%s)\":%n", name, MoveStrategy.getName());
        MoveStrategy.move(from, to);
    }
}