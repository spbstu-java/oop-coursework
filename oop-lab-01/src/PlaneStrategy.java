public class PlaneStrategy implements MoveStrategy {
    @Override
    public String move(Point startPoint, Point targetPoint) {
        return String.format("Пролетел на самолете от %s до %s, дистанция: %d", startPoint.getCoordinates(), targetPoint.getCoordinates(), startPoint.getDistance(targetPoint));
    }
}
