package coursework.lab2;

import java.util.Arrays;
import java.util.function.Consumer;

public class Workshop {
    private final Consumer<String> output;

    public Workshop(Consumer<String> output) {
        this.output = output;
    }

    @Repeat(4)
    public void open(String name) {
        output.accept("Открытие мастерской: " + name);
    }

    public void countTools(int count) {
        output.accept("Инструментов: " + count);
    }

    @Repeat(2)
    protected void checkTemperature(double temperature, boolean calibrated) {
        output.accept("Проверка температуры: " + temperature + ", калибровка: " + calibrated);
    }

    protected void clean(String room) {
        output.accept("Уборка: " + room);
    }

    @Repeat(3)
    private void inspectOrder(Order order, int[] measurements) {
        output.accept("Проверка заказа: " + order + ", замеры: " + Arrays.toString(measurements));
    }

    @Repeat(1)
    private void mark(char mark) {
        output.accept("Метка: " + (int) mark + " (код символа)");
    }

    record Order(Tool tool, int quantity) {
    }

    record Tool(String name) {
    }
}
