package coursework;

import java.beans.PropertyEditor;
import java.beans.PropertyEditorManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import javax.swing.JTextField;
import org.laba.Hero;
import org.laba.Repeat;

public final class Lab02Panel extends LabPanel {
    private final JTextField name = new JTextField("Arthas");
    private final JTextField level = new JTextField("10");
    private final List<Invocation> invocations = new ArrayList<>();

    private record Argument(Parameter parameter, JTextField field) {}
    private record Invocation(Method method, int count, List<Argument> arguments) {}
    private record PreparedCall(Method method, int count, Object[] arguments) {}

    public Lab02Panel() {
        super("Вызвать методы");
        name.setName("heroName");
        level.setName("heroLevel");
        row("Имя героя", name);
        row("Уровень", level);

        Arrays.stream(Hero.class.getDeclaredMethods())
                .filter(method -> method.isAnnotationPresent(Repeat.class))
                .filter(method -> Modifier.isPrivate(method.getModifiers())
                        || Modifier.isProtected(method.getModifiers()))
                .sorted(Comparator.comparing(Method::getName).thenComparing(Method::toGenericString))
                .forEach(this::addInvocation);
    }

    private void addInvocation(Method method) {
        List<Argument> arguments = new ArrayList<>();
        for (Parameter parameter : method.getParameters()) {
            Class<?> type = parameter.getType();
            String initial = type == String.class ? "Test" : type == int.class ? "10" : "";
            JTextField field = new JTextField(initial);
            field.setName(parameter.getName());
            row(method.getName() + " · " + parameter.getName(), field);
            arguments.add(new Argument(parameter, field));
        }
        invocations.add(new Invocation(method, method.getAnnotation(Repeat.class).value(), arguments));
    }

    @Override
    protected Job prepare() {
        String selectedName = name.getText().strip();
        if (selectedName.isEmpty()) {
            throw new IllegalArgumentException("Введите имя героя.");
        }
        int selectedLevel;
        try {
            selectedLevel = Integer.parseInt(level.getText().strip());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Уровень должен быть целым числом.");
        }
        List<PreparedCall> calls = invocations.stream().map(invocation -> new PreparedCall(
                invocation.method(), invocation.count(), invocation.arguments().stream()
                        .map(Lab02Panel::parseArgument).toArray())).toList();
        return () -> {
            Hero hero = new Hero(selectedName, selectedLevel);
            return ConsoleCapture.read(() -> {
                hero.showLevel();
                for (PreparedCall call : calls) {
                    invoke(hero, call);
                }
            });
        };
    }

    private static Object parseArgument(Argument argument) {
        Parameter parameter = argument.parameter();
        Class<?> type = parameter.getType();
        String text = argument.field().getText();
        if (type == String.class) {
            return text;
        }
        try {
            if (type == char.class || type == Character.class) {
                if (text.length() != 1) {
                    throw new IllegalArgumentException();
                }
                return text.charAt(0);
            }
            PropertyEditor editor = PropertyEditorManager.findEditor(type);
            if (editor != null) {
                editor.setAsText(text.strip());
                if (editor.getValue() != null) {
                    return editor.getValue();
                }
            }
        } catch (IllegalArgumentException exception) {
            throw argumentError(parameter);
        }
        throw argumentError(parameter);
    }

    private static IllegalArgumentException argumentError(Parameter parameter) {
        return new IllegalArgumentException("Проверьте аргумент " + parameter.getName()
                + " (тип " + parameter.getType().getSimpleName() + ").");
    }

    private static void invoke(Hero hero, PreparedCall call) throws Exception {
        Method method = call.method();
        method.setAccessible(true);
        System.out.printf("%nВызов метода: %s, количество повторений: %d%n", method.getName(), call.count());
        try {
            for (int index = 0; index < call.count(); index++) {
                method.invoke(hero, call.arguments());
            }
        } catch (InvocationTargetException exception) {
            throw new IllegalArgumentException("Не удалось вызвать " + method.getName() + ".",
                    exception.getCause());
        }
    }
}
