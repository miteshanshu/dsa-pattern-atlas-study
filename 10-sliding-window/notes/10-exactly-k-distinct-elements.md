# Exactly K counts a band of starts

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Central idea and recognition

For [1, 2, 1] and K 2, [1, 2, 1] qualifies but its last one-element suffix does not. I cannot count every suffix of an exactly-valid window. The exact PDF page 7 row 10.10 maps to At Most K Minus At Most K-1. The goal here is the number of nonempty contiguous ranges, not the longest range and not the number of different values globally.

Every range with at most K distinct values either has exactly K or has at most K-1. Those groups are disjoint. Count both cumulative groups over the same input, then subtract. Repeated value sequences at different positions are different ranges. Two copies of [1, 2] can therefore contribute twice.

## Why this transformation exists

[At-most frequency repair](09-longest-substring-with-at-most-k-distinct.md) gives a suffix of valid starts at each right endpoint. Exactly K gives a band between two boundaries. Subtracting the smaller suffix count isolates that band without enumerating every range. This saves expected quadratic work when the answer itself can be quadratic in n.

## Prerequisites and learning route

Read [hashing](../../08-hashing/README.md), [variable windows](07-variable-size-sliding-window.md) and [at-most budgets](09-longest-substring-with-at-most-k-distinct.md). Start with the [per-start baseline](../patterns/exact-distinct-baseline.md). Derive the [partition and two-pass proof](../patterns/exact-distinct-subtraction.md), then the [two-frontier proof](../patterns/exact-distinct-frontiers.md). Fix the [public contract](../patterns/exact-distinct-contract.md) before adapting a problem. The [root mapping guide](../../patterns/at-most-k-minus-at-most-k-minus-one.md) collects recognition, alternatives and the tested template.

## Step-by-step working

At right 3 of [1, 2, 1, 2, 3], K 2, at-most-two allows starts 0 through 3. At-most-one allows only start 3. Exactly-two starts are [0, 3), giving three ranges: [1, 2, 1, 2], [2, 1, 2] and [1, 2]. At right 4, at-most-two moves to start 3 and at-most-one to start 4. Only [2, 3] remains. Contributions 0, 1, 2, 3, 1 total seven. The [actual Java ledger](../worked-examples/exact-distinct-ledger.md) shows every boundary and cumulative count.

## Runnable Java

This is the complete [tested reusable class](../src/main/java/atlas/window/ExactDistinctWindow.java). The [standalone ExactDistinct](../native/exact-distinct-template/ExactDistinct.java) changes only package and class names. Counts return long. There is no assumption that values are positive or fit an array-indexed alphabet.

```java
package atlas.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Counts nonempty contiguous ranges, keeping distinct values separate from copies. */
public final class ExactDistinctWindow {
    private ExactDistinctWindow() { }

    /** Exactly-k starts at this right endpoint are [leftK, leftFewer). */
    public record Step(int right, int token, int leftK, int leftFewer,
                       int contribution, long total) {
        public Step {
            if (right < 0 || leftK < 0 || leftFewer < leftK || leftFewer > right + 1
                    || contribution != leftFewer - leftK || total < contribution)
                throw new IllegalArgumentException("Invalid settled step");
        }
    }

    private record Scan(long total, List<Step> steps) { }

    private static void check(int[] values, int k) {
        Objects.requireNonNull(values, "values");
        if (k < 0) throw new IllegalArgumentException("Negative distinct target");
    }

    /** Expected linear time with two independently repaired frequency maps. */
    public static long count(int[] values, int k) {
        check(values, k);
        return scan(values, k, 0).total;
    }

    /** The same partition identity, evaluated in two complete at-most passes. */
    public static long twoPass(int[] values, int k) {
        check(values, k);
        if (k == 0) return 0;
        return atMost(values, k) - atMost(values, k - 1);
    }

    public static long countAtMost(int[] values, int k) {
        check(values, k);
        return atMost(values, k);
    }

    /** Per-start frequency baseline; input values may include both int extremes. */
    public static long quadratic(int[] values, int k) {
        check(values, k);
        if (k == 0) return 0;
        long total = 0;
        for (int start = 0; start < values.length; start++) {
            Map<Integer,Integer> counts = new HashMap<>();
            for (int end = start; end < values.length; end++) {
                add(counts, values[end]);
                if (counts.size() > k) break;
                if (counts.size() == k) total++;
            }
        }
        return total;
    }

    /** Cap bounds retained events, not the scan. Caller must not mutate during copying. */
    public static List<Step> trace(int[] values, int k, int cap) {
        check(values, k);
        if (cap < 0) throw new IllegalArgumentException("Negative trace cap");
        return scan(values.clone(), k, cap).steps;
    }

    private static Scan scan(int[] values, int k, int cap) {
        List<Step> steps = new ArrayList<>();
        if (k == 0) {
            for (int right = 0; right < values.length; right++)
                if (steps.size() < cap)
                    steps.add(new Step(right, values[right], right + 1, right + 1, 0, 0));
            return new Scan(0, List.copyOf(steps));
        }
        Map<Integer,Integer> wide = new HashMap<>();
        Map<Integer,Integer> narrow = new HashMap<>();
        int leftK = 0, leftFewer = 0;
        long total = 0;
        for (int right = 0; right < values.length; right++) {
            add(wide, values[right]);
            add(narrow, values[right]);
            while (wide.size() > k) remove(wide, values[leftK++]);
            while (narrow.size() > k - 1) remove(narrow, values[leftFewer++]);
            int contribution = leftFewer - leftK;
            total += contribution;
            if (steps.size() < cap)
                steps.add(new Step(right, values[right], leftK, leftFewer, contribution, total));
        }
        return new Scan(total, List.copyOf(steps));
    }

    private static long atMost(int[] values, int k) {
        Map<Integer,Integer> counts = new HashMap<>();
        int left = 0;
        long total = 0;
        for (int right = 0; right < values.length; right++) {
            add(counts, values[right]);
            while (counts.size() > k) remove(counts, values[left++]);
            total += right - left + 1;
        }
        return total;
    }

    private static void add(Map<Integer,Integer> counts, int value) {
        counts.put(value, counts.getOrDefault(value, 0) + 1);
    }

    private static void remove(Map<Integer,Integer> counts, int value) {
        int remaining = counts.get(value) - 1;
        if (remaining == 0) counts.remove(value);
        else counts.put(value, remaining);
    }
}
```

