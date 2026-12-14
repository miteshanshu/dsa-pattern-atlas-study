# Return a gap, even when the target is missing

[Searching chapter](../README.md) · [Repository](../../README.md)

In `[1,3,5,6]`, target `2` is missing. Returning `-1` answers a different question. I need gap `1`, between `1` and `3`, because putting `2` there keeps the order. Target `7` needs gap `4`, after the last element. Four elements have five possible insertion gaps. That extra answer is the main detail I want to get right.

This source row maps Search Insert Position to Lower Bound Pattern. Earlier [Lower Bound](05-lower-bound.md) teaches the boundary operation. Here the focus is turning that boundary into an insertion contract, keeping the cost of finding a place separate from actually making room. This row has its own implementation, examples, tests and mapped-pattern guide. It does not complete later source rows.

![Diagram: Return a gap, even when the target is missing](../diagrams/08-search-insert-position.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Ordered values and insertion policy"] --> B["There are n plus 1 possible gaps"]
 B --> C["Seek first value at least target"]
 C --> D["Smaller middle: discard through middle"]
 D --> E["Otherwise keep middle as high"]
 E --> F["Meeting endpoints give the gap"]
 F --> G["Copying an insertion still costs linear time"]
```

</details>

## Before this note

Read [Binary Search](02-binary-search.md), [Iterative Binary Search](03-iterative-binary-search.md) and [Lower Bound](05-lower-bound.md). The important prerequisites are ordered ranges, safe indexed access, a loop invariant and a strictly shrinking interval. [Upper Bound](06-upper-bound.md) and [First and Last Occurrence](07-first-and-last-occurrence.md) show different result policies, not aliases for this insertion contract.

## What the answer promises

For the selected nondecreasing range `[from,to)`, return an absolute index `p` in `[from,to]`. Every selected value before `p` is smaller than the target. Every selected value from `p` onward is greater than or equal to it. An empty selected range returns `from`. A target beyond every selected value returns `to`. That result is a gap, not permission to read `values[to]`.

The general API allows duplicates and chooses the gap before existing equal values. In `[1,3,3,3,6]`, inserting `3` before equals gives position `1`. Inserting after equals would give `4`, which is an upper-bound policy, not this method. Official problem 35 promises distinct ascending values, so equality has only one possible element index there. I do not quietly carry that narrower promise into the general API.

The array contains `int` values while the general query is `long`. A target smaller than `Integer.MIN_VALUE` belongs at the left edge. A target larger than `Integer.MAX_VALUE` belongs at the right edge. Comparisons promote the values safely. The implementation never computes `target + 1` or subtracts the target from an array value.

Null input throws `NullPointerException`. A negative `from`, `from > to` or `to > length` throws `IndexOutOfBoundsException`. Search requires only the selected range to be sorted. Values outside it may be unrelated. The fast methods do not scan to prove ordering. `checked` does that work explicitly and therefore is linear overall. None of the search methods changes the input. Concurrent mutation invalidates the stable-order premise.

## Recognise the pattern before writing the loop

The useful clue is not merely the word sorted. The result asks where a threshold starts to hold. For a target `t`, the predicate `values[i] >= t` has a false prefix followed by a true suffix. The answer is the boundary between them, including the two extreme cases with no false elements or no true elements.

This applies to a sorted insertion position, the number of selected values smaller than a target, or a first feasible index over a stable monotone predicate. It does not justify binary search on an unsorted original sequence. Sorting an unsorted input changes positions and adds cost. A task asking for an original index cannot be fixed just by sorting and forgetting that change. A [dedicated pattern guide](../../patterns/search-insert-lower-bound.md) develops the conditions and failure cases separately.

## Start with the scan

Walk from `from` while the value is smaller than the target. Stop at the first value that is not smaller, or at `to`. Sortedness makes the returned partition valid: earlier values were checked, and every later value is at least the one where the scan stopped. On a range of length `m`, this takes at most `m` reads and constant extra storage. Stopping at the first element gives a constant-time best case; appending takes linear time.

This is a useful baseline and an independent comparison for small inputs. It does not satisfy official 35's logarithmic runtime requirement. A count of values smaller than the target gives another independent oracle on sorted inputs. Counting on unsorted input gives a rank in sorted order, not an insertion gap that repairs the current unsorted sequence.

## Keep proven regions outside the undecided interval

Start `low = from`, `high = to`. The invariant is: selected indices below `low` have values smaller than the target, and selected indices at or above `high` have values greater than or equal to it. Initially both proven regions are empty. The boundary remains a candidate among the gaps from `low` through `high`, inclusive.

While `low < high`, choose `middle = low + (high - low) / 2`. This is an element inside `[low,high)`, so it is safe to read. If its value is smaller, sortedness proves every earlier selected element through `middle` is smaller too. Set `low = middle + 1`. Otherwise `middle` might be the first acceptable element, so retain that gap with `high = middle`.

Equality follows the second branch. Returning immediately on equality would be valid for distinct official inputs, but would not preserve the general before-equals promise. Moving `high` to `middle - 1` would mix an inclusive-element convention into this half-open loop and can discard the answer.

The width strictly decreases in both branches. With `low < high`, `middle` is below `high`; raising `low` to `middle + 1` or lowering `high` to `middle` removes at least one undecided element. At termination `low == high`. The invariant now covers the whole selected range, so that one gap has exactly the required partition. The proof gives both the result and termination, rather than treating the final `low` as a lucky leftover.

## The compiled implementation

This fence is the actual compiled class. The trace stores states before each probe. The recursive alternative uses the same invariant with logarithmic stack depth. The copy operation is deliberately a separate method.

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Left insertion gaps in a nondecreasing selected range. No input writes. */
public final class SearchInsertPosition {
    private SearchInsertPosition() { }
    public record Step(int low, int high, int middle, boolean beforeTarget) { }
    public record Trace(int position, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }
    /** Absolute gap in [from,to]; to is valid as a result, never as an element read. */
    public static int position(int[] values, int from, int to, long target) {
        range(values, from, to);
        return locate(values, from, to, target, null);
    }
    public static int linear(int[] values, int from, int to, long target) {
        range(values, from, to);
        int i = from;
        while (i < to && values[i] < target) i++;
        return i;
    }
    /** O(to-from) validation followed by O(log(to-from+1)) search. */
    public static int checked(int[] values, int from, int to, long target) {
        range(values, from, to);
        for (int i = from; i < to - 1; i++) if (values[i] > values[i + 1])
            throw new IllegalArgumentException("selected range must be nondecreasing");
        return locate(values, from, to, target, null);
    }
    public static int recursive(int[] values, int from, int to, long target) {
        range(values, from, to);
        return recurse(values, from, to, target);
    }
    public static Trace inspect(int[] values, int from, int to, long target) {
        range(values, from, to);
        List<Step> steps = new ArrayList<>();
        int result = locate(values, from, to, target, steps);
        return new Trace(result, steps);
    }
    /** New owned array. Caller guarantees the whole input is nondecreasing. */
    public static int[] insertCopy(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        if (values.length == Integer.MAX_VALUE) throw new IllegalArgumentException("no larger int length");
        int at = position(values, 0, values.length, target);
        int[] out = new int[values.length + 1];
        System.arraycopy(values, 0, out, 0, at);
        out[at] = target;
        System.arraycopy(values, at, out, at + 1, values.length - at);
        return out;
    }
    private static int locate(int[] a, int low, int high, long target, List<Step> steps) {
        while (low < high) {
            int middle = low + (high - low) / 2;
            boolean before = a[middle] < target;
            if (steps != null) steps.add(new Step(low, high, middle, before));
            if (before) low = middle + 1;
            else high = middle;
        }
        return low;
    }
    private static int recurse(int[] a, int low, int high, long target) {
        if (low == high) return low;
        int middle = low + (high - low) / 2;
        return a[middle] < target ? recurse(a, middle + 1, high, target)
                : recurse(a, low, middle, target);
    }
    static void range(int[] a, int from, int to) {
        Objects.requireNonNull(a, "values");
        if (from < 0 || from > to || to > a.length) throw new IndexOutOfBoundsException("range");
    }
}
```

Run `mvn -B clean verify` from the root with Java 17, then `java -cp 06-searching-algorithms/target/classes atlas.searching.SearchInsertDemo`. It prints `1`, `4`, `[1, 2, 3, 5, 6]` and `4`.

## Follow the missing target through the gaps

For `[1,3,5,6]` and `2`, start `[0,4)`. Probe index `2`, value `5`. It is not smaller, so the next undecided interval is `[0,2)`. Probe `1`, value `3`, giving `[0,1)`. Probe `0`, value `1`, which is smaller, giving `[1,1)`. Return gap `1`. No element equals the target, yet every comparison helped prove the answer.

For target `7`, probe `2` then `3`. Both values are smaller, leaving `[4,4)`. Return `4` without reading element `4`. For target `5`, equality at index `2` narrows left rather than ending the search. The eventual answer is still `2`. A [full trace](../../worked-examples/search-insert-gap-trace.md) includes duplicate, selected-range and empty examples.

## Finding the place is not moving the elements

For `m = to - from`, iterative search has `O(log(m + 1))` comparisons and `O(1)` auxiliary space. Writing `log(m + 1)` keeps the empty range meaningful. For nonempty ranges, the usual `O(log m)` description applies. The loop does not stop early on equality, so its probe count is logarithmic even for a present target. A trace adds one record per probe and an immutable copy of the list, using logarithmic storage. The recursive form uses logarithmic call-stack space.

`checked` adds an order scan, `O(m)` time. `insertCopy` searches a whole sorted input, allocates an array of length `n + 1`, then copies both sides. It is `O(n)` time and `O(n)` output storage even when the gap is found in logarithmic time. It does not mutate or validate whole-array ordering. Allocation can still fail for lack of memory; checking integer length overflow is not a promise that a large array can be allocated.

A selected-range gap is absolute. Subtract `from` only when a caller explicitly wants a count or relative position. Inserting at that gap into the whole array preserves whole-array sortedness only when the surrounding values also satisfy the order. The copy helper therefore takes the whole array rather than pretending a locally sorted slice makes the whole input sorted.

## Mistakes worth testing

Do not return `-1` for a missing key. Do not index the past-end result. Do not mix `low <= high` with a half-open upper bound. Do not increment the target to manufacture an upper bound. Do not claim sortedness validation, tracing or physical insertion is free.

Java's `Arrays.binarySearch` returns a matching index, or a negative encoded insertion point on a miss. If duplicates are present, a successful result need not be the first equal position. Decoding a miss is useful, but it does not turn every result into a general lower bound. The [comparison](../../comparisons/search-insert-gap-versus-mutation.md) separates these contracts.

## Practice and revision

[Verified practice](../../problem-sets/search-insert-practice.md) uses Easy 35 for a sorted gap and Easy 278 for a stable callback transition. Both have [original explanations and standalone Java](../../solutions/search-insert-35-and-278.md). No online acceptance is claimed. There is no invented Medium or Hard problem just to fill a ladder. Harder local exercises add duplicates, range coordinates and virtual maximum domains without mislabelling their source.

Before moving on, explain why there are `n + 1` gaps, why equality moves left, why returning `to` is valid, and why insertion still costs linear time. Derive the invariant instead of memorising the final return. Which assumption breaks on unsorted input? Why is a successful `Arrays.binarySearch` result not enough for duplicates? How does a one-based first-bad version differ from a zero-based half-open array range?
