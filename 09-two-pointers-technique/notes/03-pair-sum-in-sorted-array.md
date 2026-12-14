# Pair Sum in Sorted Array

![Diagram: 03-pair-sum-in-sorted-array](../diagrams/03-pair-sum-in-sorted-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Sorted occurrence positions] --> B[Compare widened endpoint sum]
 B --> C{Strictly below target?}
 C -->|Yes| D[Add number of remaining partners]
 D --> E[Retire the left row]
 C -->|No| F[Retire the failing right column]
 E --> G[Repeat while left is before right]
 F --> G
```

</details>

[Editable source](../diagrams/03-pair-sum-in-sorted-array.mmd).

I start with what one answer means. Two equal values at different positions may form a pair. One position used twice may not. On sorted [-4, -1, -1, 0, 2, 2, 5], a target of 1 has five index pairs, even though there are only two value pairs. Finding one witness and counting all witnesses need different actions at equality.

[Chapter](../README.md) | [Repository](../../README.md) | [Mapped Left-Right Pointers](../patterns/sorted-pair-boundaries.md)

This is source row 09.03, mapped exactly to Left-Right Pointers. Read [opposite directions](01-opposite-direction-two-pointers.md), [array pair contracts](../../04-arrays/notes/15-pair-sum.md) and [hashing pair counts](../../08-hashing/notes/06-count-pairs-with-given-sum.md) first. This lesson specializes sorted candidate elimination into witness selection and monotone counting boundaries. It leaves the earlier implementations unchanged. Related later Three Sum, Four Sum and Pair Difference rows remain planned.

## The information sorted order gives me

For a fixed left position, sums increase or stay equal as its partner moves right. For a fixed right position, sums increase or stay equal as its partner moves rightward from the left. The legal candidate grid is triangular because i must be smaller than j. I do not need positive values. I need nondecreasing order and an addition/comparison that does not wrap.

Suppose the current endpoints have sum below target. Every partner still available to the left endpoint is at most the current right value. None can produce equality. Removing left loses no remaining solution. Above target, every remaining partner of the right endpoint is at least the current left value. Remove right. Equality returns a witness immediately. A smaller gap ensures termination, but a smaller gap alone would not prove that a move was safe.

The existing [OppositeEnds](../src/main/java/atlas/twopointers/OppositeEnds.java) implements the enumeration baseline and this endpoint walk. The new query class delegates its anyWitness method to that checked implementation rather than creating a competing copy. The earlier [convergence ledger](../worked-examples/convergence-ledger.md) explains its exact retirement trace.

## Public contracts before optimizations

Every method here accepts a nonnull nondecreasing int array, allows duplicate occurrences, and leaves it unchanged. The target or interval endpoints are long. Full adjacent-order validation happens before a result, including an early endpoint match, an impossible target or an empty sum interval. Null throws NullPointerException; descending input throws IllegalArgumentException. A reversed numeric interval also throws. Empty and singleton arrays have no legal pair.

Witnesses are immutable OppositeEnds.Pair records. anyWitness returns the first equality reached by its endpoint walk, or null if absent. firstWitnessByBinarySearch returns the smallest first index, then the smallest second index. These are different promises. countBelow returns all index pairs with sum strictly below target. countInRange counts the inclusive numeric interval and returns long. The [output comparison](../comparisons/sorted-pair-output-contracts.md) separates positions from values and counts.

## Baseline and repeated binary search

The baseline visits i from zero and j from i+1, comparing widened sums. Every legal pair appears exactly once. A failed search takes n(n-1)/2 comparisons, O(n^2) time. After complete order validation, even an immediate match costs O(n) overall. Auxiliary state is constant. The baseline chooses the lexicographically first index pair because that is its visit order.

Binary search can keep that same tie promise. Fix first and find the first partner whose widened sum is at least target in the suffix [first+1,n). If it equals target, return it. Otherwise this first has no partner. Repeat in increasing first order. During lower-bound search, positions below low are too small and positions at or above high cannot be a smaller valid boundary. Each comparison halves the range. The first successful outer index and its lowest partner reproduce the baseline's tie rule.

Compare the long sum directly. Computing target - values[first] can overflow when target is Long.MIN_VALUE or Long.MAX_VALUE, despite every value fitting int. No subtraction is required here. Worst time is O(n log n), auxiliary space O(1), including full O(n) validation. It can be preferable to the simpler linear witness scan only when this exact tie promise or a reusable suffix-boundary operation matters. Do not call it faster than the linear walk.

## Count a whole row at once

For strict below-target counting, test values[left]+values[right]. If it is below target, every partner left+1 through right qualifies with this left position. Add right-left and retire left. These are distinct unordered index pairs, so no division by two is needed. If the endpoint sum is not below target, no pair ending at right and starting at or after left can qualify. Retire right without adding.

The invariant is that the answer contains exactly the qualifying pairs from retired rows, while pairs wholly inside [left,right] are unresolved. Retiring a right column adds nothing because its remaining entries fail. Retiring a left row adds exactly its remaining entries and cannot overlap a previously charged row. At termination the interval has fewer than two positions, so nothing remains. Duplicates retain their multiplicity without separate duplicate-skipping loops.

Inclusive upper-bound counting changes only the accepted comparison to sum <= upper. An inclusive interval [lower,upper] is countAtMost(upper)-countBelow(lower). The second term removes exactly sums smaller than lower. This avoids lower-1, which would wrap at Long.MIN_VALUE. Both scans use the same validated array. With lower equal to upper, the difference counts exact sums. It does not return unique value pairs.

## Complete implementation

```java
package atlas.twopointers;

