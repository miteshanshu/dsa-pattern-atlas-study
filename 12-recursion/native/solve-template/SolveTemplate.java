import java.util.ArrayList;
import java.util.List;

/** Template: the solve step. A small problem is answered directly. A larger one is split, every part is solved by the same method, and the answers are combined. A part that is not smaller than its parent is refused, so the recursion cannot run forever. */
public final class SolveTemplate {
    private SolveTemplate() { }

    /** What a problem has to say about itself. */
    public interface Problem<T, R> {
        int size(T p);

        boolean small(T p);

        R direct(T p);

        List<T> split(T p);

        R combine(T p, List<R> answers);
    }

    /** The answer, the number of calls and the deepest chain of calls, counted from 0 for the first call. */
    public record Run<R>(R answer, long calls, int depth) { }

    private static final long MAX_CALLS = 5_000_000L;
    private static final int MAX_DEPTH = 5_000;

    public static <T, R> Run<R> solve(T problem, Problem<T, R> rules) {
        if (problem == null || rules == null) throw new IllegalArgumentException("problem and rules are required");
        long[] calls = new long[1];
        int[] depth = new int[1];
        R answer = go(problem, rules, 0, calls, depth);
        return new Run<>(answer, calls[0], depth[0]);
    }

    private static <T, R> R go(T p, Problem<T, R> rules, int level, long[] calls, int[] depth) {
        if (++calls[0] > MAX_CALLS) throw new IllegalStateException("too many calls");
        if (level > MAX_DEPTH) throw new IllegalStateException("too deep");
        if (level > depth[0]) depth[0] = level;
        if (rules.small(p)) return rules.direct(p);
        List<T> parts = rules.split(p);
        if (parts == null || parts.size() < 2) throw new IllegalStateException("a split needs at least 2 parts");
        int size = rules.size(p);
        List<R> answers = new ArrayList<>();
        for (T part : parts) {
            if (rules.size(part) >= size) throw new IllegalStateException("a part is not smaller than its parent");
            answers.add(go(part, rules, level + 1, calls, depth));
        }
        return rules.combine(p, answers);
    }
}
