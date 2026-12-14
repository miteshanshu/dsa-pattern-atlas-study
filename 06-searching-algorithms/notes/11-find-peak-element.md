# Find a peak by comparing neighbours

[Searching chapter](../README.md) · [Repository](../../README.md)

A peak only needs to be higher than its immediate neighbours. It does not have to be the largest value in the array. In `[1,9,1,2,3,2]`, indices 1 and 4 are both strict peaks. I can return 4 even though its value 3 is smaller than 9. Asking for any peak gives me more freedom than asking for the maximum.

![Diagram: Find a peak by comparing neighbours](../diagrams/11-find-peak-element.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["[1,9,1,2,3,2]: peaks at 1 and 4"] --> B["[low,high]=[0,5], mid=2"]
 B --> C["1 less than 2: keep [3,5]"]
 C --> D["mid=4: 3 greater than 2"]
 D --> E["Keep [3,4], including mid"]
 E --> F["mid=3: 2 less than 3"]
 F --> G["[4,4]: both neighbours lower"]
```

</details>

This is the exact Find Peak Element source row and its Binary Search on Adjacent Comparisons technique. It is not the earlier rotated-array minimum problem. The input here does not need to be sorted or rotated. The structure comes from local comparisons and the endpoint rule.

## Set the contract first

A strict peak at index `i` satisfies both existing-neighbour checks. If a left neighbour exists, `a[i] > a[i-1]`. If a right neighbour exists, `a[i] > a[i+1]`. Endpoints have only one real neighbour. A singleton is a strict peak under this rule.

LeetCode 162 says the missing neighbours are conceptually negative infinity. I do not put `Integer.MIN_VALUE` around the array. That is a valid input value, not negative infinity. The implementation avoids the out-of-range reads instead.

The fast method assumes unequal adjacent values. Nonadjacent duplicates are fine, so `[1,2,1]` is valid. `[1,2,2,1]` is outside the fast contract and has no strict peak. A weak peak uses `>=` instead; it is a different problem. Some university peak-finding notes teach that weak definition, so I check the comparison before reusing an argument.

`PeakElement.index` returns any strict peak on the adjacent-unequal domain. Empty input returns `-1`; null throws `NullPointerException`. `checkedIndex` first rejects equal neighbours, including equality far from the eventual search path. All int values are supported and the input is never changed. No method promises safety against another thread changing the array while it is being searched.

## Prerequisites and recognition

Read [iterative binary search](03-iterative-binary-search.md) for inclusive bounds and progress, and [lower bound](05-lower-bound.md) for a genuinely monotone boundary search. This lesson reuses the shrinking interval, but not the same correctness argument.

I look for three clues. The answer can be any local peak. Adjacent values are unequal, or the peak definition explicitly allows equality. A comparison with a neighbour lets me keep a region that must still contain an answer. A request for the largest value in an arbitrary unsorted array does not supply that structure.

## Start with a direct scan

The baseline checks every index against its existing neighbours and returns the first strict peak. It works on any array, even when adjacent equality is allowed. It returns `-1` when no strict peak exists. Checking an index takes constant time, so the worst case visits all `n` positions in `O(n)` time and uses `O(1)` extra space. It can finish in constant time when index 0 is already a peak.

This baseline is useful as an independent test oracle. It also answers a different requirement: find the first strict peak, rather than any strict peak. I cannot replace it with the binary method if the caller needs the first peak or wants every peak.

## Compare the middle with its right neighbour

Start with the inclusive interval `[low,high] = [0,n-1]`. While `low < high`, choose `mid = low + (high-low)/2`. That condition guarantees `mid < high`, so `mid+1` is an actual array index.

If `a[mid] < a[mid+1]`, keep `[mid+1,high]`. This is an uphill edge into the right interval. There is a peak on that side before the values can escape through a lower right boundary.

Otherwise the unequal-neighbour contract means `a[mid] > a[mid+1]`. Keep `[low,mid]`. The midpoint might itself be a peak, so do not discard it with `high=mid-1` in this version.

The dedicated [adjacent-comparison pattern](../../patterns/binary-search-on-adjacent-comparisons.md) proves the boundary invariant. The input is not secretly sorted, and the slope signs do not need to be monotone.

## Keep the boundary evidence

The interval carries two facts. Either `low=0`, or the value just before it is smaller than `a[low]`. Either `high=n-1`, or `a[high]` is greater than the value just after it. Initially both facts follow from the missing-neighbour convention.

Moving `low` to `mid+1` creates the first fact directly from the rising comparison and leaves the right fact alone. Moving `high` to `mid` creates the second fact from the falling comparison and leaves the left fact alone.

A maximum inside this interval is a strict local peak. An internal neighbour cannot tie it because adjacent equality is excluded. A neighbour just outside the interval is lower by the boundary facts. This proves that at least one answer remains after every update. When `low=high`, both boundary facts apply to the same index and certify its peak status.

Both updates strictly shorten the interval. In the rising case `mid+1 > low`; in the falling case `mid < high`. There is no separate found-value branch because the answer is certified at the single remaining index.

## Full compiled implementation

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Read-only one-dimensional strict peaks. Fast search assumes unequal neighbours. */
public final class PeakElement {
    private PeakElement() { }

    public record Step(int low, int high, int mid, int value, int rightValue,
                       int nextLow, int nextHigh) { }
    public record Trace(int index, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }

    /** An endpoint only has its existing neighbour. Invalid indices return false. */
    public static boolean isStrictPeak(int[] values, int index) {
        Objects.requireNonNull(values, "values");
        return index >= 0 && index < values.length
                && (index == 0 || values[index] > values[index - 1])
                && (index == values.length - 1 || values[index] > values[index + 1]);
    }

    /** First strict peak in any array, including arrays with adjacent equal values. */
    public static int linearIndex(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int i = 0; i < values.length; i++) if (isStrictPeak(values, i)) return i;
        return -1;
    }

    /** Any strict peak. Empty returns -1; adjacent unequal values are a precondition. */
    public static int index(int[] values) { return search(values, null); }

    /** Validates the whole adjacent-unequal domain first, so total time is O(n). */
    public static int checkedIndex(int[] values) {
        requireUnequalNeighbours(values);
        return index(values);
    }

    public static void requireUnequalNeighbours(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++) {
            if (values[i] == values[i - 1]) throw new IllegalArgumentException("equal neighbours");
        }
    }

    /** O(log n) retained trace; ordinary index uses O(1) auxiliary space. */
    public static Trace trace(int[] values) {
        List<Step> steps = new ArrayList<>();
        return new Trace(search(values, steps), steps);
    }

    private static int search(int[] values, List<Step> steps) {
        Objects.requireNonNull(values, "values");
        if (values.length == 0) return -1;
        int low = 0, high = values.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            int nextLow = low, nextHigh = high;
            if (values[mid] < values[mid + 1]) nextLow = mid + 1;
            else nextHigh = mid;
            if (steps != null) steps.add(new Step(low, high, mid, values[mid],
                    values[mid + 1], nextLow, nextHigh));
            low = nextLow;
            high = nextHigh;
        }
        return low;
    }
}

```

The [checked judge adapters](../src/main/java/atlas/searching/PeakElementJudge.java) separate validation cost from search cost. The [demo](../src/main/java/atlas/searching/PeakElementDemo.java) and [tests](../src/test/java/atlas/searching/PeakElementTest.java) are part of the same Java 17 Maven module.

Run `mvn -pl 06-searching-algorithms test` from the repository root, using Java 17. Run the demo after compilation with `java -cp 06-searching-algorithms/target/classes atlas.searching.PeakElementDemo`.

## Dry run without a single mountain

Use `[1,9,1,2,3,2]`. There are two peaks and the maximum is at index 1.

Start at `low=0,high=5`. The midpoint is 2, with `a[2]=1 < a[3]=2`. Set `low=3`. This discards the global maximum and the first peak, but keeps a valid peak.

Now `low=3,high=5,mid=4`. Compare 3 with 2. It falls, so set `high=4`, keeping the midpoint. Finally `low=3,high=4,mid=3`. Compare 2 with 3. It rises, so set `low=4`. The interval is `[4,4]` and index 4 is the answer.

The [worked example](../../worked-examples/peak-element-boundaries-and-slopes.md) checks every retained boundary and contrasts the official multi-peak example.

## Count the actual work

The fast core performs one adjacent comparison per iteration and reduces the interval length to at most its larger half. It takes at most `ceil(log2 n)` iterations for nonempty input, with zero iterations for a singleton. Its time is `O(log n)` and its auxiliary space is `O(1)`. Empty input returns immediately.

`checkedIndex` adds a full adjacency scan. Its total time is `O(n)` even though its search stage is logarithmic. The trace retains one immutable step per iteration, so it needs `O(log n)` output space. Do not describe the traced call as constant-space.

The array must support constant-time indexed access. Repeatedly walking a linked list to reach the midpoint changes the cost model. No array copy or sort occurs in any search stage.

## A mountain is a stronger promise

LeetCode 852 gives a strict increase to one interior peak followed by a strict decrease. The same adjacent comparison finds that unique peak. Its upward-slope predicate has one transition, unlike a general multi-peak array. A mountain is not necessary for 162 and arbitrary adjacent-unequal input is not sufficient for 852.

The [comparison](../../comparisons/peak-element-any-peak-and-mountain.md) separates these contracts and explains why a strict local peak is not an arbitrary-array maximum.

## Boundaries and mistakes

Test empty input, a singleton containing `Integer.MIN_VALUE`, both two-element orders, increasing and decreasing arrays, several peaks, nonadjacent duplicates and equal-neighbour rejection. Use direct comparisons instead of subtracting values, which can overflow across the int range.

Do not use `low<=high` with this exact `high=mid` update. It repeats forever when only one index remains. Do not return the value when the problem asks for an index. Do not assume the result is the first peak or the maximum. Do not turn a missing neighbour into a real finite sentinel.

Most importantly, do not justify the method by saying the slope predicate is sorted. On `[1,9,1,2,3,2]`, the upward comparisons are true,false,true,true,false. The retained-boundary proof is doing the work.

## Practice and revision

[Practice 162 and 852](../../problem-sets/peak-element-practice.md), then read the [separate solutions](../../solutions/peak-element-162-and-852.md). Both selected problems are Medium. Difficulty labels are not padded with unrelated Easy or Hard exercises.

For revision, explain why `mid+1` is safe, state both boundary inequalities, and show why retaining `mid` matters on a falling edge. Then give an array where the returned peak is not the maximum. If equal neighbours become legal, decide whether the task means a weak peak or whether no strict peak is an acceptable outcome before changing the code.

Interview checks: What guarantees a peak exists? Why does a local comparison justify discarding half? Which assumption fails on a plateau? Why does checked validation change total complexity? What extra structure turns the slope predicate into a monotone one?
