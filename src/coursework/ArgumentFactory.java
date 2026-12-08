package coursework;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

class ArgumentFactory {

  public static Object createArgument(Class<?> type)
          throws ReflectiveOperationException {

    return createArgument(type, new HashSet<>());
  }

  private static Object createArgument(
          Class<?> type,
          Set<Class<?>> creatingTypes
  ) throws ReflectiveOperationException {

    if (type == String.class) {
      return "Пример";
    }

    if (type == int.class || type == Integer.class) {
      return 10;
    }

    if (type == long.class || type == Long.class) {
      return 10L;
    }

    if (type == double.class || type == Double.class) {
      return 2.5;
    }

    if (type == float.class || type == Float.class) {
      return 2.5f;
    }

    if (type == boolean.class || type == Boolean.class) {
      return true;
    }

    if (type == char.class || type == Character.class) {
      return 'A';
    }

    if (type == byte.class || type == Byte.class) {
      return (byte) 1;
    }

    if (type == short.class || type == Short.class) {
      return (short) 2;
    }

    if (type.isArray()) {
      return Array.newInstance(type.getComponentType(), 0);
    }

    if (type.isEnum()) {
      Object[] constants = type.getEnumConstants();

      if (constants.length == 0) {
        throw new IllegalArgumentException(
                "Перечисление не содержит констант: "
                        + type.getName()
        );
      }

      return constants[0];
    }

    if (type.isInterface()
            || Modifier.isAbstract(type.getModifiers())) {
      throw new IllegalArgumentException(
              "Нельзя автоматически создать интерфейс "
                      + "или абстрактный класс: "
                      + type.getName()
      );
    }

    if (!creatingTypes.add(type)) {
      throw new IllegalArgumentException(
              "Циклическая зависимость при создании: "
                      + type.getName()
      );
    }

    try {
      Constructor<?>[] constructors =
              type.getDeclaredConstructors();

      Arrays.sort(
              constructors,
              Comparator.comparingInt(
                      (Constructor<?> constructor) ->
                              constructor.getParameterCount()
              )
      );

      ReflectiveOperationException failure =
              new ReflectiveOperationException(
                      "Не удалось создать объект типа: "
                              + type.getName()
              );

      for (Constructor<?> constructor : constructors) {
        try {
          Class<?>[] parameterTypes =
                  constructor.getParameterTypes();

          Object[] arguments =
                  new Object[parameterTypes.length];

          for (int i = 0; i < parameterTypes.length; i++) {
            arguments[i] = createArgument(
                    parameterTypes[i],
                    creatingTypes
            );
          }

          constructor.setAccessible(true);
          return constructor.newInstance(arguments);

        } catch (ReflectiveOperationException
                 | RuntimeException exception) {
          failure.addSuppressed(exception);
        }
      }

      throw failure;

    } finally {
      creatingTypes.remove(type);
    }
  }
}
