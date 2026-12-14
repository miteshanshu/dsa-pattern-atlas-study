# Variable-size windows need a reason to forget starts

[Chapter](../README.md) | [Repository](../../README.md)

A fixed window has a known width. A variable window does not. I choose its left boundary from a constraint, so I need to prove why a start removed today cannot be needed tomorrow. Two moving pointers are an implementation detail. Safe removal is the pattern.

Suppose costs are [2, 0, 3, 1, 0, 4] and the budget is 4. After reading the 3, the sum from index 0 is 5. Every extension of that start still costs at least 5 because costs are nonnegative. Discarding start 0 is safe for an at-most-budget objective. By the end, [1, 5) has cost 4 and length 4. For a different question, shortest cost at least 4, the last element alone is best. The same input and sum summary need different answer timing.

## Prerequisites

Read [fixed-size windows](01-fixed-size-sliding-window.md), [arrays](../../04-arrays/README.md), [two pointers](../../09-two-pointers-technique/README.md) and [time and space analysis](../../02-time-and-space-complexity/README.md). I need indexing, half-open intervals, loops and long arithmetic before changing the boundary rule. Prefix sums and deque dominance are introduced in the signed contrast, not assumed for the basic cost window.

## Recognize the pattern before the loop

The answer must refer to original contiguous positions. Sorting the values changes that problem. A summary must support both insertion and removal at a known cost. Most importantly, the objective needs a monotone boundary argument. For a longest window with an upper budget, removing elements preserves validity and extending an already invalid start cannot repair it. For a shortest window with a lower target, extending a valid range preserves sufficiency. Once a start reaches its first sufficient end, later ends cannot improve its length.

These are two sufficient proof structures, not a claim that every linear algorithm must use one of these exact loops. A signed-prefix deque is also linear but does not maintain one valid cost window. Read the [direction comparison](../comparisons/variable-window-direction-and-signed.md) before transferring the code.

## Build a baseline first

Enumerate each start, extend its end one position at a time and maintain that start's sum. This visits every nonempty interval in O(n squared) time with O(1) live scalar state. Recomputing each interval sum from scratch would instead take O(n cubed). The three quadratic methods below deliberately do not break early. They make a simple full inventory against which the optimized outputs can be checked.

For longest, keep a feasible maximum length, breaking equal lengths by earliest start. For shortest, keep a sufficient minimum nonempty length with the same tie rule. For count, add one for each feasible nonempty pair of boundaries. Counting all intervals is not the same as counting maximal ranges.

## Compress the candidate starts

For longest at most budget, add the right cost, remove from the left while over budget, then record. The [upper-bound proof](../patterns/cost-upper-bound-frontier.md) shows the retained left is the earliest feasible start for that end, including the empty repair state. Equality is valid. Leading zeros must remain because they increase length without increasing cost.

For shortest at least target, add the right cost, then record and remove while sufficient. The [lower-bound proof](../patterns/cost-lower-bound-retirement.md) explains why every removed start is finished forever. Do not record only after shrinking: that settled window is below target. A positive target makes the empty range insufficient, so the loop cannot remove beyond the current end.

For count at most budget, the earliest valid start identifies every valid start at that end. Add right - left + 1, not one. The [count proof](../patterns/cost-counting-wedge.md) handles zeros, duplicate values and empty repair states separately.

## Complete Java 17 implementation

The [cost and ownership contract](../patterns/variable-cost-contract.md) fixes nonnegative int costs, long bounds, original half-open positions, absent results and whole-input validation. This class imports everything it uses. The [standalone CostWindows class](../native/variable-cost-template/CostWindows.java) has no repository dependency.

