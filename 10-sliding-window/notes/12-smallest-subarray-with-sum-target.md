# Smallest Subarray With Sum >= Target

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Recognise a lower threshold

I need the fewest consecutive values whose total reaches a target. For [0, 2, 0, 3, 1, 0, 4] and target 4, [3, 1] works, but the final [4] is shorter. I cannot sort the values because the answer must refer to the original contiguous positions. I also cannot stop at the first sufficient range.

The exact mapped technique is Variable Window for Non-Negative Values. Read [variable-size windows](07-variable-size-sliding-window.md), [fixed sums](02-maximum-sum-of-size-k.md), [arrays](../../04-arrays/README.md) and [complexity](../../02-time-and-space-complexity/README.md). The earlier variable-window occurrence includes a shortest-sum contrast. This source occurrence separately develops its prefix boundaries, length-feasibility alternative, target-zero contract and detailed sufficient-start retirement. Earlier notes and code stay unchanged.

Nonnegative is the useful condition, not strictly positive. Appending zero preserves a sum; removing zero preserves it too. The proof needs nondecreasing totals, not strict movement. A negative value changes the direction argument. The [failure guide](../patterns/target-signed-failure.md) explains why the same loop can miss the only valid suffix.

## Start with all ranges

For each start, reset sum and extend every nonempty end. Keep the shortest sufficient range, breaking ties by smaller start. Every possible range is visited, so the result is correct. Updating a running sum costs constant time per pair. The baseline is Theta(n squared) time, not cubic, because it does not recompute every sum from scratch. The checked API first copies and validates the array, which adds O(n) memory even to this simple baseline.

A less wasteful [prefix method](../patterns/target-prefix-lower-bound.md) builds cumulative totals. For each start, binary search its first sufficient exclusive end. A different [width search](../patterns/target-length-feasibility.md) asks whether any range of a given length reaches the target. Both are O(n log(n+1)) worst-case time with this implementation. They answer different binary-search predicates and must not share arbitrary index bounds.

## Remove repeated searching

Keep sum for [left, right+1). Add the new right value. While that nonempty range has sum at least target, inspect it as a candidate and remove its left value. Do not remove before recording. Do not shrink only once. One large addition can make several consecutive starts sufficient.

A start is retired only after a sufficient range from it was recorded. Any later end with that same start makes a longer range. It cannot improve the minimum already considered. When the sum becomes insufficient, every later start ending here is a subset with no larger sum, so stopping the shrink is safe. The [frontier proof](../patterns/target-first-feasible-frontier.md) separates those two facts.

Each value enters once and leaves at most once. With constant-time sum updates, the scan is Theta(n). The entire checked call also validates and copies n values, so it remains Theta(n) even if a one-item answer appears immediately. Its snapshot takes O(n) space. The inner scan alone keeps O(1) live scalar state. It may create O(n) short-lived immutable candidate records while retaining only one final range.

## State the contract before running it

The [core](../src/main/java/atlas/window/MinimumTargetWindow.java) accepts a nonnull int array containing only values >= 0 and a long target >= 0. Every returned range is nonempty and half-open. Empty input returns Optional.empty, including target zero. A nonempty array and target zero return its first one-item range, not an empty range. Earliest start breaks equal minimum lengths. Missing answers are absent, not a fake [0, 0) range.

All inputs are copied and validated before convenient results. Negative values are rejected even if an earlier value already reaches the target. [Ownership and arithmetic](../patterns/target-contract-and-overflow.md) cover concurrent mutation limits, long totals and a Long.MAX_VALUE target. The prefix method compares differences rather than adding target to a prefix, which could overflow.

The exact standalone below compiles without repository imports. Four methods return the same Optional range. trace records a bounded prefix of sufficient candidates, counts all candidates and inspects the entire input regardless of its cap.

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

## Follow actual execution

Run `mvn -pl 10-sliding-window -am test` from the repository root with Java 17. Then run `java -cp 10-sliding-window/target/classes atlas.window.MinimumTargetWindowDemo`. The [ledger](../worked-examples/target-sum-ledger.md) follows all seven actual candidates and shows which improve the best. Target-zero and unreachable-long contrasts are explicit.

The [practice route](../problem-sets/target-sum-practice.md) gives increasing hints before original Medium 209 and 1658 solutions and a Hard 862 signed contrast. No unrelated Easy problem is added. These solutions do not complete later monotonic-deque or binary-search source rows. Earlier 209 and 862 implementations stay unchanged.

## Mistakes, revision and interview checks

Using sum > target misses exact hits. Using if instead of while leaves starts unexamined. Treating zeros as strict prefix growth breaks binary search reasoning. Reusing a longest-at-most answer update solves another objective. Sorting loses original contiguity. Calling the whole checked API O(1) space ignores its copied snapshot. A candidate cap does not cap running time.

Why can a retired start never improve later? Its already recorded end is earlier. Why can shrinking stop at the first insufficient sum? Nonnegative removals cannot increase it. Why is target zero special? Empty mathematical sums reach zero, but this API deliberately requires a nonempty answer and guards left <= right. Why is prefix difference safe while prefix+target is not? Actual int-array totals fit long, but arbitrary target may approach Long.MAX_VALUE.

For revision, derive both discard arguments, trace zeros, state the tie rule and distinguish shortest-at-least from longest-exact and signed-shortest. The [objective comparison](../comparisons/target-sum-objectives.md) gives concrete changes that require another answer rule or another data structure.

## Visual explanation

![Diagram: Smallest Subarray With Sum >= Target](../diagrams/12-smallest-subarray-with-sum-target.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original contiguous range, nonnegative values"] --> B
 B["Add next value to a long sum"] --> C
 C["While nonempty and sufficient, record candidate"] --> D
 D["Retire left start only after recording"] --> E
 E["Stop shrink when remaining sum is insufficient"] --> F
 F["Return shortest range, earliest equal start"]
```

</details>

[Diagram source](../diagrams/12-smallest-subarray-with-sum-target.mmd) | [Sliding Window](../README.md)