import java.util.Objects;

/** Queries over occurrence positions in a nondecreasing array; never mutates it. */
public final class SortedPairQueries {
    private SortedPairQueries() {}

    /** Reuses the checked endpoint walk; its first equality is any valid witness. */
    public static OppositeEnds.Pair anyWitness(int[] values, long target) {
        return OppositeEnds.sortedPair(values, target);
    }

    /** Smallest first index, then smallest second index. Null means no pair. */
    public static OppositeEnds.Pair firstWitnessByBinarySearch(int[] values, long target) {
        requireSorted(values);
        for (int first = 0; first + 1 < values.length; first++) {
            int low = first + 1, high = values.length;
            while (low < high) {
                int middle = low + (high - low) / 2;
                long sum = (long) values[first] + values[middle];
                if (sum < target) low = middle + 1;
                else high = middle;
            }
            if (low < values.length && (long) values[first] + values[low] == target)
                return new OppositeEnds.Pair(first, low);
        }
        return null;
    }

    /** Counts all index pairs i < j with mathematical sum strictly below target. */
    public static long countBelow(int[] values, long target) {
        requireSorted(values);
        return countBoundary(values, target, false);
    }

    /** Counts sums in the inclusive interval, without subtracting one from lower. */
    public static long countInRange(int[] values, long lower, long upper) {
        requireSorted(values);
        if (lower > upper) throw new IllegalArgumentException("reversed sum interval");
        return countBoundary(values, upper, true) - countBoundary(values, lower, false);
    }

    private static long countBoundary(int[] values, long target, boolean inclusive) {
        int left = 0, right = values.length - 1;
        long count = 0;
        while (left < right) {
            long sum = (long) values[left] + values[right];
            if (sum < target || (inclusive && sum == target)) {
                // Every partner from left+1 through right completes this row.
                count += right - left;
                left++;
            } else {
                right--;
            }
        }
        return count;
    }

    private static void requireSorted(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++)
            if (values[i] < values[i - 1])
                throw new IllegalArgumentException("array is not sorted");
    }
}
```

The full source is [SortedPairQueries.java](../src/main/java/atlas/twopointers/SortedPairQueries.java). It uses the same checked existing endpoint witness as the earlier lesson. There is no hidden sort or protective array copy in these already-sorted query methods.

## Trace and arithmetic

Follow the [boundary ledger](../worked-examples/sorted-pair-boundary-ledger.md). For [-4,-1,-1,0,2,2,5], target 1, strict accepted-row contributions are 5, 2, 1, with rejected columns contributing zero. The total is eight. Exact-target pairs are (-4,5) once and (-1,2) four times. Inclusive count at 1 is thirteen, so 13-8=5.

Two Integer.MIN_VALUE values sum to -4294967296, not zero. Two Integer.MAX_VALUE values sum to 4294967294, not minus two. The cast precedes addition. Any two int values fit in long, and comparing them to any long endpoint is safe. With n positions there are at most n(n-1)/2 pairs. Even the mathematical maximum int-sized array produces fewer than Long.MAX_VALUE pairs. A long accumulator is necessary: 200000 zeros contain 19999900000 index pairs. This is a numeric bound, not an allocation promise.

## Costs and failure conditions

Each boundary scan removes one endpoint per iteration, at most n-1 iterations. Validation plus one or two scans takes O(n) time and O(1) auxiliary space. The returned witness is constant size. Range counting always does both scans; an equality at the first probe does not make its full checked method constant time. The binary-search witness takes O(n log n) worst time and constant space. No method materializes all pairs.

Unsorted input invalidates the row/column comparison. Sorting a copy adds O(n log n) time and O(n) storage and changes index meanings. Counts survive a permutation of occurrences; original-index witnesses do not survive unless positions travel with values. Compare the earlier [HashMap pair-count approach](../../08-hashing/notes/06-count-pairs-with-given-sum.md) for unsorted arrivals. A contiguous subarray sum is a different object and cannot be counted by these arbitrary-pair rows.

## Practice, revision and interview checks

The [practice route](../problem-sets/sorted-pair-practice.md) contains current Easy 2824 strict counting, Medium 167 one-based sorted witness and Hard 1755 nearest cross-list sums after subset enumeration. Each has progressive hints and a separate original native solution. The Hard problem's exponential preparation remains part of its cost.

Explain why equality is rejected by a strict boundary. Explain why duplicate skipping would destroy index multiplicity. Show the difference between the endpoint witness and lexicographically first witness on [0,0,0]. Explain why two safe long sums do not make arbitrary long subtraction safe. Derive the inclusive interval formula without subtracting one. State what changes when input is unsorted or the output must preserve original positions. These are the checks I want before reusing a familiar loop.
