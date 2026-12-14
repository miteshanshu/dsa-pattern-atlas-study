package atlas.ipparts;

import java.util.ArrayList;
import java.util.List;

/**
 * Restore IP Addresses: cut a text of digits into four pieces, each a number from zero to 255 written
 * without a leading zero, and place a dot between the pieces. The walk takes one piece at a time, tries
 * every length from one to three digits, refuses a piece that breaks the number rule before it is taken,
 * and refuses a whole branch when the digits left cannot fill the pieces left.
 */
public final class RestoreIp {
    private RestoreIp() { }

    /** The addresses and the counters of one walk over the text. */
    public static final class Result {
        private final List<String> addresses;
        private final int calls;
        private final int pieces;
        private final int refused;
        private final int pruned;
        private final int depth;

        Result(List<String> addresses, int calls, int pieces, int refused, int pruned, int depth) {
            this.addresses = addresses;
            this.calls = calls;
            this.pieces = pieces;
            this.refused = refused;
            this.pruned = pruned;
            this.depth = depth;
        }

        public List<String> addresses() { return addresses; }

        public int count() { return addresses.size(); }

        public int calls() { return calls; }

        public int pieces() { return pieces; }

        public int refused() { return refused; }

        public int pruned() { return pruned; }

        public int depth() { return depth; }
    }

    private static final class Counters {
        private int calls;
        private int pieces;
        private int refused;
        private int pruned;
        private int depth;
    }

    public static Result walk(String text) {
        check(text);
        if (text.length() < 4 || text.length() > 12) {
            throw new IllegalArgumentException("four pieces need four to twelve digits");
        }
        List<String> out = new ArrayList<>();
        Counters counters = new Counters();
        step(text, 0, new ArrayList<>(), out, counters);
        return new Result(out, counters.calls, counters.pieces, counters.refused, counters.pruned, counters.depth);
    }

    public static List<String> addresses(String text) {
        return walk(text).addresses();
    }

    public static int count(String text) {
        return walk(text).count();
    }

    private static void step(String text, int start, List<String> current, List<String> out, Counters counters) {
        counters.calls++;
        counters.depth = Math.max(counters.depth, current.size());
        if (current.size() == 4) {
            if (start == text.length()) {
                out.add(String.join(".", current));
            }
            return;
        }
        int left = text.length() - start;
        int slots = 4 - current.size();
        if (left < slots || left > slots * 3) {
            counters.pruned++;
            return;
        }
        int limit = Math.min(start + 3, text.length());
        for (int end = start + 1; end <= limit; end++) {
            counters.pieces++;
            if (!valid(text, start, end)) {
                counters.refused++;
                continue;
            }
            current.add(text.substring(start, end));
            step(text, end, current, out, counters);
            current.remove(current.size() - 1);
        }
    }

    /** A piece is valid when it is one digit, or has no leading zero and is at most 255. */
    public static boolean valid(String text, int start, int end) {
        int length = end - start;
        if (length > 1 && text.charAt(start) == '0') {
            return false;
        }
        if (length == 3) {
            char hundreds = text.charAt(start);
            char tens = text.charAt(start + 1);
            if (hundreds < '2') {
                return true;
            }
            if (hundreds > '2') {
                return false;
            }
            if (tens < '5') {
                return true;
            }
            if (tens > '5') {
                return false;
            }
            return text.charAt(start + 2) <= '5';
        }
        return true;
    }

    private static void check(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("text must not be empty");
        }
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) < '0' || text.charAt(i) > '9') {
                throw new IllegalArgumentException("text must be digits only");
            }
        }
    }
}
