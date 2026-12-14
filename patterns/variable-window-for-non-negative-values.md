# Variable Window for Non-Negative Values

[Sliding Window](../10-sliding-window/README.md) | [Repository root](../README.md)

## Recognition starts with the objective

I need the shortest nonempty contiguous range whose sum reaches a lower target. The source occurrence is [Smallest Subarray With Sum >= Target](../10-sliding-window/notes/12-smallest-subarray-with-sum-target.md). Nonnegative values make the sum monotone under extension and removal. Contiguity alone does not justify a window. Check the sign restriction before choosing this template.

The target is a lower threshold. For a longest range under an upper budget, repair an invalid range before measuring. Here a sufficient range is already an answer, so record it before removing left. The [objective comparison](../10-sliding-window/comparisons/target-sum-objectives.md) separates those answer rules from keeping the longest exact middle in end removals.

## Derive the two safe decisions

Start with all nonempty pairs. For each start, extend every end while updating a running sum. This visits every answer in Theta(n squared) time. The checked implementation also copies and validates the whole input, using O(n) space. It is not cubic because each extension adds one value instead of recomputing the range sum.

For the direct scan, keep sum for [left, right+1). Add the new right value. While this range is nonempty and sufficient, record it and remove its left value. A retired start has already supplied its shortest useful end. Every later end from that same start is longer, so it cannot improve that candidate. This is an objective argument, not a claim that a sufficient range becomes invalid on extension.

When the current remainder is insufficient, every later start ending here removes more nonnegative values. None can repair the sum. Stop shrinking and wait for a new right value. This is a different argument based on the value domain. The [frontier proof](../10-sliding-window/patterns/target-first-feasible-frontier.md) combines the two decisions to show that no global optimum is missed.

For [0, 2, 0, 3, 1, 0, 4] and target 4, right index 3 creates sum 5. Record starts 0 and 1, removing 0 and then 2. The remaining sum 3 is insufficient. At right index 4, record starts 2 and 3, including the equal-length later tie that does not replace the earlier answer. At right index 6, record starts 4, 5 and 6. The last candidate [6, 7), sum 4, is the one-item optimum. The [actual Java ledger](../10-sliding-window/worked-examples/target-sum-ledger.md) traces all seven candidates and removals.

## Template implementation

This Java 17 class compiles without repository imports. It is the exact [standalone](../10-sliding-window/native/minimum-target-template/TargetWindow.java) derived from the tested core by package/class renaming. It includes the baseline, direct scan, two different binary-search alternatives and a bounded diagnostic trace.

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Shortest nonempty range whose nonnegative int sum reaches a nonnegative long target. */
public final class TargetWindow {
    private TargetWindow() { }

    /** Half-open coordinates and sum. Shape is checked, not provenance against a source. */
    public record Range(int start, int end, long sum) {
        public Range {
            if (start < 0 || end <= start || sum < 0) {
                throw new IllegalArgumentException("Need a nonempty nonnegative range");
            }
        }
        public int length() { return end - start; }
    }

    public record Candidate(int start, int end, long sum, boolean improves) { }

    public record Trace(Optional<Range> best, List<Candidate> candidates,
                        int inspected, int candidateCount) {
        public Trace {
            Objects.requireNonNull(best, "best");
            candidates = List.copyOf(Objects.requireNonNull(candidates, "candidates"));
            if (inspected < 0 || candidateCount < candidates.size() || candidateCount > inspected) {
                throw new IllegalArgumentException("Invalid trace shape");
            }
        }
        public boolean truncated() { return candidates.size() < candidateCount; }
    }

    private static int[] checked(int[] input, long target) {
        Objects.requireNonNull(input, "input");
        if (target < 0) throw new IllegalArgumentException("Negative target");
        int[] copy = input.clone();
        for (int value : copy) {
            if (value < 0) throw new IllegalArgumentException("Negative value");
        }
        return copy;
    }

    private static boolean improves(Range best, int start, int end) {
        return best == null || end - start < best.length()
                || (end - start == best.length() && start < best.start());
    }

    /** Includes validation and snapshot cost, then a linear two-pointer scan. */
    public static Optional<Range> shortest(int[] input, long target) {
        int[] a = checked(input, target);
        Range best = null;
        long sum = 0;
        int left = 0;
        for (int right = 0; right < a.length; right++) {
            sum += a[right];
            while (left <= right && sum >= target) {
                if (improves(best, left, right + 1)) best = new Range(left, right + 1, sum);
                sum -= a[left++];
            }
        }
        return Optional.ofNullable(best);
    }

    /** Visits every nonempty pair. No early break, even after reaching the target. */
    public static Optional<Range> quadratic(int[] input, long target) {
        int[] a = checked(input, target);
        Range best = null;
        for (int start = 0; start < a.length; start++) {
            long sum = 0;
            for (int end = start; end < a.length; end++) {
                sum += a[end];
                if (sum >= target && improves(best, start, end + 1)) {
                    best = new Range(start, end + 1, sum);
                }
            }
        }
        return Optional.ofNullable(best);
    }

