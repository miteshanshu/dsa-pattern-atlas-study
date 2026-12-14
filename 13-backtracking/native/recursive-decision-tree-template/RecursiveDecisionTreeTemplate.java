import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Template: a recursive decision tree over the positions of a text.
 * Every position is decided once, either left out or taken, and the answers are kept at the leaves.
 */
public final class RecursiveDecisionTreeTemplate {
    /** The longest text the answer building accepts, because it keeps 2 to the n answers. */
    public static final int LIMIT = 16;

    private RecursiveDecisionTreeTemplate() { }

    /** Every subsequence of the text, including the empty string. */
    public static List<String> all(String text) {
        if (text == null || text.length() > LIMIT) {
            throw new IllegalArgumentException("text is required and at most " + LIMIT + " characters");
        }
        List<String> out = new ArrayList<>();
        walk(text, 0, new StringBuilder(), out);
        return out;
    }

    private static void walk(String text, int index, StringBuilder current, List<String> out) {
        if (index == text.length()) {
            out.add(current.toString());
            return;
        }
        walk(text, index + 1, current, out);
        current.append(text.charAt(index));
        walk(text, index + 1, current, out);
        current.deleteCharAt(current.length() - 1);
    }

    /** The distinct non-empty subsequences, built from the answers. */
    public static List<String> distinct(String text) {
        Set<String> seen = new LinkedHashSet<>();
        for (String one : all(text)) {
            if (!one.isEmpty()) {
                seen.add(one);
            }
        }
        return new ArrayList<>(seen);
    }

    /** The number of calls the tree makes for a text of the given length. */
    public static int callsFor(int length) {
        if (length < 0) {
            throw new IllegalArgumentException("length must not be negative");
        }
        return (1 << (length + 1)) - 1;
    }

    /** The number of distinct non-empty subsequences, modulo 1000000007, without building an answer. */
    public static int count(String text) {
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
}
