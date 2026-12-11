package lab3;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Translator {

    private record Token(int start, int end) {
    }

    private static final Pattern TOKEN = Pattern.compile("[\\p{L}\\p{N}]+(?:['’-][\\p{L}\\p{N}]+)*");

    private final DictionaryTree tree;

    public Translator(DictionaryTree tree) {
        this.tree = tree;
    }

    public String translate(String text) {
        List<Token> tokens = tokenize(text);
        if (tokens.isEmpty() || tree.maxDepth() == 0) {
            return text;
        }

        StringBuilder result = new StringBuilder(text.length());
        int cursor = 0;
        int i = 0;

        while (i < tokens.size()) {
            Token head = tokens.get(i);
            result.append(text, cursor, head.start());

            List<String> candidate = new ArrayList<>(tree.maxDepth());
            int scan = i;
            while (scan < tokens.size() && candidate.size() < tree.maxDepth()) {
                Token cur = tokens.get(scan);
                if (scan > i) {
                    Token prev = tokens.get(scan - 1);
                    if (!isBlank(text, prev.end(), cur.start())) {
                        break;
                    }
                }
                candidate.add(text.substring(cur.start(), cur.end()).toLowerCase(Locale.ROOT));
                scan++;
            }

            DictionaryTree.Match match = tree.findLongest(candidate);
            if (match == null) {
                result.append(text, head.start(), head.end());
                cursor = head.end();
                i++;
            } else {
                result.append(match.translation);
                cursor = tokens.get(i + match.wordsConsumed - 1).end();
                i += match.wordsConsumed;
            }
        }
        result.append(text, cursor, text.length());
        return result.toString();
    }

    private static boolean isBlank(String text, int from, int to) {
        for (int k = from; k < to; k++) {
            if (!Character.isWhitespace(text.charAt(k))) {
                return false;
            }
        }
        return true;
    }

    private static List<Token> tokenize(String text) {
        List<Token> list = new ArrayList<>();
        Matcher m = TOKEN.matcher(text);
        while (m.find()) {
            list.add(new Token(m.start(), m.end()));
        }
        return list;
    }
}