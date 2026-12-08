package coursework;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

final class AnnotationRunner {
    static List<Method> annotatedMethods(Class<?> type) {
        return Arrays.stream(type.getDeclaredMethods())
                .filter(method -> Modifier.isProtected(method.getModifiers())
                        || Modifier.isPrivate(method.getModifiers()))
                .filter(method -> method.isAnnotationPresent(Repeat.class))
                .sorted(Comparator.comparing(Method::getName).thenComparing(Method::toGenericString))
                .toList();
    }

    static String run(Object target, Function<Method, Object[]> arguments)
            throws ReflectiveOperationException {
        StringBuilder output = new StringBuilder();
        for (Method method : annotatedMethods(target.getClass())) {
            int count = method.getAnnotation(Repeat.class).value();
            if (count < 0) {
                throw new IllegalArgumentException(method.getName()
                        + " — отрицательное количество вызовов.");
            }
            if (count == 0) {
                continue;
            }

            Object[] values = arguments.apply(method);
            method.setAccessible(true);
            output.append(method.getName()).append(" — вызовов: ").append(count).append('\n');
            for (int index = 0; index < count; index++) {
                output.append(method.invoke(target, values)).append('\n');
            }
            output.append('\n');
        }
        return output.toString().stripTrailing();
    }
}
