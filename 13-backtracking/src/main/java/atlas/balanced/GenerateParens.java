package atlas.balanced;

import java.util.ArrayList;
import java.util.List;

/**
 * Generate Parentheses: write every string of n opening and n closing brackets that never closes more
 * than it has opened. The walk carries two numbers, the brackets opened and the brackets closed, and a
 * choice is made only when those two numbers allow it, so no partial string is ever unbalanced.
 */
public final class GenerateParens {
    private GenerateParens() { }

    /** The strings and the counters of one walk for a number of pairs. */
    public static final class Result {
        private final List<String> strings;
        private final int calls;
        private final int placed;
        private final int refused;
        private final int depth;

        Result(List<String> strings, int calls, int placed, int refused, int depth) {
            this.strings = strings;
            this.calls = calls;
            this.placed = placed;
            this.refused = refused;
            this.depth = depth;
        }

        public List<String> strings() { return strings; }

        public int count() { return strings.size(); }

        public int calls() { return calls; }

        public int placed() { return placed; }

        public int refused() { return refused; }

        public int depth() { return depth; }
    }

    private static final class Counters {
        private int calls;
        private int placed;
        private int refused;
        private int depth;
    }

    public static Result walk(int pairs) {
        if (pairs < 0 || pairs > 8) {
            throw new IllegalArgumentException("pairs must be between zero and eight");
        }
        List<String> out = new ArrayList<>();
        Counters counters = new Counters();
        step(pairs, 0, 0, new StringBuilder(), out, counters);
        return new Result(out, counters.calls, counters.placed, counters.refused, counters.depth);
    }

    public static List<String> strings(int pairs) {
        return walk(pairs).strings();
    }

    public static int count(int pairs) {
        return walk(pairs).count();
    }

    private static void step(int pairs, int opened, int closed, StringBuilder current, List<String> out, Counters counters) {
        counters.calls++;
        counters.depth = Math.max(counters.depth, current.length());
        if (current.length() == 2 * pairs) {
            out.add(current.toString());
            return;
        }
        if (opened < pairs) {
            counters.placed++;
            current.append('(');
            step(pairs, opened + 1, closed, current, out, counters);
            current.setLength(current.length() - 1);
        } else {
            counters.refused++;
        }
        if (closed < opened) {
            counters.placed++;
            current.append(')');
            step(pairs, opened, closed + 1, current, out, counters);
            current.setLength(current.length() - 1);
        } else {
            counters.refused++;
        }
    }
}
