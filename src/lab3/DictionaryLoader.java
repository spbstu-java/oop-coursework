package lab3;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

public final class DictionaryLoader {
    private static final char SEPARATOR = '|';

    private DictionaryLoader() {
    }

    public static DictionaryTree load(Path source) throws InvalidFileFormatException, FileReadException {

        List<String> lines;
        try {
            lines = Files.readAllLines(source, StandardCharsets.UTF_8);
        } catch (IOException | SecurityException e) {
            throw new FileReadException("Не удалось прочитать словарь: " + source, e);
        }

        DictionaryTree tree = new DictionaryTree();
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            int lineNo = i + 1;

            if (line.isBlank()) {
                continue;
            }

            if (line.indexOf(SEPARATOR) < 0 || line.indexOf(SEPARATOR) != line.lastIndexOf(SEPARATOR)) {
                throw new InvalidFileFormatException("Строка " + lineNo + ": нужен ровно один разделитель '|'");
            }

            int sep = line.indexOf(SEPARATOR);
            String left = line.substring(0, sep).trim();
            String right = line.substring(sep + 1).trim();

            if (left.isEmpty() || right.isEmpty()) {
                throw new InvalidFileFormatException("Строка " + lineNo + ": обе части выражения обязательны");
            }

            String key = left.replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
            tree.insert(key, right);
        }
        return tree;
    }
}