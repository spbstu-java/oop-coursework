import java.util.function.Consumer;

public class Zebra {
    private final Consumer<String> output;

    public Zebra() {
        this(System.out::println);
    }

    public Zebra(Consumer<String> output) {
        this.output = output;
    }

    @Repeat(2)
    public void greet(String name) {
        output.accept("Зебру зовут " + name);
    }

    public void walk(int minutes) {
        output.accept("Зебра гуляет " + minutes + " минут");
    }

    @Repeat(2)
    protected void eat(Food food) {
        output.accept("Зебра ест: " + food);
    }

    @Repeat(3)
    protected void run(String place, int minutes) {
        output.accept("Зебра бежит. Место: " + place + ", время: " + minutes + " минут");
    }

    protected void drink(double liters) {
        output.accept("Зебра пьёт " + liters + " литров воды");
    }

    @Repeat(2)
    private void sleep(int hours, boolean inShade) {
        output.accept("Зебра спит " + hours + " часов, в тени: " + inShade);
    }

    @Repeat(4)
    private void hide(String place, double distance, char herdMark) {
        output.accept("Зебра прячется. Место: " + place
                + ", расстояние: " + distance + " м, метка стада: " + herdMark);
    }

    private void rest(int minutes) {
        output.accept("Зебра отдыхает " + minutes + " минут");
    }
}
