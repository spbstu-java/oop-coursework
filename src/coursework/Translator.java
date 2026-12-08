package coursework;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Перевод текста по загруженному словарю.
class Translator {
    private final List<DictionaryEntry> entries;

    public Translator(List<DictionaryEntry> entries) {
        this.entries = new ArrayList<>(entries);

        // Сначала проверяем самые длинные выражения.
        this.entries.sort(
                Comparator.comparingInt(
                        (DictionaryEntry entry) ->
                                entry.getSource().length()
                ).reversed()
        );
    }

    public String translate(String text) {
        StringBuilder result = new StringBuilder();
        int position = 0;

        while (position < text.length()) {
            DictionaryEntry match = findMatch(text, position);

            if (match != null) {
                result.append(match.getTranslation());

                // Пропускаем всё переведённое выражение.
                position += match.getSource().length();
            } else {
                // Неизвестный фрагмент оставляем без изменений.
                // Копируем целую Unicode-кодовую точку.
                int codePoint = text.codePointAt(position);
                result.appendCodePoint(codePoint);
                position += Character.charCount(codePoint);
            }
        }

        return result.toString();
    }

    private DictionaryEntry findMatch(String text, int position) {
        for (DictionaryEntry entry : entries) {
            String source = entry.getSource();
            int end = position + source.length();

            if (end > text.length()) {
                continue;
            }

            // true означает сравнение без учёта регистра.
            if (!text.regionMatches(
                    true, position, source, 0, source.length()
            )) {
                continue;
            }

            // Не переводим часть другого слова:
            // например, cat внутри catalog.
            boolean startsInsideWord =
                    position > 0
                            && isWordCharacter(
                            text.codePointBefore(position)
                    )
                            && isWordCharacter(
                            source.codePointAt(0)
                    );

            boolean endsInsideWord =
                    end < text.length()
                            && isWordCharacter(
                            source.codePointBefore(source.length())
                    )
                            && isWordCharacter(
                            text.codePointAt(end)
                    );

            if (!startsInsideWord && !endsInsideWord) {
                return entry;
            }
        }

        return null;
    }

    private boolean isWordCharacter(int codePoint) {
        int type = Character.getType(codePoint);

        return Character.isLetterOrDigit(codePoint)
                || codePoint == '_'
                || type == Character.NON_SPACING_MARK
                || type == Character.COMBINING_SPACING_MARK
                || type == Character.ENCLOSING_MARK;
    }
}
