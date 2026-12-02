package coursework.lab2;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Consumer;

public final class RepeatInvoker {
    private RepeatInvoker() {
    }

    public static void invokeRepeatedly(Object target, Consumer<String> output) {
        ArgumentFactory factory = new ArgumentFactory();
        Method[] methods = target.getClass().getDeclaredMethods();
        Arrays.sort(methods, Comparator.comparing(Method::getName));

        for (Method method : methods) {
            Repeat repeat = method.getAnnotation(Repeat.class);
            int modifiers = method.getModifiers();
            if (repeat == null || !(Modifier.isProtected(modifiers) || Modifier.isPrivate(modifiers))) {
                continue;
            }

            try {
                if (!method.trySetAccessible()) {
                    throw new IllegalAccessException("Нет доступа к методу");
                }
                for (int call = 0; call < repeat.value(); call++) {
                    Object[] arguments = factory.createArguments(method.getParameterTypes());
                    method.invoke(target, arguments);
                }
            } catch (InvocationTargetException e) {
                output.accept(method.getName() + ": метод завершился с ошибкой: " + e.getCause());
            } catch (ReflectiveOperationException e) {
                output.accept(method.getName() + ": " + e.getMessage());
            }
        }
    }
}
