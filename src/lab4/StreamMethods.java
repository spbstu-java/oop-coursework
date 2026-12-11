package lab4;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamMethods {

    public static double avg(List<Integer> values) {
        return values.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    public static List<String> decorateWithPrefix(List<String> source) {
        return source.stream()
                .map(item -> "new" + item.toUpperCase())
                .toList();
    }

    public static List<Integer> uniqueSquares(List<Integer> numbers) {
        Map<Integer, Long> frequencies = numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return numbers.stream()
                .filter(n -> frequencies.get(n) == 1L)
                .map(n -> n * n)
                .toList();
    }

    public static <T> T tail(Collection<T> items) {
        return items.stream()
                .reduce((previous, current) -> current)
                .orElseThrow(() -> new NoSuchElementException("Коллекция пуста"));
    }

    public static int sumOfEven(int[] array) {
        return IntStream.of(array)
                .filter(x -> x % 2 == 0)
                .reduce(0, Integer::sum);
    }

    public static Map<Character, String> splitByFirstChar(List<String> source) {
        return source.stream()
                .collect(Collectors.toMap(
                        s -> s.charAt(0),
                        s -> s.substring(1),
                        (first, second) -> first
                ));
    }
}