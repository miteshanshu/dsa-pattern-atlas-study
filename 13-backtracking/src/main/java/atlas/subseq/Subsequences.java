package atlas.subseq;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Generates every subsequence of a string by one decision per character: leave the character out, or take it.
 * The order of the characters is never changed, so every answer is a subsequence of the text.
 */
public final class Subsequences {
    /** The longest text this lesson builds answers for, because it keeps 2 to the n strings. */
    public static final int LIMIT = 16;

    /** The answers, the number of calls and the number of decisions on the longest path. */
    public record Result(List<String> subsequences, int calls, int depth) { }

    private Subsequences() { }

    /** Every subsequence of the text, including the empty string, in the order the decision tree gives. */
    public static Result all(String text) {
        if (text == null) {
            throw new IllegalArgumentException("text is required");
        }
        if (text.length() > LIMIT) {
            throw new IllegalArgumentException("text is longer than " + LIMIT);
        }
        List<String> out = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        int[] counter = new int[1];
        int depth = walk(text, 0, current, out, counter, 0);
        return new Result(out, counter[0], depth);
    }

    private static int walk(String text, int index, StringBuilder current, List<String> out, int[] counter, int depth) {
        counter[0]++;
        if (index == text.length()) {
            out.add(current.toString());
            return depth;
        }
        int best = walk(text, index + 1, current, out, counter, depth + 1);
        current.append(text.charAt(index));
        best = Math.max(best, walk(text, index + 1, current, out, counter, depth + 1));
        current.deleteCharAt(current.length() - 1);
        return best;
    }

    /** The distinct subsequences of the text without the empty string, built from the answers. */
    public static List<String> distinct(String text) {
        Set<String> seen = new LinkedHashSet<>();
        for (String one : all(text).subsequences()) {
            if (!one.isEmpty()) {
                seen.add(one);
            }
        }
        return new ArrayList<>(seen);
    }

    /**
     * The number of distinct non-empty subsequences, modulo 1000000007, without building any answer.
     * For each character the endings that this character can complete replace the endings of its last use.
     */
    public static int distinctCount(String text) {
        if (text == null) {
            throw new IllegalArgumentException("text is required");
        }
        final int mod = 1_000_000_007;
        long[] ending = new long[26];
        long total = 0;
        for (int i = 0; i < text.length(); i++) {
            int letter = text.charAt(i) - 'a';
            long previous = ending[letter];
            ending[letter] = (total + 1) % mod;
            total = ((total - previous + ending[letter]) % mod + mod) % mod;
        }
        return (int) total;
    }

    /** The number of calls the decision tree makes for a text of the given length. */
    public static int callsFormula(int length) {
        if (length < 0) {
            throw new IllegalArgumentException("length must not be negative");
        }
        return (1 << (length + 1)) - 1;
    }

    /** The decisions of a small text, one line per answer and one line per skipped character. */
    public static List<String> trace(String text) {
        if (text == null) {
            throw new IllegalArgumentException("text is required");
        }
        if (text.length() > LIMIT) {
            throw new IllegalArgumentException("text is longer than " + LIMIT);
        }
        List<String> lines = new ArrayList<>();
        traceWalk(text, 0, new StringBuilder(), lines);
        return lines;
    }

    private static void traceWalk(String text, int index, StringBuilder current, List<String> lines) {
        if (index == text.length()) {
            lines.add("answer " + current);
            return;
        }
        traceWalk(text, index + 1, current, lines);
        lines.add("skip " + text.charAt(index) + " at position " + index);
        current.append(text.charAt(index));
        traceWalk(text, index + 1, current, lines);
        current.deleteCharAt(current.length() - 1);
    }
}
