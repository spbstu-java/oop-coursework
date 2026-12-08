package coursework;

import java.util.Objects;

final class Hero {
    record Point(int x, int y) {
        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    interface MovementStrategy {
        String move(String heroName, Point from, Point to);
    }

    enum TravelMode implements MovementStrategy {
        WALKING("Пешком", "идёт пешком"),
        RIDING("На лошади", "едет на лошади"),
        FLYING("Полёт", "летит");

        private final String label;
        private final String action;

        TravelMode(String label, String action) {
            this.label = label;
            this.action = action;
        }

        @Override
        public String move(String heroName, Point from, Point to) {
            return "%s %s из %s в %s.".formatted(heroName, action, from, to);
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private final String name;
    private Point position;
    private MovementStrategy strategy;

    Hero(String name, Point position, MovementStrategy strategy) {
        this.name = Objects.requireNonNull(name);
        this.position = Objects.requireNonNull(position);
        setStrategy(strategy);
    }

    void setStrategy(MovementStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy);
    }

    String move(Point destination) {
        if (position.equals(destination)) {
            return "Герой уже находится в этой точке.";
        }
        String message = strategy.move(name, position, destination);
        position = destination;
        return message;
    }

    String status() {
        return "Герой: %s%nПозиция: %s".formatted(name, position);
    }
}
