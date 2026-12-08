package coursework;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// Ошибка формата содержимого словаря.
class InvalidFileFormatException extends Exception {
    public InvalidFileFormatException(String message) {
        super(message);
    }
}

// Ошибка открытия или чтения файла.
class FileReadException extends Exception {
    public FileReadException(String message, Throwable cause) {
        super(message, cause);
    }
}

// Одна запись словаря.
class DictionaryEntry {
    private final String source;
    private final String translation;

    public DictionaryEntry(String source, String translation) {
        this.source = source;
        this.translation = translation;
    }

    public String getSource() {
        return source;
    }

    public String getTranslation() {
        return translation;
    }
}

// Чтение и проверка словаря.
class DictionaryLoader {

    public static List<DictionaryEntry> load(Path path)
            throws FileReadException, InvalidFileFormatException {

        List<DictionaryEntry> entries = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(
                path, StandardCharsets.UTF_8
        )) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                // Удаляем BOM, если редактор добавил его в начало файла.
                if (lineNumber == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }

                int separator = line.indexOf('|');

                // В строке должен находиться ровно один разделитель.
                if (separator == -1
                        || separator != line.lastIndexOf('|')) {
                    throw new InvalidFileFormatException(
                            "Строка " + lineNumber
                                    + ": ожидается формат "
                                    + "\"слово или выражение | перевод\"."
                    );
                }

                String source =
                        line.substring(0, separator).trim();

                String translation =
                        line.substring(separator + 1).trim();

                if (source.isEmpty() || translation.isEmpty()) {
                    throw new InvalidFileFormatException(
                            "Строка " + lineNumber
                                    + ": левая и правая части "
                                    + "не должны быть пустыми."
                    );
                }

                entries.add(new DictionaryEntry(source, translation));
            }

            if (entries.isEmpty()) {
                throw new InvalidFileFormatException(
                        "Словарь не должен быть пустым."
                );
            }

        } catch (IOException | SecurityException exception) {
            throw new FileReadException(
                    "Не удалось прочитать файл: "
                            + path.toAbsolutePath(),
                    exception
            );
        }

        return entries;
    }
}
