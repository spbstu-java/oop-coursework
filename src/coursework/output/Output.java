package coursework.output;

/**
 * Приёмник текстового вывода. Задания не зависят от {@code System.out}:
 * в приложении с графическим интерфейсом вывод попадает в текстовую область.
 */
public interface Output {

    /** Добавляет текст без перевода строки. */
    void print(String text);

    /** Добавляет текст и завершает строку. */
    void println(String text);

    /** Завершает текущую строку. */
    void println();
}