package lab04.src;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamUtils {

    //1. Среднее целых чисел
    public static double average(List<Integer> list) {
        return list.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    //2. Строки в верхний регистр с префиксом "new"
    public static List<String> upperCaseWithPrefix(List<String> list) {
        return list.stream()
                .map(s -> "new" + s.toUpperCase())
                .collect(Collectors.toList());
    }

    //3. Квадраты уникальных элементов
    public static List<Integer> squaresOfUnique(List<Integer> list) {
        return list.stream()
                //группировка и подсчет кол-во
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                //встречаются 1 раз
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                //возведение в квадрат
                .map(i -> i * i)
                .collect(Collectors.toList());
    }

    //4. Последний элемент или исключение
    public static <T> T getLast(Collection<T> collection) {
        return collection.stream()
                .reduce((first, second) -> second)
                .orElseThrow(() -> new NoSuchElementException("Коллекция пуста"));
    }

    //5. Сумма чётных чисел массива
    public static int sumOfEvens(int[] array) {
        return Arrays.stream(array)
                .filter(x -> x % 2 == 0)
                .sum();
    }

    //6. Преобразование строк в Map (первый символ - ключ, остальные - значение)
    //При повторе ключей сохраняется только первое значение
    public static Map<Character, String> stringsToMap(List<String> list) {
        return list.stream()
                .filter(s -> s != null && !s.isEmpty())
                .collect(Collectors.toMap(
                        s -> s.charAt(0),
                        s -> s.substring(1),
                        (existing, replacement) -> existing
                ));
    }
}