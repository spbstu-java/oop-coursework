package lab2;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;

public class AnnotatedMethodCaller {

    private final Set<Class<?>> constructing = new HashSet<Class<?>>();

    public void invokeAnnotated(Object target, Consumer<String> output) {
        if (target == null) {
            throw new IllegalArgumentException("Объект не задан");
        }
        if (output == null) {
            throw new IllegalArgumentException("Вывод не задан");
        }
        Method[] methods = target.getClass().getDeclaredMethods();
        Arrays.sort(methods, Comparator.comparing(Method::getName)
                .thenComparingInt(Method::getParameterCount));

        for (Method method : methods) {
            if (method.isSynthetic()) {
                continue;
            }
            Repeat repeat = method.getAnnotation(Repeat.class);
            if (repeat == null) {
                continue;
            }
            if (!isHidden(method)) {
                output.accept("Пропуск " + describe(method) + ": вызываются только protected и private");
                output.accept("");
                continue;
            }
            invokeRepeatedly(target, method, repeat.times(), output);
        }
    }

    private boolean isHidden(Method method) {
        int modifiers = method.getModifiers();
        return Modifier.isProtected(modifiers) || Modifier.isPrivate(modifiers);
    }

    private void invokeRepeatedly(Object target, Method method, int times, Consumer<String> output) {
        if (times < 0) {
            throw new IllegalArgumentException(
                    "Число повторов для " + method.getName() + " отрицательное: " + times);
        }
        method.setAccessible(true);
        output.accept(describe(method) + ", повторов: " + times);
        for (int attempt = 1; attempt <= times; attempt++) {
            Object[] args = arguments(method);
            Object result = call(target, method, args);
            output.accept("  " + attempt + ". аргументы " + Arrays.toString(args));
            output.accept("     результат: " + result);
        }
        output.accept("");
    }

    private Object call(Object target, Method method, Object[] args) {
        try {
            return method.invoke(target, args);
        } catch (InvocationTargetException exception) {
            Throwable cause = exception.getCause();
            if (cause instanceof RuntimeException) {
                throw (RuntimeException) cause;
            }
            throw new IllegalStateException("Метод " + method.getName() + " завершился с ошибкой", cause);
        } catch (IllegalAccessException exception) {
            throw new IllegalStateException("Нет доступа к методу " + method.getName(), exception);
        }
    }

    private Object[] arguments(Method method) {
        return arguments(method.getParameterTypes());
    }

    private Object[] arguments(Class<?>[] types) {
        Object[] args = new Object[types.length];
        for (int i = 0; i < types.length; i++) {
            args[i] = sample(types[i], i);
        }
        return args;
    }

    private Object sample(Class<?> type, int index) {
        if (type == boolean.class || type == Boolean.class) {
            return true;
        }
        if (type == byte.class || type == Byte.class) {
            return (byte) (1 + index);
        }
        if (type == short.class || type == Short.class) {
            return (short) (2 + index);
        }
        if (type == int.class || type == Integer.class) {
            return 8 + index * 6;
        }
        if (type == long.class || type == Long.class) {
            return 8L + index;
        }
        if (type == float.class || type == Float.class) {
            return 1.5f + index;
        }
        if (type == double.class || type == Double.class) {
            return 2.5 + index;
        }
        if (type == char.class || type == Character.class) {
            return (char) ('а' + index);
        }
        if (type == String.class) {
            return "образец-" + (index + 1);
        }
        if (type.isEnum()) {
            Object[] constants = type.getEnumConstants();
            if (constants.length == 0) {
                throw new IllegalArgumentException("В перечислении " + type.getSimpleName() + " нет констант");
            }
            return constants[index % constants.length];
        }
        if (type.isArray()) {
            Object array = Array.newInstance(type.getComponentType(), 1);
            Array.set(array, 0, sample(type.getComponentType(), index));
            return array;
        }
        return newInstance(type);
    }

    private Object newInstance(Class<?> type) {
        if (type.isInterface() || Modifier.isAbstract(type.getModifiers())) {
            throw new IllegalArgumentException("Нельзя создать экземпляр " + type.getSimpleName());
        }
        if (!constructing.add(type)) {
            throw new IllegalArgumentException(
                    "Конструктор " + type.getSimpleName() + " снова требует " + type.getSimpleName());
        }
        try {
            Constructor<?>[] constructors = type.getDeclaredConstructors();
            Arrays.sort(constructors, Comparator.comparingInt(Constructor::getParameterCount));
            Throwable failure = null;
            for (Constructor<?> constructor : constructors) {
                try {
                    constructor.setAccessible(true);
                    Object[] args = arguments(constructor.getParameterTypes());
                    return constructor.newInstance(args);
                } catch (ReflectiveOperationException | IllegalArgumentException exception) {
                    failure = exception;
                }
            }
            throw new IllegalArgumentException(
                    "Не удалось создать аргумент типа " + type.getSimpleName(),
                    failure);
        } finally {
            constructing.remove(type);
        }
    }

    private String describe(Method method) {
        StringBuilder text = new StringBuilder();
        int modifiers = method.getModifiers();
        if (Modifier.isPublic(modifiers)) {
            text.append("public");
        } else if (Modifier.isProtected(modifiers)) {
            text.append("protected");
        } else if (Modifier.isPrivate(modifiers)) {
            text.append("private");
        } else {
            text.append("package");
        }
        text.append(' ');
        text.append(method.getDeclaringClass().getSimpleName());
        text.append('.');
        text.append(method.getName());
        text.append('(');
        Class<?>[] types = method.getParameterTypes();
        for (int i = 0; i < types.length; i++) {
            if (i > 0) {
                text.append(", ");
            }
            text.append(types[i].getSimpleName());
        }
        text.append(')');
        return text.toString();
    }
}
