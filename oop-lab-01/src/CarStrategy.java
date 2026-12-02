public class CarStrategy implements MoveStrategy {
    @Override
    public String move(Point startPoint, Point targetPoint) {
        return String.format("Проехал на машине от %s до %s, дистанция: %d", startPoint.getCoordinates(), targetPoint.getCoordinates(), startPoint.getDistance(targetPoint));
    }
}
