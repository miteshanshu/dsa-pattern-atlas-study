package atlas.strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;

/** Lowercase ASCII words may be reused. Bounds limit work, not Java stack capacity. */
public final class StringSegmentation {
    private StringSegmentation() { }

    public record Split(boolean possible, List<String> words) {
        public Split { words = List.copyOf(words); }
    }

    private static void letters(String s) {
        Objects.requireNonNull(s, "string");
        for (int i = 0; i < s.length(); i++)
            if (s.charAt(i) < 'a' || s.charAt(i) > 'z')
                throw new IllegalArgumentException("expected lowercase ASCII");
    }

    private static List<String> validate(String s, List<String> dictionary) {
        letters(s);
        if (s.length() > 1000) throw new IllegalArgumentException("source exceeds 1000");
        Objects.requireNonNull(dictionary, "dictionary");
        if (dictionary.size() > 1000) throw new IllegalArgumentException("dictionary exceeds 1000");
        List<String> copy = new ArrayList<>(dictionary.size());
        for (String word : dictionary) {
            letters(word);
            if (word.isEmpty() || word.length() > 100)
                throw new IllegalArgumentException("word length must be 1..100");
            copy.add(word);
        }
        return copy;
    }

    /** Exponential reference search, additionally limited to 16 source characters. */
    public static boolean canBreakBrute(String s, List<String> dictionary) {
        List<String> words = validate(s, dictionary);
        if (s.length() > 16) throw new IllegalArgumentException("brute source exceeds 16");
        return search(s, 0, new ArrayList<>(new LinkedHashSet<>(words)));
    }

    private static boolean search(String s, int from, List<String> words) {
        if (from == s.length()) return true;
        for (String word : words)
            if (s.startsWith(word, from) && search(s, from + word.length(), words))
                return true;
        return false;
    }

    /** Prefix DP scans dictionary words without allocating candidate substrings. */
    public static boolean canBreakWords(String s, List<String> dictionary) {
        List<String> words = validate(s, dictionary);
        boolean[] reachable = new boolean[s.length() + 1];
        reachable[0] = true;
        for (int from = 0; from < s.length(); from++) {
            if (!reachable[from]) continue;
            for (String word : words)
                if (s.startsWith(word, from)) reachable[from + word.length()] = true;
        }
        return reachable[s.length()];
    }

    private static final class Node {
        private final Node[] next = new Node[26];
        private boolean terminal;
    }

    private static Node trie(List<String> words) {
        Node root = new Node();
        for (String word : words) {
            Node node = root;
            for (int i = 0; i < word.length(); i++) {
                int c = word.charAt(i) - 'a';
                if (node.next[c] == null) node.next[c] = new Node();
                node = node.next[c];
            }
            node.terminal = true;
        }
        return root;
    }

    private static int[] predecessors(String s, Node root) {
        int[] previous = new int[s.length() + 1];
        Arrays.fill(previous, -1);
        previous[0] = 0;
        for (int from = 0; from < s.length(); from++) {
            if (previous[from] < 0) continue;
            Node node = root;
            for (int to = from; to < s.length(); to++) {
                node = node.next[s.charAt(to) - 'a'];
                if (node == null) break;
                // A terminal can also have children. Keep looking after recording it.
                if (node.terminal && previous[to + 1] < 0) previous[to + 1] = from;
            }
        }
        return previous;
    }

    public static boolean canBreakTrie(String s, List<String> dictionary) {
        List<String> words = validate(s, dictionary);
        return predecessors(s, trie(words))[s.length()] >= 0;
    }

    /** Returns one valid split, not necessarily the fewest words or lexical first. */
    public static Split splitTrie(String s, List<String> dictionary) {
        List<String> words = validate(s, dictionary);
        int[] previous = predecessors(s, trie(words));
        if (previous[s.length()] < 0) return new Split(false, List.of());
        List<String> reversed = new ArrayList<>();
        for (int to = s.length(); to > 0; to = previous[to])
            reversed.add(s.substring(previous[to], to));
        List<String> result = new ArrayList<>(reversed.size());
        for (int i = reversed.size() - 1; i >= 0; i--) result.add(reversed.get(i));
        return new Split(true, result);
    }

    /** Suffix DP may skip a character at cost one, or consume a word at cost zero. */
    public static int minExtraChars(String s, List<String> dictionary) {
        List<String> words = validate(s, dictionary);
        Node root = trie(words);
        int[] best = new int[s.length() + 1];
        for (int from = s.length() - 1; from >= 0; from--) {
            best[from] = 1 + best[from + 1];
            Node node = root;
            for (int to = from; to < s.length(); to++) {
                node = node.next[s.charAt(to) - 'a'];
                if (node == null) break;
                if (node.terminal) best[from] = Math.min(best[from], best[to + 1]);
            }
        }
        return best[0];
    }
}
