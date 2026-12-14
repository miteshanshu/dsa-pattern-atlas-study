package atlas.strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Common prefixes over UTF-16 code units, without changing the caller's array. */
public final class CommonPrefixes {
    private CommonPrefixes() { }

    private static void validate(String[] words) {
        Objects.requireNonNull(words, "words");
        for (String word : words) Objects.requireNonNull(word, "word");
    }

    /** Scan one column at a time and stop at the first missing or unequal unit. */
    public static String vertical(String[] words) {
        validate(words);
        if (words.length == 0) return "";
        String first = words[0];
        for (int column = 0; column < first.length(); column++) {
            char expected = first.charAt(column);
            for (int row = 1; row < words.length; row++)
                if (column == words[row].length() || words[row].charAt(column) != expected)
                    return first.substring(0, column);
        }
        return first;
    }

    /** Keep only the prefix shared with every word processed so far. */
    public static String horizontal(String[] words) {
        validate(words);
        if (words.length == 0) return "";
        String first = words[0];
        int limit = first.length();
        for (int row = 1; row < words.length && limit != 0; row++) {
            limit = Math.min(limit, words[row].length());
            int common = 0;
            while (common < limit && first.charAt(common) == words[row].charAt(common)) common++;
            limit = common;
        }
        return first.substring(0, limit);
    }

    /** A sorted copy keeps caller order intact. Only the two extremes need comparison. */
    public static String sortedExtremes(String[] words) {
        validate(words);
        if (words.length == 0) return "";
        String[] ordered = words.clone();
        Arrays.sort(ordered);
        String first = ordered[0], last = ordered[ordered.length - 1];
        int common = 0, limit = Math.min(first.length(), last.length());
        while (common < limit && first.charAt(common) == last.charAt(common)) common++;
        return first.substring(0, common);
    }

    private static final class Node {
        final Map<Character, Node> children = new HashMap<>();
        boolean terminal;
    }

    /** Build a trie, then follow the one-child chain until a word ends or a branch appears. */
    public static String trie(String[] words) {
        validate(words);
        if (words.length == 0) return "";
        Node root = new Node();
        for (String word : words) {
            Node current = root;
            for (int i = 0; i < word.length(); i++)
                current = current.children.computeIfAbsent(word.charAt(i), unit -> new Node());
            current.terminal = true;
        }
        StringBuilder prefix = new StringBuilder();
        Node current = root;
        while (!current.terminal && current.children.size() == 1) {
            Map.Entry<Character, Node> edge = current.children.entrySet().iterator().next();
            prefix.append(edge.getKey().charValue());
            current = edge.getValue();
        }
        return prefix.toString();
    }
}