## Correctness and cost

For a fixed right endpoint, the wide window's earliest valid start is leftK. Every later start remains at most K. The narrow window's earliest valid start is leftFewer, for at most K-1. The narrower condition cannot allow an earlier start, so leftFewer is at least leftK. Removing its suffix of starts from the wide suffix leaves exactly [leftK, leftFewer). Each range has one right endpoint, so summing these band widths counts every qualifying range once.

The baseline is expected O(n squared), with early breaks only when support exceeds K. Each optimized boundary moves at most n times. With well-dispersed hash operations, two passes and fused frontiers both take expected O(n), not different asymptotic time. Each map transiently holds at most min(n, K+1) keys for positive K. Two maps change the constant, not the order. The [contract](../patterns/exact-distinct-contract.md) separates map space from cloned input and retained trace events. Count magnitude alone does not make this an O(n squared)-time algorithm.

## Edge cases and common mistakes

Empty input contributes zero. K 0 contributes zero because ranges are nonempty. Negative K is rejected, not quietly treated as a different request. K larger than global support contributes zero. Equal values can create n(n+1)/2 valid ranges for K 1, so long is needed outside judge bounds. Erase zero-count keys. A set alone cannot tell whether expiry removes the last copy. Keep both maps independent. Do not use one left pointer for two thresholds.

The subtraction is between counts, not lengths, witnesses or maps. A signed sum has an integer cumulative-count identity too, but the same one-way repair need not compute either count correctly. The [comparison](../comparisons/exact-distinct-counting-choices.md) gives a counterexample and a direct redundant-prefix alternative.

## Practice, revision and interview questions

Use the [practice route](../problem-sets/exact-distinct-practice.md) before opening its hints and separate solutions. Explain why the final contribution is a difference of left indices rather than window lengths added together. Why does K 1 need a valid empty at-most-zero suffix? Why is count subtraction valid for signed sums while the usual sum window is not? Can an exactly-valid window lose validity when shortened? These questions test the proof, not memorized syntax.

Earlier 992 solutions remain unchanged. They do not replace this source occurrence. Practice on odd counts and binary sums does not complete later exact-sum source rows. No online verdict or personal solve history is claimed.

## Visual explanation

![Diagram: Exactly K counts a band of starts](../diagrams/10-exactly-k-distinct-elements.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["All starts ending at right"] --> B["At most K: suffix from leftK"]
 A --> C["At most K-1: suffix from leftFewer"]
 B --> D["Remove narrower suffix"]
 C --> D
 D --> E["Exactly K: starts in leftK to leftFewer exclusive"]
 E --> F["Add band width to long total"]
```

</details>
