package lab1;

public class Hero {

    private MoveStrategy moveStrategy;

    public void setMoveStrategy(MoveStrategy moveStrategy) {
        if (moveStrategy == null) {
            throw new IllegalArgumentException("Способ перемещения не задан");
        }
        this.moveStrategy = moveStrategy;
    }

    public String moveStr(String from, String to) {
        if (moveStrategy == null) {
            throw new IllegalStateException("Способ перемещения не выбран");
        }
        if (from == null || from.trim().isEmpty() || to == null || to.trim().isEmpty()) {
            throw new IllegalArgumentException("Нужны точка отправления и точка назначения");
        }
        return moveStrategy.move(from.trim(), to.trim());
    }
}
