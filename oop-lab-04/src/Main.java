import java.util.List;
import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 2, 3, 4);
        List<String> words = List.of("toast", "waffle", "burger");

        System.out.println("Числа: " + numbers);
        System.out.println("Среднее значение: " + StreamTasks.average(numbers));

        System.out.println("Строки: " + words);
        System.out.println("Верхний регистр с префиксом: "
                + StreamTasks.uppercaseWithPrefix(words));

        System.out.println("Квадраты чисел, встречающихся один раз: "
                + StreamTasks.squaresOfUnique(numbers));

        System.out.println("Последний элемент: " + StreamTasks.lastElement(words));
        try {
            StreamTasks.lastElement(List.of());
        } catch (NoSuchElementException e) {
            System.out.println("Пустая коллекция, это исключение");
        }

        System.out.println("Сумма чётных чисел: "
                + StreamTasks.sumEven(new int[]{1, 2, 3, 4, 5, 6}));
        System.out.println("Отутствуют четные числа: "
                + StreamTasks.sumEven(new int[]{1, 3, 5}));

        System.out.println("Map из строк: " + StreamTasks.stringsToMap(words));
    }
}
