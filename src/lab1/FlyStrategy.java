package lab1;

public class FlyStrategy implements MoveStrategy {
    private static final double SPEED = 100.0;

    @Override
    public String getName() {
        return "Летит...";
    }

    @Override
    public void move(Point fromP, Point toP) {
        double dist = fromP.distTo(toP);
        double time = dist / SPEED;
        System.out.printf("Летит от %s до %s (дистанция %.2f, время %.2f)%n", fromP, toP, dist, time);
    }
}