package lab1;

public enum StrategyChoice {
    WALK("Идёт пешком", "леса", "домой"),
    HORSE("Едет на лошади", "замка", "поле"),
    FLY("Летит на драконе", "башни", "город"),
    BOAT("Плывёт на лодке", "долины островов", "большой мир"),
    RAFT("Плывёт на плоту", "острова", "причалу");

    private final String title;
    private final String from;
    private final String to;

    StrategyChoice(String title, String from, String to) {
        this.title = title;
        this.from = from;
        this.to = to;
    }

    public String title() {
        return title;
    }

    public String from() {
        return from;
    }

    public String to() {
        return to;
    }

    public MoveStrategy strategy() {
        switch (this) {
            case WALK:
                return new ConcreteStrategyWalk();
            case HORSE:
                return new ConcreteStrategyHorse();
            case FLY:
                return new ConcreteStrategyFly();
            case BOAT:
                return new ConcreteStrategyBoatRiver();
            case RAFT:
                return new ConcreteStrategyRaftLake();
            default:
                throw new IllegalStateException(name());
        }
    }

    @Override
    public String toString() {
        return title;
    }
}
