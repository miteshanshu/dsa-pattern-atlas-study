# Skip the equal block, not the first greater value

[Searching](../README.md) · [Repository](../../README.md)

For `[1,3,3,3,8,12]` and target three, finding any three does not answer the question. I need the first value after every three. The answer is index four, containing eight. For target twelve, the result is six, the position just after the array. Six is a boundary, not an element to read.

The exact mapped technique is First Element Greater Than Target. Its predicate is `values[i] > target`. Equal values belong to the rejected side. That decision separates upper bound from lower bound.


![Diagram: Skip the equal block, not the first greater value](../diagrams/06-upper-bound.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted selected range"] --> B["Unknown elements are between low and high"]
 B --> C["If low equals high, return that boundary"]
 C --> D["Otherwise read middle inside the range"]
 D --> E["If value is greater: high becomes middle"]
 E --> F["Otherwise: low becomes middle plus one"]
 F --> G["Repeat with a strictly shorter interval"]
 G --> H["No qualifying value means the to sentinel"]
```

</details>

## Conditions and recognition

Read [Binary Search](02-binary-search.md), [Iterative Binary Search](03-iterative-binary-search.md), [Recursive Binary Search](04-recursive-binary-search.md) and [Lower Bound](05-lower-bound.md). The selected array range must be nondecreasing and unchanged during search. Random array access takes constant time.

The library accepts an int array, absolute bounds `from` and exclusive `to`, and a long target. It returns the first selected index whose value is greater, or `to` when none exists. An empty range returns `from`, which is also `to`. Null throws `NullPointerException`; invalid bounds throw `IndexOutOfBoundsException`. Search does not change input. A long threshold supports comparisons below or above the full int domain.

Look for first strictly larger, insertion after existing equals, count at most a threshold or the end of an equal run. Within `[from, to)`, `boundary-from` counts values at most target and `to-boundary` counts greater values. A predecessor is `boundary-1` only when boundary exceeds from. It is the last value at most target, not necessarily an occurrence of target.

## Start with a scan

Start at from and advance while the selected value is at most target. Stop at the first greater value or to. On sorted input, every skipped value is rejected and every later value qualifies. Worst-case time is O(m), extra space O(1), for selected length m. The scan stops immediately when the first value qualifies. On unsorted input, a scan can still find the first greater element, but its index no longer counts all values at most target.

Binary search avoids examining the whole rejected prefix. It does not establish sortedness. The checked method explicitly validates the selected range in linear time. Inversions outside that range are irrelevant.

## Derive the boundary invariant

Every selected index below low has value at most target. Every selected index at or above high has value greater than target. Unknown elements occupy `[low, high)`. Initially both decided regions are empty, so no sentinel has to be read.

Choose `middle=low+(high-low)/2`. If its value is greater, every later selected value is greater too. Set high to middle, retaining it as a possible first greater position. Otherwise middle is at most target, so every earlier value is too. Set low to middle plus one. Equality moves right, never returns early.

Both updates shrink the nonnegative interval. At low equal to high, the rejected prefix touches the accepted suffix. That position is the first greater index, including the all-rejected to sentinel. This proves soundness, minimality and termination. Setting low to middle instead can repeat a one-element interval forever.

## Java implementation

The [library](../src/main/java/atlas/searching/UpperBound.java) includes iterative and recursive search, a scanning baseline, checked order validation and an immutable diagnostic trace. It compares directly, never by searching target plus one. Int increment at `Integer.MAX_VALUE` and long increment at `Long.MAX_VALUE` would wrap. Direct greater-than comparisons handle both.

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** First value strictly greater than target in a nondecreasing selected range. */
public final class UpperBound {
    private UpperBound() { }
    public record Step(int low, int high, int middle, boolean greater) { }
    public record Trace(int index, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }
    /** Returns an absolute index in [from,to]; to means no qualifying value. */
    public static int iterative(int[] values, int from, int to, long target) {
        range(values, from, to);
        int low = from, high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] > target) high = middle;
            else low = middle + 1;
        }
        return low;
    }
    public static int recursive(int[] values, int from, int to, long target) {
        range(values, from, to);
        return recurse(values, from, to, target);
    }
    public static int linear(int[] values, int from, int to, long target) {
        range(values, from, to);
        int index = from;
        while (index < to && values[index] <= target) index++;
        return index;
    }
    /** Validation adds linear time. It does not sort or modify the caller's range. */
    public static int checked(int[] values, int from, int to, long target) {
        range(values, from, to);
        for (int i = from; i < to - 1; i++) {
            if (values[i] > values[i + 1])
                throw new IllegalArgumentException("range must be nondecreasing");
        }
        return iterative(values, from, to, target);
    }
    public static Trace inspect(int[] values, int from, int to, long target) {
        range(values, from, to);
        List<Step> steps = new ArrayList<>();
        int low = from, high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            boolean greater = values[middle] > target;
            steps.add(new Step(low, high, middle, greater));
            if (greater) high = middle;
            else low = middle + 1;
        }
        return new Trace(low, steps);
    }
    private static int recurse(int[] values, int low, int high, long target) {
        if (low == high) return low;
        int middle = low + (high - low) / 2;
        if (values[middle] > target) return recurse(values, low, middle, target);
        return recurse(values, middle + 1, high, target);
    }
    private static void range(int[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        Objects.checkFromToIndex(from, to, values.length);
    }
}
```

## Dry run

Start `[0,6)`, target three. Middle three contains three, so low becomes four. Now `[4,6)` has middle five containing twelve, so high becomes five. Finally `[4,5)` has middle four containing eight, so high becomes four. Return four.

Lower bound of three is one; upper bound is four. The equal interval `[1,4)` has length three. For absent target four, both boundaries are four and the equal interval is empty. For target twelve, probes at three and five reject equality and return six without reading it. The [worked trace](../../worked-examples/upper-bound-equal-block-and-sentinel.md) also uses a nonzero subrange.

## Complexity without hiding validation

For positive m, each comparison leaves at most floor(m/2) undecided elements. There are at most floor(log 2(m))+1 comparisons. Empty ranges make none. Iterative search takes O(1+log(m+1)) time including empty-call overhead and O(1) extra space. Recursive search uses O(1+log(m+1)) stack space. The checked method adds O(m) validation and takes O(m+1) total time.

The trace stores O(log(m+1)) steps, or zero for an empty range, and copies the list before returning. Sorting, input validation and nonconstant-time access in another data structure are not hidden inside a logarithmic search claim.

## When to choose something else

For one query on unsorted input, scan may be simpler. Sorting costs time and changes positions. Many queries may justify a sorted private copy; original indices require separate tracking. A heap supports repeated global minima, not an arbitrary threshold boundary. A hash table answers membership or counts, not an ordered successor by itself.

A descending array reverses the predicate order. A changing array can invalidate earlier decisions. A false-true-false predicate has no discarded-half proof. A target-specific partition is mathematically enough, but this public API deliberately requires sorted selected ranges. The [comparison](../../comparisons/upper-bound-lower-bound-and-exact-search.md) separates those contracts.

## Mistakes, checks and revision

Check empty and singleton ranges, all equal values, target below all or equal to the maximum, absent interior targets, subranges and numeric extremes. Never read the result before comparing it with to. Never retain equality on the accepted side of a strict upper bound. Never scan duplicates after an arbitrary binary-search match and still claim logarithmic worst-case time.

Explain why a qualifying middle is retained, why equality is discarded, and why the sentinel is never read. Derive both count formulas for nonzero from. Contrast search-only complexity with checked validation. Explain why immutable output is not a guarantee against concurrent input mutation.

The [strict-successor pattern](../../patterns/first-element-greater-than-target.md), [practice](../../problem-sets/upper-bound-practice.md) and [separate solutions](../../solutions/upper-bound-744-34-and-1385.md) apply this row without completing later First & Last Occurrence or Search Insert Position source rows.
