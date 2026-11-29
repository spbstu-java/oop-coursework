package app;

import main.java.ru.spbstu.lab2.*;
import javax.swing.*;

final class Lab2Panel extends TaskPanel {
    private final JTextField message = field("Демонстрация публичного метода", "message");
    private final JTextField first = field("5", "first");
    private final JTextField second = field("7", "second");
    private final JTextField number = field("10", "number");
    private final JTextField decimal = field("4.5", "decimal");
    private final JTextField string = field("Тестовая строка", "string");
    private final JTextField person = field("Петя", "person");
    private final JCheckBox active = new JCheckBox("true / активен", true);

    Lab2Panel() {
        super("Публичные методы и повторный вызов аннотированных методов.");
        row("showMessage: сообщение", message);
        row("calculateSum: первое число", first);
        row("calculateSum: второе число", second);
        row("int (все параметры этого типа)", number);
        row("double (рейтинг)", decimal);
        row("String (текст / имя)", string);
        row("Person (имя)", person);
        row("boolean", active);
        row("", button("Выполнить методы", "run", () -> execute(this::runMethods)));
    }

    private void runMethods() {
        int a = integer(first), b = integer(second), n = integer(number);
        double d = Double.parseDouble(decimal.getText().trim().replace(',', '.'));
        if (!Double.isFinite(d)) throw new IllegalArgumentException("Рейтинг должен быть конечным числом.");
        Worker worker = new Worker();
        System.out.println("Публичные методы");
        worker.showMessage(message.getText());
        worker.calculateSum(a, b);
        System.out.println("\nАннотированные protected/private методы");
        new AnnotationProcessor().process(worker, parameter -> {
            Class<?> type = parameter.getType();
            if (type == int.class || type == Integer.class) return n;
            if (type == double.class || type == Double.class) return d;
            if (type == String.class) return string.getText();
            if (type == boolean.class || type == Boolean.class) return active.isSelected();
            if (type == Person.class) return new Person(person.getText());
            throw new IllegalArgumentException("Не настроено создание аргумента: " + type.getName());
        });
        System.out.println("\nПрограмма завершена.");
    }
}
