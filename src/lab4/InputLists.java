package lab4;

import java.util.ArrayList;
import java.util.List;

public final class InputLists {

    private InputLists() {
    }

    public static List<Integer> integers(String raw) {
        List<Integer> numbers = new ArrayList<Integer>();
        for (String part : tokens(raw)) {
            try {
                numbers.add(Integer.valueOf(part));
            } catch (NumberFormatException exception) {
                throw new IllegalArgumentException("Нужно целое число, получено «" + part + "»");
            }
        }
        return numbers;
    }

    public static int[] ints(String raw) {
        List<Integer> numbers = integers(raw);
        int[] values = new int[numbers.size()];
        for (int i = 0; i < numbers.size(); i++) {
            values[i] = numbers.get(i);
        }
        return values;
    }

    public static List<String> strings(String raw) {
        List<String> items = new ArrayList<String>();
        if (raw == null || raw.trim().isEmpty()) {
            return items;
        }
        String[] parts = raw.split("[,;\\n\\r]+");
        for (String part : parts) {
            String item = part.trim();
            if (!item.isEmpty()) {
                items.add(item);
            }
        }
        return items;
    }

    private static List<String> tokens(String raw) {
        List<String> items = new ArrayList<String>();
        if (raw == null || raw.trim().isEmpty()) {
            return items;
        }
        String[] parts = raw.trim().split("[,;\\s]+");
        for (String part : parts) {
            if (!part.isEmpty()) {
                items.add(part);
            }
        }
        return items;
    }
}
