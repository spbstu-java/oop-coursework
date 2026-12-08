package coursework;

import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Collectors;

class StreamTasks {

    // 1. Среднее значение списка целых чисел.
    // Для пустого списка выбрасывается исключение.
    public static double average(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElseThrow(() -> new NoSuchElementException(
                        "Нельзя вычислить среднее пустого списка"
                ));
    }

    // 2. Верхний регистр и префикс "new".
    // Например: "hello" -> "newHELLO".
    public static List<String> uppercaseWithPrefix(List<String> strings) {
        return strings.stream()
                .map(text -> "new" + text.toUpperCase(Locale.ROOT))
                .collect(Collectors.toList());
    }

    // 3. Квадраты элементов, встречающихся ровно один раз.
    // Сохраняется порядок их появления в исходном списке.
    public static List<Long> squaresOfUnique(List<Integer> numbers) {
        return numbers.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1L)
                .map(entry -> {
                    long number = entry.getKey();
                    return number * number;
                })
                .collect(Collectors.toList());
    }

    // 4. Последний элемент коллекции.
    // Для пустой коллекции выбрасывается исключение.
    public static <T> T lastElement(Collection<T> collection) {
        return collection.stream()
                .reduce((previous, current) -> current)
                .orElseThrow(() -> new NoSuchElementException(
                        "Коллекция пуста"
                ));
    }

    // 5. Сумма чётных чисел массива.
    // long позволяет избежать переполнения при сложении int.
    public static long sumOfEven(int[] numbers) {
        return Arrays.stream(numbers)
                .filter(number -> number % 2 == 0)
                .asLongStream()
                .sum();
    }

    // 6. Первый символ строки — ключ, оставшаяся часть — значение.
    // Пустые строки пропускаются.
    // Если ключ повторяется, сохраняется значение первой строки.
    public static Map<Character, String> stringsToMap(
            List<String> strings
    ) {
        return strings.stream()
                .filter(text -> !text.isEmpty())
                .collect(Collectors.toMap(
                        text -> text.charAt(0),
                        text -> text.substring(1),
                        (first, second) -> first,
                        LinkedHashMap::new
                ));
    }
}
