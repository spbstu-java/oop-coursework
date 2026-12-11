package lab3;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DictionaryTree {
    public static final class Match {
        public final String translation;
        public final int wordsConsumed;

        Match(String translation, int wordsConsumed) {
            this.translation = translation;
            this.wordsConsumed = wordsConsumed;
        }
    }

    private final Node root = new Node();
    private int maxDepth;

    public void insert(String phrase, String translation) {
        String[] parts = phrase.split(" ");
        Node node = root;
        for (String word : parts) {
            node = node.children.computeIfAbsent(word, w -> new Node());
        }
        node.translation = translation;
        if (parts.length > maxDepth) {
            maxDepth = parts.length;
        }
    }

    public int maxDepth() {
        return maxDepth;
    }

    /*
     Спускаемся по дереву, пока есть совпадения; запоминаем последнюю
     вершину с переводом — это и будет самое длинное вхождение.
    */
    public Match findLongest(List<String> normalizedWords) {
        Node node = root;
        Match best = null;
        for (int i = 0; i < normalizedWords.size(); i++) {
            node = node.children.get(normalizedWords.get(i));
            if (node == null) {
                break;
            }
            if (node.translation != null) {
                best = new Match(node.translation, i + 1);
            }
        }
        return best;
    }

    private static final class Node {
        final Map<String, Node> children = new HashMap<>();
        String translation;
    }
}