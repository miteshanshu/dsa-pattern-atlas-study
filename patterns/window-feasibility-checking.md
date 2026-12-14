# Window Feasibility Checking

[Repository root](../README.md) | [Sliding Window](../10-sliding-window/README.md)

![Diagram: Window Feasibility Checking pattern](../10-sliding-window/diagrams/window-feasibility-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Find a yes or no check for one size"] --> B
 B["Check: yes for every smaller size"] --> C
 C["Search the size with the upper middle"] --> D
 D["Scan answers each question"] --> E
 E["Keep the largest yes"]
```

</details>

[Editable diagram](../10-sliding-window/diagrams/window-feasibility-pattern.mmd).

## When this pattern fits

Use it when the question asks for the largest or smallest size, or the best value, and one size can be checked by a scan that answers yes or no. A budget, a limit on changes or a required minimum is present, and a smaller target is always easier to meet. The lesson that applies is [Sliding Window + Binary Search](../10-sliding-window/notes/20-sliding-window-plus-binary-search.md). It builds on [Variable Window for Non-Negative Values](variable-window-for-non-negative-values.md), the two-edge window of the earlier rows.

## The rule

Write the monotone rule in one sentence: if size `L` works, every smaller size works. Search the range from 0 to the upper limit with `lo = 0` as the safe start. Ask about `mid = lo + (hi - lo + 1) / 2`. On yes set `lo = mid`, on no set `hi = mid - 1`. The scan for one size uses prefix sums, or a greedy pass with a running count, when the unknown is a value. The [proof page](../10-sliding-window/explanations/window-feasibility-proof.md) gives the invariant and the [ledger](../10-sliding-window/worked-examples/window-feasibility-ledger.md) a full trace.

## Template implementation

This is the complete tested class, copied as written. It has no package line, so it can be dropped into a scratch folder and compiled alone.

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.IntPredicate;

/** Window feasibility checking: binary search over a window length or an answer, with a scan that answers one yes or no question. */
public final class WindowFeasibility {
    private WindowFeasibility() { }

    /** The longest window length found, and every length that was probed, in order. */
    public record Trace(int best, List<Integer> probes) {
        public Trace {
            probes = List.copyOf(probes);
            if (best < 0) throw new IllegalArgumentException("trace shape");
        }
    }

    /**
     * The largest value in [0, n] for which feasible is true. Value 0 is taken as feasible without a call.
     * The predicate must be monotone: if it holds for v it holds for every smaller value.
     */
    public static int largestFeasible(int n, IntPredicate feasible) {
        Objects.requireNonNull(feasible, "feasible");
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        int lo = 0, hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            if (feasible.test(mid)) lo = mid; else hi = mid - 1;
        }
        return lo;
    }

    private static long[] prefix(long[] cost) {
        long[] pre = new long[cost.length + 1];
        for (int i = 0; i < cost.length; i++) {
            if (cost[i] < 0) throw new IllegalArgumentException("costs must not be negative");
            pre[i + 1] = Math.addExact(pre[i], cost[i]);
        }
        return pre;
    }

    /** True when some window of exactly len costs at most budget. One scan over the prefix sums. */
    static boolean someWindowFits(long[] pre, int len, long budget) {
        for (int start = 0; start + len < pre.length; start++) {
            if (pre[start + len] - pre[start] <= budget) return true;
        }
        return false;
    }

    /** Longest window with total cost at most budget, found by binary search on the length, with the probes recorded. */
    public static Trace trace(long[] cost, long budget) {
        Objects.requireNonNull(cost, "cost");
        if (budget < 0) throw new IllegalArgumentException("budget must not be negative");
        long[] pre = prefix(cost);
        List<Integer> probes = new ArrayList<>();
        int best = largestFeasible(cost.length, len -> {
            probes.add(len);
            return someWindowFits(pre, len, budget);
        });
        return new Trace(best, probes);
    }

    public static int longestWithinBudget(long[] cost, long budget) {
        return trace(cost, budget).best();
    }

    /** The same answer with one pass of two moving edges, for comparison. */
    public static int longestWithinBudgetTwoPointers(long[] cost, long budget) {
        Objects.requireNonNull(cost, "cost");
        if (budget < 0) throw new IllegalArgumentException("budget must not be negative");
        prefix(cost);
        int best = 0, left = 0;
        long sum = 0;
        for (int right = 0; right < cost.length; right++) {
            sum += cost[right];
            while (sum > budget) sum -= cost[left++];
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
```

## Limits

The costs must not be negative, or the answer is not monotone and the search can skip the right length. The search costs O(n log n) for a scan of O(n), so a single pass with two moving edges is faster when the rule is a plain sum. The search needs a safe start, here length 0, and the test must be monotone, which the class cannot check. When the check needs a structure that cannot be rebuilt in one pass, the search is not the right tool. The [comparison page](../10-sliding-window/comparisons/window-feasibility-versus-two-pointers.md) sets it beside the two-edge pass.
