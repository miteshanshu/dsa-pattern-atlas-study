# Cumulative Sum Precomputation

[Repository root](../README.md) | [Prefix Sum & Difference Arrays](../11-prefix-sum-and-difference-arrays/README.md)

![Diagram: Cumulative Sum Precomputation pattern](../11-prefix-sum-and-difference-arrays/diagrams/prefix-sum-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sums are asked over parts of one array"] --> B
 B["Build cumulative cells with a leading 0"] --> C
 C["Range: pre[to] minus pre[from]"] --> D
 D["Cut: pre[i] against total minus pre[i]"] --> E
 E["Running total: start plus pre[i]"]
```

</details>

[Editable diagram](../11-prefix-sum-and-difference-arrays/diagrams/prefix-sum-pattern.mmd).

## When this pattern fits

Use it when the question asks for sums over many ranges of one array, or for the sum on each side of a cut, or for the lowest or highest running total. The lesson that applies is [1D Prefix Sum](../11-prefix-sum-and-difference-arrays/notes/01-1d-prefix-sum.md). If the questions are about the front part only and come in walk order, one running variable can replace the array.

## The rule

Let `pre[0] = 0` and `pre[i + 1] = pre[i] + a[i]`. The cell `pre[i]` is the sum of the first `i` values. The sum of `a[from..to-1]` is `pre[to] - pre[from]`. A cut before position `i` has left sum `pre[i]` and right sum `pre[n] - pre[i]`. The total after `i` steps from a start `s` is `s + pre[i]`. The [proof page](../11-prefix-sum-and-difference-arrays/explanations/prefix-sum-proof.md) gives the invariant and the [ledger](../11-prefix-sum-and-difference-arrays/worked-examples/prefix-sum-ledger.md) shows a full trace.

## Template implementation

This is the complete tested class, copied as written. It has no package line, so it can be dropped into a scratch folder and compiled alone.

```java
import java.util.Objects;

/** One-dimensional prefix sums: build once in O(n), then answer every window or cut by one subtraction. */
public final class PrefixSum {
    private PrefixSum() { }

    /** The prefix array and the extremes seen while building it. */
    public record Trace(long[] prefix, long minPrefix, long maxPrefix) {
        public Trace {
            Objects.requireNonNull(prefix, "prefix");
            prefix = prefix.clone();
        }

        @Override
        public long[] prefix() {
            return prefix.clone();
        }
    }

    /** pre[i] is the sum of the first i values, so pre[0] is 0 and pre has length n + 1. */
    public static long[] build(int[] a) {
        Objects.requireNonNull(a, "a");
        long[] pre = new long[a.length + 1];
        for (int i = 0; i < a.length; i++) pre[i + 1] = pre[i] + a[i];
        return pre;
    }

    /** Builds the prefix array and records the smallest and largest prefix over all lengths, including length 0. */
    public static Trace trace(int[] a) {
        long[] pre = build(a);
        long lo = 0, hi = 0;
        for (long p : pre) {
            lo = Math.min(lo, p);
            hi = Math.max(hi, p);
        }
        return new Trace(pre, lo, hi);
    }

    /** The sum of a[from..to-1], a half-open range, by one subtraction. */
    public static long rangeSum(long[] pre, int from, int to) {
        Objects.requireNonNull(pre, "pre");
        if (from < 0 || to < from || to >= pre.length) throw new IllegalArgumentException("bad range " + from + ".." + to);
        return pre[to] - pre[from];
    }

    /** The smallest start value, at least 1, so that start plus every running total stays at least 1. */
    public static int minStartValue(int[] nums) {
        long lo = trace(nums).minPrefix();
        return (int) Math.max(1, 1 - lo);
    }

    /** The number of cuts i, 0 <= i < n - 1, where the left sum is at least the right sum. */
    public static int waysToSplit(int[] nums) {
        if (nums.length < 2) throw new IllegalArgumentException("need two values");
        long[] pre = build(nums);
        long total = pre[nums.length];
        int count = 0;
        for (int i = 1; i < nums.length; i++) if (pre[i] >= total - pre[i]) count++;
        return count;
    }

    /** The largest sum of two non-overlapping subarrays of the two lengths, in either order. */
    public static int maxTwoNonOverlapping(int[] nums, int firstLen, int secondLen) {
        if (firstLen < 1 || secondLen < 1 || firstLen + secondLen > nums.length) throw new IllegalArgumentException("bad lengths");
        return Math.max(oneOrder(nums, firstLen, secondLen), oneOrder(nums, secondLen, firstLen));
    }

    /** The subarray of length a comes first, the one of length b after it. */
    private static int oneOrder(int[] nums, int a, int b) {
        long[] pre = build(nums);
        long bestFirst = 0, best = 0;
        for (int end = a + b; end <= nums.length; end++) {
            bestFirst = Math.max(bestFirst, pre[end - b] - pre[end - b - a]);
            best = Math.max(best, bestFirst + pre[end] - pre[end - b]);
        }
        return (int) best;
    }
}
```

## Limits

The array goes stale when a value changes, so the pattern needs values that stay fixed between questions. The sums must be `long` when the total can pass the `int` range. The cut and range rules assume half-open ranges, and the code rejects a range outside the array. The method for two non-overlapping windows rejects negative values, because its best-so-far starts at 0. Difference arrays and two-dimensional sums belong to later rows of this chapter and are not in the class. The [comparison page](../11-prefix-sum-and-difference-arrays/comparisons/prefix-sum-versus-running-total.md) sets the array next to a running variable and to a loop per question.
