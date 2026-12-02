public class WalkStrategy implements MoveStrategy {
    @Override
    public String move(Point startPoint, Point targetPoint) {
        return String.format("Прошел пешком от %s до %s, дистанция: %d", startPoint.getCoordinates(), targetPoint.getCoordinates(), startPoint.getDistance(targetPoint));
    }
}
