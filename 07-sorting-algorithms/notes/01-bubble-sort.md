# Read the direction of each adjacent exchange

[Sorting Algorithms](../README.md) | [Repository](../../README.md)

![Diagram: Read the direction of each adjacent exchange](../diagrams/01-bubble-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["4 1 3 2
Active bound 3"] --> B["Compare neighbors left to right
Swap only strict inversions"]
 B --> C["1 3 2 4
Last swap index 2"]
 C --> D["1 2 3 4
Next pass ends at 2"]
 D --> E["One no-swap comparison
Bound becomes zero"]
 E --> F["6 comparisons
4 swaps and 3 passes"]
```

</details>

[Editable diagram](../diagrams/01-bubble-sort.mmd) | [SVG](../diagrams/01-bubble-sort.svg)

I compare neighbors and repair a pair only when the left value is larger. That moves the larger value one place right. Continuing a left-to-right pass carries a maximum to the end of the active range. Repeating the pass settles the remaining values.

This source row maps two techniques. [Adjacent swapping](../../patterns/adjacent-exchange-repair.md) explains one repair. [Repeated passes](../../patterns/repeated-sorting-passes.md) explains why one pass is not enough, which suffix is final, and when I can stop. These are different parts of the reasoning.

## Recognition and prerequisites

Use this to learn stable local repairs, trace comparisons and swaps, or count adjacent exchanges needed to sort a small array. Every movement is between neighbors. That restriction matters when a problem charges for adjacent swaps. It is a poor reason to use bubble sort for a large ordinary sorting task.

Read [arrays](../../04-arrays/README.md), [loops](../../01-programming-fundamentals/README.md) and [cost analysis](../../02-time-and-space-complexity/README.md). The library accepts signed Java ints, changes the given array, and rejects null. Empty and singleton arrays need no passes. It compares values directly, never by subtraction, so integer extremes are safe.

## Start with fixed passes

The baseline makes n-1 left-to-right passes. The first compares n-1 pairs, the next n-2, and so on. After each pass, exclude one final maximum on the right. This avoids the settled suffix but does not stop when the array becomes sorted early.

The exact comparison count is (n-1)+(n-2)+...+1 = n(n-1)/2, even for sorted input. Compute the product in long when checking it. With fewer than two values the sum is zero. Auxiliary space is constant. Only strict inverted pairs swap, so swap count still depends on the input.

A different baseline repeats n full passes over n-1 pairs, making n(n-1) comparisons. The HackerRank statement below supplies that literal loop. Do not report its comparison count as the shrinking library baseline's count.

## Remove work only after proving it is settled

The adaptive implementation records the left index of the last swapped pair. If it is j, position j+1 and everything after it are final. The next active right endpoint is j. If nothing swaps, lastExchange remains zero and there is no next pass.

1. Set bound to n-1. Active positions are 0 through bound, inclusive.
2. While bound is positive, begin a pass with lastExchange equal to zero.
3. For j from zero while j < bound, compare values[j] with values[j+1].
4. Swap only for strict greater-than, and record j after that swap.
5. After the whole pass, set bound to lastExchange. Restart at the left.

bound is a position, not a number of values. Reading j+1 is safe because j < bound <= n-1. Saving j+1 would retain an unnecessary comparison. Shrinking before completing the pass would rely on a fact not yet proved.

## Why the boundary is valid

Before comparing j with j+1, position j holds a maximum of the original active prefix through j. The comparison puts a maximum of that prefix and the next value at j+1. At the end, the active maximum is at bound.

After the last swap at j, all comparisons farther right made no swap. Those values form a nondecreasing suffix starting at j+1. The value placed at j+1 was a maximum of the prefix through there, so every remaining prefix value is no larger. This suffix joins the previously settled suffix correctly. The next pass only needs positions 0 through j.

With no swap, every active adjacent pair was already ordered. Together with the suffix invariant, the whole array is ordered. Each pass reduces bound, so the algorithm terminates. Every exchange preserves the values and their occurrences.

## A real six-comparison run

For [4,1,3,2], start at bound 3. Pass 1 compares 4/1, 4/3 and 4/2. All swap, producing [1,3,2,4], with lastExchange 2. Pass 2 compares 1/3 without a swap, then 3/2 with a swap, producing [1,2,3,4], with lastExchange 1. Pass 3 compares 1/2 without a swap and ends.

That is six comparisons, four swaps and three passes. The third pass verifies what the second happened to produce. This implementation does not scan the entire array for sortedness after each swap. The [worked trace](../../worked-examples/bubble-last-exchange.md) includes every state and a larger skipped suffix.

## Complete original Java implementation

fixed, adaptive and stableItems use constant auxiliary state. trace is a separate teaching operation with retained snapshots, so its costs differ.

```java
package atlas.sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Adjacent exchanges and repeated passes. Ascending, in-place, strict ties. */
public final class AdjacentBubble {
    private AdjacentBubble() { }
    public record Stats(long comparisons, long swaps, int passes) { }
    public record Item(int key, String label) { }
    public record Step(int pass, int bound, int index, int leftBefore,
                       int rightBefore, boolean swapped, List<Integer> after) {
        public Step { after = List.copyOf(after); }
    }
    public record Trace(Stats stats, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }
    public static final int TRACE_LIMIT = 64;

    /** Fixed shrinking passes, even when already sorted. O(n^2) time, O(1) space. */
    public static Stats fixed(int[] values) {
        Objects.requireNonNull(values, "values");
        long comparisons = 0, swaps = 0;
        int passes = 0;
        for (int bound = values.length - 1; bound > 0; bound--) {
            passes++;
            for (int j = 0; j < bound; j++) {
                comparisons++;
                if (values[j] > values[j + 1]) {
                    exchange(values, j);
                    swaps++;
                }
            }
        }
        return new Stats(comparisons, swaps, passes);
    }

    /** Last-exchange boundary includes early exit. O(n^2) worst, O(n) sorted. */
    public static Stats adaptive(int[] values) {
        Objects.requireNonNull(values, "values");
        return run(values, null);
    }

    /** Educational snapshots, not the constant-space sorter. Rejects before writes. */
    public static Trace trace(int[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length > TRACE_LIMIT) throw new IllegalArgumentException("trace limit");
        List<Step> steps = new ArrayList<>();
        Stats stats = run(values, steps);
        return new Trace(stats, steps);
    }

    private static Stats run(int[] values, List<Step> steps) {
        long comparisons = 0, swaps = 0;
        int passes = 0, bound = values.length - 1;
        while (bound > 0) {
            passes++;
            int lastExchange = 0;
            for (int j = 0; j < bound; j++) {
                int left = values[j], right = values[j + 1];
                boolean swapped = left > right;
                comparisons++;
                if (swapped) {
                    exchange(values, j);
                    swaps++;
                    lastExchange = j;
                }
                if (steps != null) {
                    List<Integer> snapshot = new ArrayList<>(values.length);
                    for (int value : values) snapshot.add(value);
                    steps.add(new Step(passes, bound, j, left, right, swapped, snapshot));
                }
            }
            bound = lastExchange;
        }
        return new Stats(comparisons, swaps, passes);
    }

    /** Same strict exchange rule on identities. Null items rejected before mutation. */
    public static Stats stableItems(Item[] values) {
        Objects.requireNonNull(values, "values");
        for (Item value : values) Objects.requireNonNull(value, "item");
        long comparisons = 0, swaps = 0;
        int passes = 0, bound = values.length - 1;
        while (bound > 0) {
            passes++;
            int lastExchange = 0;
            for (int j = 0; j < bound; j++) {
                comparisons++;
                if (values[j].key() > values[j + 1].key()) {
                    Item value = values[j];
                    values[j] = values[j + 1];
                    values[j + 1] = value;
                    swaps++;
                    lastExchange = j;
                }
            }
            bound = lastExchange;
        }
        return new Stats(comparisons, swaps, passes);
    }

    private static void exchange(int[] values, int j) {
        int value = values[j];
        values[j] = values[j + 1];
        values[j + 1] = value;
    }
}
```

Run the root Maven build, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.AdjacentBubbleDemo`. The [tests](../src/test/java/atlas/sorting/AdjacentBubbleTest.java) check sorted values, identity order, comparisons, inversion-count swaps, invalid inputs and trace replay. The [demo](../src/main/java/atlas/sorting/AdjacentBubbleDemo.java) prints the six actual records.

## Stability and exact swap counts

Equal keys never swap under strict >. Since all movement is through neighbors, two equal identities could reverse their order only by crossing in an equal-key swap. That never happens. Primitive equal ints cannot show this, so stableItems sorts tagged object references and tests exact reference order against a stable independent oracle.

An inversion is a pair i < j with a[i] > a[j]. Swapping inverted neighbors removes exactly that pair's inversion. No third value lies between them, so no other pair changes relative order. Sorting ends with zero inversions. The swap count therefore equals the initial strict inversion count, also with duplicates.

## Cost and the direction trap

Fixed shrinking passes take Theta(n squared) time even for sorted input. Adaptive passes take Theta(n) time on sorted input with n>=2, making n-1 comparisons and zero swaps. Worst-case time is Theta(n squared). Reverse distinct input reaches n(n-1)/2 comparisons and swaps. Uniform random permutations also have quadratic expected work because their expected inversion count alone is n(n-1)/4.

Few inversions do not imply few comparisons. [2,3,4,5,6,1] moves 1 left once per pass, requiring 15 comparisons but only 5 swaps. [6,1,2,3,4,5] moves 6 all the way right on the first pass and finishes with 9 comparisons and 5 swaps. The [comparison guide](../../comparisons/bubble-work-and-swap-count.md) explains the difference from insertion sort.

The normal sorter uses O(1) auxiliary space. trace records each comparison with a copy of n values. For variable n, its worst retained data and copying work are O(n cubed). The library limits trace input to 64 before mutation. Snapshot lists are immutable and do not change with later input mutation. Do not give this debugger the sorter's constant-space label.

## Mistakes and alternatives

Using >= exchanges equal identities, breaks stability and adds work. One unchanged pair does not certify sortedness. A complete no-swap pass does. One pass cannot sort [3,2,1]. Counting mismatched positions is not counting inversions: [3,2,1] has two mismatches but three inversions.

For efficient general sorting, choose an appropriate merge sort, heap sort or library sort instead. For a swap count on large input, count inversions without simulating every swap. If the goal is grouping some values rather than globally sorting, the target changes and the sorted-order inversion answer may not fit.

## Practice, revision and questions

[Practice with hints](../../problem-sets/bubble-sort-practice.md) has complete Easy 1051 and HackerRank standalones. Medium 912 and Hard 1703 are verified explained limits/extensions, not full solutions claimed here.

Why does a maximum move right quickly while a minimum at the right moves left slowly? After a swap, the larger value is compared again at the next index. The smaller value is left behind until the next pass. Why strict >? It preserves equal-key identity order. Why is lastExchange the next bound? The position after it begins the final suffix. What does a no-swap pass certify? Every active adjacent pair is ordered, and the suffix was already final.

Derive the invariant, replay both directional examples and distinguish swaps, comparisons, passes and snapshot space before moving on. Source row 07.02 Selection Sort remains unfinished. Research sources record the references and their limits.
