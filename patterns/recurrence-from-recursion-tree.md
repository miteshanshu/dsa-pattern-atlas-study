# Recurrence Relations from the Recursion Tree

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Write the cost of a recursive call as a recurrence: the work of the call itself plus the costs of its children. Then draw the tree of calls, find the number of calls and the work on each level, and add the levels. It works because every call sits on exactly one level, so the total work is the sum of the level sums. This guide is the entry for the Recursion Tree Analysis lesson. The guide [Recursion Tree Analysis](recursion-tree-analysis.md) shows the sum over a balanced tree of values, and [Master Theorem](master-theorem.md) gives the rule for splits of the same size.

## Recognition clues, uses and preconditions

Choose this when a recursive method has a cost that is not clear from its code, when it splits the input, or when it makes more than one call. The preconditions are a base case that stops every chain, a size that goes down in each call, and a work for each call that depends only on the size, or a bound for it. When the work depends on the shape of the input, the answer is a bound, and the guide should say which shape it assumed.

## Implementation contract

The template holds a rule that gives the sizes of the children of a call and the work of the call, a method `profile(n, rule)` that runs the recursion and returns the calls, the height, the total work and the work of each level, and a method `profileByLevels(n, rule)` that gets the same answer with a queue. A child size outside 0 to n - 1, a negative n or a missing rule throws `IllegalArgumentException`, and a run of more than 5000000 calls throws `IllegalStateException`.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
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
```

## Cost and limits

The cost of the template is the number of calls, which it counts, so a rule that branches a lot stops at the limit. A count from one n is a fact about that n, and a bound for all n needs the argument of the levels. The height is also the stack depth, so a chain of 100000 calls would need a loop or a larger stack. A rule that reads something outside the size, for example a list that is changed, breaks the argument.

![Diagram: the pattern](../12-recursion/diagrams/recurrence-from-recursion-tree-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Write the recurrence"] --> B
 B["Draw the tree of calls"] --> C
 C["Work of each level"] --> D
 D["Add the levels"] --> E
 E["Check with a count"]
```

</details>

## Where it is used

The lesson [Recursion Tree Analysis](../12-recursion/notes/19-recursion-tree-analysis.md) walks the proof, the contract and the mistakes. Problems 101, 222 and 761 of the practice set use the pairs of mirror nodes, the spines of a complete tree and the nesting of a string as the levels. The label Recurrence Relations is also used by an earlier chapter, and this guide is the one that belongs to this row.
