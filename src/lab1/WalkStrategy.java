package lab1;

public class WalkStrategy implements MoveStrategy {
    private static final double SPEED = 10.0;

    @Override
    public String getName() {
        return "Идет пешком...";
    }

    @Override
    public void move(Point fromP, Point toP) {
        double dist = fromP.distTo(toP);
        double time = dist / SPEED;
        System.out.printf("Идёт пешком от %s до %s (дистанция %.2f, время %.2f)%n", fromP, toP, dist, time);
    }
}