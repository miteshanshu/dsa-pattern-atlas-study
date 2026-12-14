package atlas.palpart;

import java.util.ArrayList;
import java.util.List;

/**
 * Palindrome Partitioning: cut a text into pieces so that every piece reads the same forwards and
 * backwards. The walk takes the pieces in order, extending the current cut while the piece it would
 * add is a palindrome, and records a partition when the text runs out. A cut that is not a palindrome
 * is refused before it is taken, so no dead branch is entered and nothing has to be undone.
 */
public final class PalindromePart {
    private PalindromePart() { }

    /** The counters and the answers of one walk over the text. */
    public static final class Result {
        private final List<List<String>> partitions;
        private final int calls;
        private final int depth;
        private final int work;

        Result(List<List<String>> partitions, int calls, int depth, int work) {
            this.partitions = partitions;
            this.calls = calls;
            this.depth = depth;
            this.work = work;
        }

        public List<List<String>> partitions() { return partitions; }

        public int count() { return partitions.size(); }

        public int calls() { return calls; }

        public int depth() { return depth; }

        public int work() { return work; }

        public int minCuts() {
            int best = Integer.MAX_VALUE;
            for (List<String> partition : partitions) {
                best = Math.min(best, partition.size() - 1);
            }
            return best;
        }
    }

    private static final class Counters {
        private int calls;
        private int depth;
        private int work;
    }

    public static Result walk(String text) {
        check(text);
        List<List<String>> out = new ArrayList<>();
        Counters counters = new Counters();
        step(text, 0, new ArrayList<>(), out, counters);
        return new Result(out, counters.calls, counters.depth, counters.work);
    }

    public static List<List<String>> partitions(String text) {
        return walk(text).partitions();
    }

    public static int count(String text) {
        return walk(text).count();
    }

    public static int minCuts(String text) {
        return walk(text).minCuts();
    }

    private static void step(String text, int start, List<String> current, List<List<String>> out, Counters counters) {
        counters.calls++;
        counters.depth = Math.max(counters.depth, current.size());
        if (start == text.length()) {
            out.add(new ArrayList<>(current));
            return;
        }
        for (int end = start + 1; end <= text.length(); end++) {
            counters.work++;
            if (!isPalindrome(text, start, end)) {
                continue;
            }
            current.add(text.substring(start, end));
            step(text, end, current, out, counters);
            current.remove(current.size() - 1);
        }
    }

    public static boolean isPalindrome(String text) {
        check(text);
        return isPalindrome(text, 0, text.length());
    }

    private static boolean isPalindrome(String text, int start, int end) {
        int left = start;
        int right = end - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private static void check(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("text must not be empty");
        }
    }
}
