package lab3;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class TextFileReader {

    public String read(Path path) throws FileReadException {
        if (path == null) {
            throw new FileReadException("Путь к файлу текста не задан.");
        }
        if (!Files.exists(path)) {
            throw new FileReadException("Файл не существует: " + path.toAbsolutePath());
        }
        if (Files.isDirectory(path)) {
            throw new FileReadException("Ожидался файл, но указан каталог: " + path.toAbsolutePath());
        }
        if (!Files.isReadable(path)) {
            throw new FileReadException("Нет доступа к файлу: " + path.toAbsolutePath());
        }

        List<String> lines;
        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new FileReadException("Не удалось прочитать файл: " + path.toAbsolutePath(), e);
        }
        if (!lines.isEmpty() && !lines.get(0).isEmpty() && lines.get(0).charAt(0) == '\uFEFF') {
            lines.set(0, lines.get(0).substring(1));
        }

        StringBuilder text = new StringBuilder();
        for (int i = 0; i < lines.size(); i++) {
            if (i > 0) {
                text.append('\n');
            }
            text.append(lines.get(i));
        }
        return text.toString();
    }
}
