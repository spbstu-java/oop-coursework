package coursework.task2;

import coursework.output.Output;

/**
 * Класс с public, protected и private методами (по 3 каждого вида), все методы
 * имеют параметры. Защищённые и приватные методы помечены аннотацией
 * {@code @Repeat}, чтобы их можно было вызывать рефлексией из другого класса
 * столько раз, сколько указывает параметр аннотации.
 */
public class AnnotatedClass {

    private final Output output;

    public AnnotatedClass(Output output) {
        if (output == null) {
            throw new IllegalArgumentException("Приёмник вывода не может быть null.");
        }
        this.output = output;
    }

    // ---------- public методы (не вызываются автоматически) ----------

    public String greet(String name, int hour) {
        return "Привет, " + name + "! Сейчас " + hour + " ч.";
    }

    public int sum(int a, int b) {
        return a + b;
    }

    public void describe(double value) {
        output.println("  [public] describe(" + value + ")");
    }

    // ---------- protected методы (аннотированы) ----------

    @Repeat(2)
    protected void log(String message, long id) {
        output.println("  [protected] log(message=\"" + message + "\", id=" + id + ")");
    }

    @Repeat(3)
    protected int transform(int base, String suffix, boolean flag) {
        output.println("  [protected] transform(base=" + base + ", suffix=\"" + suffix + "\", flag=" + flag + ")");
        return base;
    }

    @Repeat(2)
    protected void applyWrap(Integer factor, double ratio) {
        output.println("  [protected] applyWrap(factor=" + factor + ", ratio=" + ratio + ")");
    }

    // ---------- private методы (аннотированы) ----------

    @Repeat(4)
    private int calc(int a, int b) {
        output.println("  [private] calc(a=" + a + ", b=" + b + ") -> " + (a - b));
        return a - b;
    }

    @Repeat(2)
    private String secret(String token) {
        output.println("  [private] secret(token=\"" + token + "\")");
        return token;
    }

    @Repeat(3)
    private void process(Object payload, long offset, char marker) {
        output.println("  [private] process(payload=" + payload.getClass().getSimpleName()
                + ", offset=" + offset + ", marker='" + printable(marker) + "')");
    }

    /** Печатает управляющие символы escape-последовательностью, чтобы они были видны в текстовой области. */
    private static String printable(char value) {
        return value < 0x20 ? String.format("\\u%04X", (int) value) : String.valueOf(value);
    }
}