    /** Nondecreasing prefixes permit lower-bound search, including repeated zero prefixes. */
    public static Optional<Range> prefixBinary(int[] input, long target) {
        int[] a = checked(input, target);
        long[] prefix = new long[a.length + 1];
        for (int i = 0; i < a.length; i++) prefix[i + 1] = prefix[i] + a[i];
        Range best = null;
        for (int start = 0; start < a.length; start++) {
            int lo = start + 1, hi = a.length;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                // Compare actual differences. prefix[start] + target could overflow.
                if (prefix[mid] - prefix[start] >= target) hi = mid;
                else lo = mid + 1;
            }
            long sum = prefix[lo] - prefix[start];
            if (sum >= target && improves(best, start, lo)) best = new Range(start, lo, sum);
        }
        return Optional.ofNullable(best);
    }

    private static Range firstOfLength(int[] a, long target, int width) {
        long sum = 0;
        for (int i = 0; i < width; i++) sum += a[i];
        if (sum >= target) return new Range(0, width, sum);
        for (int end = width; end < a.length; end++) {
            sum += a[end];
            sum -= a[end - width];
            if (sum >= target) return new Range(end - width + 1, end + 1, sum);
        }
        return null;
    }

    /** Binary searches width, using fixed-length sum feasibility. Not the direct window. */
    public static Optional<Range> lengthBinary(int[] input, long target) {
        int[] a = checked(input, target);
        if (a.length == 0 || firstOfLength(a, target, a.length) == null) return Optional.empty();
        int lo = 1, hi = a.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (firstOfLength(a, target, mid) != null) hi = mid;
            else lo = mid + 1;
        }
        return Optional.of(firstOfLength(a, target, lo));
    }

    /** Cap bounds stored candidates, not validation, scanning, or total candidate counting. */
    public static Trace trace(int[] input, long target, int cap) {
        if (cap < 0) throw new IllegalArgumentException("Negative cap");
        int[] a = checked(input, target);
        List<Candidate> out = new ArrayList<>();
        Range best = null;
        long sum = 0;
        int left = 0, count = 0;
        for (int right = 0; right < a.length; right++) {
            sum += a[right];
            while (left <= right && sum >= target) {
                boolean better = improves(best, left, right + 1);
                if (out.size() < cap) out.add(new Candidate(left, right + 1, sum, better));
                count++;
                if (better) best = new Range(left, right + 1, sum);
                sum -= a[left++];
            }
        }
        return new Trace(Optional.ofNullable(best), out, a.length, count);
    }
}
```

## Contract, ownership and cost

Input is a nonnull int array with no negative values. Target is a nonnegative long. Validation covers every copied value before a convenient answer is returned. The result is an immutable nonempty half-open range, with the earliest start breaking equal-length ties. Empty input is absent. Target zero on nonempty input returns the first one-item range, not an empty mathematical interval. An unreachable target returns Optional.empty.

All actual sums fit long because even the mathematical maximum int-array total is below 2^62. A target may still be Long.MAX_VALUE and unreachable. The prefix search compares actual differences, not prefix+target, because that addition can overflow. A shape-valid Range constructed by a caller does not prove that its sum came from a source. The copied snapshot does not promise an atomic view during concurrent caller mutation. Read the [contract guide](../10-sliding-window/patterns/target-contract-and-overflow.md) before changing these rules.

Each value enters once and leaves at most once, so direct scanning is Theta(n). The whole checked call remains Theta(n), including validation. Its copied input uses O(n) space even though the inner scan keeps O(1) scalar state. Trace retains at most min(n, cap) candidates beyond that snapshot but still scans the full input and counts every candidate. A small cap is not an early-stop budget.

## Alternatives and failure conditions

The [per-start prefix lower bound](../10-sliding-window/patterns/target-prefix-lower-bound.md) uses nondecreasing totals and starts its search after the start index. Repeated zero prefixes are allowed. The [length-feasibility search](../10-sliding-window/patterns/target-length-feasibility.md) instead asks whether any exact-width range reaches the threshold. Nonnegative extension makes feasible widths a suffix. Both cost O(n log(n+1)) here, but their predicates and index bounds are not interchangeable. The latter contrast does not complete the later source binary-search occurrence.

Negative values break the insufficient-remainder decision. On [1, -3, 4], target 4, the plain sufficient-only loop never reaches the target, even though [4] works. Signed prefix starts need the separate front-success and back-dominance proofs in the [signed failure guide](../10-sliding-window/patterns/target-signed-failure.md). A HashMap for exact prefix differences does not answer a minimum-length inequality by changing equality to a threshold.

Use while rather than if because one right addition can retire several starts. Use >= rather than > because exact sums count. Keep the nonempty guard for target zero. Do not sort because the answer uses original contiguous positions. Do not reuse longest-at-most measurement timing.

## Practice and revision

The [practice route](../10-sliding-window/problem-sets/target-sum-practice.md) has nine increasing hints before separate original Medium 209, Medium 1658 and Hard 862 solutions. The first practises positive threshold shrinking. The second reverses fewest end removals into longest retained exact sum. The last is a signed contrast, not completion of a later deque row. No unrelated Easy problem or online acceptance is claimed.

For interview revision, explain why a retired sufficient start cannot improve later, why an insufficient remainder blocks further starts here, why zeros do not break monotonicity and why target zero still returns a nonempty range. Then distinguish the prefix-index search from binary search over answer length. Run the Java demo and reproduce the seven candidates before relying on the loop from memory.

## Visual explanation

![Diagram: Nonnegative lower-target decision sequence](../10-sliding-window/diagrams/target-nonnegative-root-map.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need shortest contiguous range reaching a lower target"] --> B
 B["Verify every value is nonnegative"] --> C
 C["Add right value to the running sum"] --> D
 D["While sufficient and nonempty, record the range"] --> E
 E["Remove left only after recording its earliest useful end"] --> F
 F["First insufficient remainder blocks further removals here"] --> G
 G["Compare shortest length, then earliest start"]
```

</details>

[Diagram source](../10-sliding-window/diagrams/target-nonnegative-root-map.mmd) | [Source lesson](../10-sliding-window/notes/12-smallest-subarray-with-sum-target.md)
