import java.util.ArrayList;
import java.util.List;

/** Template: recursion tree analysis. A rule says which sizes a call of size n calls and how much work the call does itself. The profile counts the calls of the whole recursion tree, its height and the work on each level, once by recursion and once level by level with a list of sizes. */
public final class RecurrenceTemplate {
    /** The most calls a profile may count, so a rule that grows cannot run for ever. */
    public static final long MAX_CALLS = 5_000_000L;

    private RecurrenceTemplate() { }

    /** The sizes of the calls that a call of size n makes. Each must be smaller than n and not negative. */
    public interface Rule {
        int[] children(int n);

        long work(int n);
    }

    /** Calls, height in levels below the root, total work and the work of each level from the root down. */
    public record Profile(long calls, int height, long work, List<Long> workPerLevel) { }

    private static void check(int n, Rule rule) {
        if (n < 0 || rule == null) throw new IllegalArgumentException("n must not be negative and the rule is required");
    }

    private static int[] kids(Rule rule, int n) {
        int[] c = rule.children(n);
        for (int x : c) if (x < 0 || x >= n) throw new IllegalArgumentException("a child size must be from 0 to n - 1");
        return c;
    }

    /** The profile by recursion: each call adds its work to its level and calls its children one level lower. */
    public static Profile profile(int n, Rule rule) {
        check(n, rule);
        List<Long> levels = new ArrayList<>();
        long[] calls = new long[1];
        int height = walk(n, 0, rule, levels, calls);
        long total = 0;
        for (long w : levels) total += w;
        return new Profile(calls[0], height, total, levels);
    }

    private static int walk(int n, int level, Rule rule, List<Long> levels, long[] calls) {
        if (++calls[0] > MAX_CALLS) throw new IllegalStateException("too many calls");
        if (levels.size() == level) levels.add(0L);
        levels.set(level, levels.get(level) + rule.work(n));
        int height = level;
        for (int c : kids(rule, n)) height = Math.max(height, walk(c, level + 1, rule, levels, calls));
        return height;
    }

    /** The same profile by levels: a list holds the sizes of one level, and the next list holds their children. */
    public static Profile profileByLevels(int n, Rule rule) {
        check(n, rule);
        List<Long> levels = new ArrayList<>();
        List<Integer> row = new ArrayList<>();
        row.add(n);
        long calls = 0;
        while (!row.isEmpty()) {
            long w = 0;
            List<Integer> next = new ArrayList<>();
            for (int size : row) {
                calls++;
                if (calls > MAX_CALLS) throw new IllegalStateException("too many calls");
                w += rule.work(size);
                for (int c : kids(rule, size)) next.add(c);
            }
            levels.add(w);
            row = next;
        }
        long total = 0;
        for (long w : levels) total += w;
        return new Profile(calls, levels.size() - 1, total, levels);
    }
}