```java
package atlas.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Nonnegative integer costs. Intervals use original half-open boundaries. */
public final class VariableCostWindow {
    private VariableCostWindow() { }

    public record Range(int start, int end, long sum) {
        public Range {
            if (start < 0 || end < start || sum < 0 || (start == end && sum != 0)) {
                throw new IllegalArgumentException("invalid range shape");
            }
        }
        public int length() { return end - start; }
    }

    /** One settled upper-budget window, after all required removals. */
    public record Step(int right, int left, long sum, int removed, Range best) {
        public Step {
            Objects.requireNonNull(best, "best");
            if (right < 0 || left < 0 || left > right + 1 || sum < 0
                    || removed < 0 || removed > left || best.end() > right + 1) {
                throw new IllegalArgumentException("invalid step shape");
            }
            if (left == right + 1 && sum != 0) {
                throw new IllegalArgumentException("empty window has zero sum");
            }
        }
    }

    private static void validate(int[] costs) {
        Objects.requireNonNull(costs, "costs");
        for (int cost : costs) {
            if (cost < 0) throw new IllegalArgumentException("nonnegative costs required");
        }
    }

    private static void requireTarget(long target) {
        if (target <= 0) throw new IllegalArgumentException("positive target required");
    }

    private static Range longer(Range best, int start, int end, long sum) {
        int length = end - start;
        if (length > best.length() || (length == best.length() && start < best.start())) {
            return new Range(start, end, sum);
        }
        return best;
    }

    private static Range shorter(Range best, int start, int end, long sum) {
        int length = end - start;
        if (best == null || length < best.length()
                || (length == best.length() && start < best.start())) {
            return new Range(start, end, sum);
        }
        return best;
    }

    public static Range longestAtMost(int[] costs, long budget) {
        validate(costs);
        Range best = new Range(0, 0, 0);
        if (budget < 0) return best;
        int left = 0;
        long sum = 0;
        for (int right = 0; right < costs.length; right++) {
            sum += costs[right];
            while (sum > budget) sum -= costs[left++];
            best = longer(best, left, right + 1, sum);
        }
        return best;
    }

    public static Optional<Range> shortestAtLeast(int[] costs, long target) {
        validate(costs);
        requireTarget(target);
        Range best = null;
        int left = 0;
        long sum = 0;
        for (int right = 0; right < costs.length; right++) {
            sum += costs[right];
            while (sum >= target) {
                best = shorter(best, left, right + 1, sum);
                sum -= costs[left++];
            }
        }
        return Optional.ofNullable(best);
    }

    public static long countAtMost(int[] costs, long budget) {
        validate(costs);
        if (budget < 0) return 0;
        int left = 0;
        long sum = 0, count = 0;
        for (int right = 0; right < costs.length; right++) {
            sum += costs[right];
            while (sum > budget) sum -= costs[left++];
            count += right - left + 1L;
        }
        return count;
    }

    public static Range quadraticLongest(int[] costs, long budget) {
        validate(costs);
        Range best = new Range(0, 0, 0);
        for (int start = 0; start < costs.length; start++) {
            long sum = 0;
            for (int end = start; end < costs.length; end++) {
                sum += costs[end];
                if (sum <= budget) best = longer(best, start, end + 1, sum);
            }
        }
        return best;
    }

    public static Optional<Range> quadraticShortest(int[] costs, long target) {
        validate(costs);
        requireTarget(target);
        Range best = null;
        for (int start = 0; start < costs.length; start++) {
            long sum = 0;
            for (int end = start; end < costs.length; end++) {
                sum += costs[end];
                if (sum >= target) best = shorter(best, start, end + 1, sum);
            }
        }
        return Optional.ofNullable(best);
    }

    public static long quadraticCount(int[] costs, long budget) {
        validate(costs);
        long count = 0;
        for (int start = 0; start < costs.length; start++) {
            long sum = 0;
            for (int end = start; end < costs.length; end++) {
                sum += costs[end];
                if (sum <= budget) count++;
            }
        }
        return count;
    }

    /** Scans the complete array, retaining at most maxSteps settled frames. */
    public static List<Step> traceLongest(int[] costs, long budget, int maxSteps) {
        validate(costs);
        if (budget < 0) throw new IllegalArgumentException("trace needs nonnegative budget");
        if (maxSteps < 0) throw new IllegalArgumentException("negative frame limit");
        List<Step> out = new ArrayList<>();
        Range best = new Range(0, 0, 0);
        int left = 0;
        long sum = 0;
        for (int right = 0; right < costs.length; right++) {
            sum += costs[right];
            int before = left;
            while (sum > budget) sum -= costs[left++];
            best = longer(best, left, right + 1, sum);
            if (out.size() < maxSteps) out.add(new Step(right, left, sum, left - before, best));
        }
        return List.copyOf(out);
    }
}
```

## Run it and read the state

Run `mvn -pl 10-sliding-window -am test` from the repository root with Java 17, then `java -cp 10-sliding-window/target/classes atlas.window.VariableCostWindowDemo`. The [complete ledger](../worked-examples/variable-cost-window-ledger.md) follows actual output. The trace reports settled upper-budget windows, not every transient removal and not shortest candidates. Limiting retained frames does not stop validation or scanning.

## Costs and edge cases

Each optimized scan inserts n costs and removes at most n. All summary operations are O(1), so validation plus scanning is Theta(n). One right step can remove many items, but the same item cannot be removed twice. Quadratic baselines remain Theta(n squared) on nonempty input. Nulls and negative values are rejected before shortcuts. Empty longest is [0, 0), empty shortest is absent, and empty count is zero. A negative upper budget has no nonempty feasible range. The trace rejects a negative budget because it promises valid settled states.

The maximum int-array nonnegative sum is less than 2 to the power 62. The maximum number of nonempty intervals is n(n+1)/2, less than 2 to the power 61 for any Java int length. Both fit long. The code never computes budget plus one or target plus a prefix, avoiding overflow at Long.MAX_VALUE. It compares actual accumulated sums directly.

Longest and shortest keep O(1) live scan state and return one immutable record or Optional. They may allocate O(n) short-lived candidate records over the complete scan; immutable does not mean allocation-free. A trace with q = min(n, maxSteps) retains O(q) records and result snapshots plus O(q) references, with O(n) total transient candidates. This is separate from the caller's O(n) input. No range contents are copied.

## Mistakes and next choices

Do not sort, shrink upper-budget equality, use one removal while claiming complete restoration, or treat a negative value as harmless just because the current example still passes. On [4, -2, 1] with budget 3, dropping 4 early loses a valid length-three range. On [1, -1, 3] with target 3, stopping shortest shrink after removing 1 misses [3]. A complete proof must cover discarded starts, not merely show that a current sum is correct.

The [practice route](../problem-sets/variable-window-practice.md) starts with increasing hints before separate Medium 209 and 1004 solutions and Hard 862 contrast. No unrelated Easy problem is added. Later distinct, minimum-cover and minimum-sum source occurrences remain unfinished until their own treatment. Prior fixed-window teaching remains unchanged.

For revision, state the direction of validity, when the answer is measured, why each discarded start is finished, how zeros affect ties and counting, and why O(n) pointer movement only gives O(n) time when each update is constant cost.

## Visual explanation

![Diagram: Variable-size windows need a reason to forget starts](../diagrams/07-variable-size-sliding-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Contiguous original range; width unknown"] --> B["State the cost domain and objective"]
 B --> C["Upper budget: shrink while invalid, then record"]
 C --> D["Lower target: record while valid, then shrink"]
 D --> E["These are alternatives, not consecutive phases"]
 E --> F["Prove discarded starts cannot help later"]
 F --> G["Count total moves and each update cost"]
```

</details>

[Editable diagram source](../diagrams/07-variable-size-sliding-window.mmd).
