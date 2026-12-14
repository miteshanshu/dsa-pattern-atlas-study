# Find the minimum without sorting again

[Searching chapter](../README.md) · [Repository](../../README.md)

The array `[4,5,6,7,0,1,2]` is not sorted from left to right, but its order is not arbitrary. It came from a strictly increasing array after a circular shift. The minimum is where the two increasing runs meet. I do not need to sort the values again or search for a target that I do not know. I need to keep the part that can still contain this minimum.

The exact source row is Find Minimum in Rotated Array. Its mapped technique is [Pivot-Based Binary Search](../../patterns/pivot-based-minimum-search.md). This is a separate lesson from [target search in a rotated array](09-search-in-rotated-sorted-array.md). Finding the minimum can prepare repeated target searches, but the answer and invariant are different.

![Diagram: Find the minimum without sorting again](../diagrams/10-find-minimum-in-rotated-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Rotated values: 4 5 6 7 0 1 2"] --> N1
 N1["Keep a minimum in indices 0 to 6"] --> N2
 N2["Mid 3 value 7 exceeds right value 2"] --> N3
 N3["Discard through mid; keep 4 to 6"] --> N4
 N4["Mid 5 value 1: keep 4 to 5"] --> N5
 N5["Mid 4 value 0: keep 4 to 4"] --> N6
 N6["Return index 4; minimum value 0"]
```

</details>

## Recognise the structure before choosing the loop

A rotation preserves cyclic order. For distinct values there is one smallest value in this order, and its physical index separates the high run from the low run. An unrotated increasing array is also legal. Its minimum index is zero. A full-length rotation produces the same array, so the returned index gives a normalised right-rotation amount, not the number of shifts ever performed.

The clues are sorted-before-rotation, an unknown single cut and a request for the minimum. Random disorder, several cuts or a descending source order do not satisfy this contract. Merely seeing the word minimum is not enough for binary search. On arbitrary input the [linear baseline](../../comparisons/rotated-minimum-scan-and-boundary-search.md) remains correct while the fast core need not be.

Read [Binary Search](02-binary-search.md), the earlier [lower-bound lesson](05-lower-bound.md) and [rotated target search](09-search-in-rotated-sorted-array.md). Java arrays, inclusive ranges and safe midpoint arithmetic are the prerequisites. The first-true alternative uses the same boundary-search idea as lower bound without searching for a target value.

## State the answer contract

`RotatedMinimum.distinctIndex` assumes a rotation of strictly increasing int values. It returns the unique physical minimum index. For empty input it returns `-1`. `distinctValue` returns an `OptionalInt`, so an empty array is distinct from a valid minimum of `-1` or `Integer.MIN_VALUE`. Null throws before any element is read. All int values are legal in the generic library.

The duplicate-aware methods assume a rotation of nondecreasing values. They return a minimum occurrence, not necessarily the first physical occurrence or the actual sorted split. In `[1,1,1,2,1]`, the duplicate loop returns index 0. The strict drop is at index 4. Both hold the minimum value, but splitting at index 0 does not produce a sorted traversal. This distinction matters before reusing an index for target search or undoing a rotation.

Every method leaves the input unchanged. Fast methods trust the structure rather than scanning to prove it. The checked methods do an additional linear certification. They reject invalid structure and duplicates in the distinct domain. Their total cost is linear even though their inner search is logarithmic. Concurrent mutation is outside the contract.

## Establish a baseline

Walk every value and keep the index of the smallest one seen. Updating only on a strict smaller value returns the first physical minimum. This takes linear time, constant extra space and works on any array. It is a useful independent oracle because it does not use the rotation property. Sorting a copy would cost more and is unnecessary when the only answer needed is a minimum.

The optimisation removes candidates without reading them all. The reason is the remaining order, not a faster way to compare integers. [The worked trace](../../worked-examples/rotated-minimum-candidate-interval.md) follows both useful comparisons and the duplicate ambiguity.

## Keep a closed interval containing an answer

Start with `low=0`, `high=n-1`. While `low < high`, compute `mid=low+(high-low)/2`. This ensures `low <= mid < high`. Compare `values[mid]` with `values[high]`, using the current right endpoint.

If the middle value is greater, there is a wrap after mid. Every candidate through mid belongs to the higher part. Set `low=mid+1`. If the middle value is smaller, the minimum may be mid itself or an earlier value. Set `high=mid`, not `mid-1`. For distinct input equality cannot occur while mid and high differ.

For duplicates a third case is necessary. If the middle and right values are equal, the smaller value can lie on either side. Remove only high. If high held a minimum, mid holds an equal minimum and remains in range. The invariant is that at least one minimum occurrence survives, not that one particular occurrence survives.

For example, `[1,0,1,1,1]` and `[1,1,1,0,1]` have the same initial middle and right values. One needs the left side and the other needs the right side. Equality alone cannot justify dropping half.

## Why the result is correct

Initially the full nonempty array contains a minimum. A greater middle/right comparison excludes the higher run through mid. A smaller comparison keeps mid with everything earlier that could beat it. The equal duplicate case retains a copy of the removed endpoint's value. Thus each move preserves at least one global minimum inside the closed interval.

Each move also shortens the interval. The floor midpoint is strictly below high. Keeping mid therefore reduces high, and moving low to mid+1 increases low. Equality reduces high by one. The interval never becomes empty. At termination low equals high, so the surviving position must hold a minimum. Distinct input makes that position the unique split as well.

## Full compiled implementation

The [library](../src/main/java/atlas/searching/RotatedMinimum.java) includes the scan, fast unique and duplicate loops, an immutable trace, fixed-last boundary search and checked wrappers. Instrumentation is optional and changes allocation cost. The judge copies are shorter because the official problems guarantee nonempty valid input.

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;

/** Read-only minimum search. Fast methods assume the named sorted-rotation domain. */
public final class RotatedMinimum {
    private RotatedMinimum() { }

    public record Step(int low, int high, int mid, int middleValue, int rightValue,
                       String decision, int nextLow, int nextHigh) { }
    public record Trace(int index, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }

    /** First physical minimum on any array. Empty returns -1. */
    public static int linearIndex(int[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length == 0) return -1;
        int best = 0;
        for (int i = 1; i < values.length; i++) if (values[i] < values[best]) best = i;
        return best;
    }

    /** Unique minimum and sorted split for a rotation of strictly increasing values. */
    public static int distinctIndex(int[] values) { return search(values, false, null); }

    /** Any minimum occurrence. This index is NOT guaranteed to be a sorted split. */
    public static int duplicateIndex(int[] values) { return search(values, true, null); }

    public static OptionalInt distinctValue(int[] values) {
        int index = distinctIndex(values);
        return index < 0 ? OptionalInt.empty() : OptionalInt.of(values[index]);
    }

    public static OptionalInt duplicateValue(int[] values) {
        int index = duplicateIndex(values);
        return index < 0 ? OptionalInt.empty() : OptionalInt.of(values[index]);
    }

    public static Trace inspectDistinct(int[] values) { return inspect(values, false); }
    public static Trace inspectDuplicates(int[] values) { return inspect(values, true); }
    private static Trace inspect(int[] values, boolean duplicates) {
        List<Step> steps = new ArrayList<>();
        int index = search(values, duplicates, steps);
        return new Trace(index, steps);
    }

    private static int search(int[] values, boolean duplicates, List<Step> steps) {
        Objects.requireNonNull(values, "values");
        if (values.length == 0) return -1;
        int low = 0, high = values.length - 1;
        while (low < high) {
            int oldLow = low, oldHigh = high;
            int mid = low + (high - low) / 2;
            int middle = values[mid], right = values[high];
            String decision;
            if (middle > right) {
                low = mid + 1;
                decision = "minimum strictly right";
            } else if (middle < right || !duplicates) {
                high = mid;
                decision = "keep midpoint and left";
            } else {
                high--;
                decision = "equal copy survives at midpoint";
            }
            if (steps != null) steps.add(new Step(oldLow, oldHigh, mid, middle, right,
                    decision, low, high));
        }
        return low;
    }

    /** Distinct-only alternative: first true for values[i] <= original last value. */
    public static int fixedLastIndex(int[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length == 0) return -1;
        int low = 0, high = values.length - 1, last = values[high];
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (values[mid] <= last) high = mid;
            else low = mid + 1;
        }
        return low;
    }

    public static int checkedDistinctIndex(int[] values) {
        requireRotation(values, true);
        return distinctIndex(values);
    }
    public static int checkedDuplicateIndex(int[] values) {
        requireRotation(values, false);
        return duplicateIndex(values);
    }

    /** Linear certification is separate from the fast core's cost. */
    private static void requireRotation(int[] values, boolean strict) {
        Objects.requireNonNull(values, "values");
        if (values.length < 2) return;
        int drops = 0;
        for (int i = 0; i < values.length; i++) {
            int next = i == values.length - 1 ? 0 : i + 1;
            if (strict && values[i] == values[next]) throw new IllegalArgumentException("duplicate edge");
            if (values[i] > values[next] && ++drops > 1)
                throw new IllegalArgumentException("not a sorted rotation");
        }
    }
}
```

## Dry run and cost

On `[4,5,6,7,0,1,2]`, range `[0,6]` gives mid 3. Since 7 is greater than 2, keep `[4,6]`. Mid 5 holds 1, less than 2, so keep `[4,5]`. Mid 4 holds 0, less than 1, so keep `[4,4]`. Return index 4, value 0. The value was never compared with a target.

The distinct interval is at most about half as large after each step, giving `O(log n)` time and `O(1)` auxiliary space. The loop runs zero times on a singleton. This implementation does not add an early sorted-range shortcut, so an increasing array still follows the halving loop. Duplicate ties can remove one position at a time, giving `O(n)` worst-case time. An all-equal array of length n takes n-1 loop iterations. Do not call the average logarithmic without a distribution on inputs.

A trace stores one record per iteration and a copied immutable list. That is `O(log n)` retained space for the distinct trace and `O(n)` in the duplicate worst case. The fast non-trace methods store no such list. Checked validation scans circular adjacent pairs and is `O(n)` time with constant auxiliary space. Comparisons avoid subtracting extreme values.

## Common mistakes and boundaries

Empty input must be handled before reading the final value. A singleton already is the answer. Two elements test both branches cleanly. No rotation and a cut at either end are ordinary valid cases. Duplicates and equal minimum values across the physical ends require the duplicate contract. Invalid multi-drop arrays need a scan or rejection, not blind trust in binary search.

Using `high=mid-1` can discard the answer. Using `low=mid` can stop making progress on two elements. Using `low<=high` with this keep-mid update loops on a singleton interval. Replacing ordering with subtraction can overflow. Treating a minimum witness as the duplicate rotation seam can break a later binary search even when the minimum value itself is right.

## Practice, questions and revision

[Verified practice](../../problem-sets/rotated-minimum-practice.md) uses Medium 153 and Hard 154. Both have [original standalone Java solutions](../../solutions/rotated-minimum-153-and-154.md), separate from linear checked adapters. No online acceptance is claimed. There is no forced Easy problem because the exact official problems have these verified difficulties.

Why compare with the right endpoint? It distinguishes the two runs while keeping the unrotated case natural. Why keep mid? It may already be the minimum. What does equality prove? Only that a copy of the endpoint value survives. Why can checking the input destroy the logarithmic total? Certification reads a linear number of positions. Why is a duplicate minimum index not automatically a rotation count? Several occurrences can straddle the ends, and the surviving one need not be the strict drop.

I should be able to state the candidate invariant before writing the loop, trace both comparison branches, explain the duplicate counterexample, distinguish value from split and justify each cost from actual work. [The proof guide](../../explanations/rotated-minimum-witness-and-split.md) and [pattern guide](../../patterns/pivot-based-minimum-search.md) give the same reasoning in their own scopes. Later peak and infinite-array rows remain separate unfinished lessons.
