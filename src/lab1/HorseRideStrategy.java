package lab1;

public class HorseRideStrategy implements MoveStrategy {
    private static final double SPEED = 40.0;

    @Override
    public String getName() {
        return "Скачет на лошади...";
    }

    @Override
    public void move(Point fromP, Point toP) {
        double dist = fromP.distTo(toP);
        double time = dist / SPEED;
        System.out.printf("Скачет на лошади от %s до %s (дистанция %.2f, время %.2f)%n", fromP, toP, dist, time);
    }
}