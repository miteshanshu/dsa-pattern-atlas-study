# Find the ordered half before discarding candidates

[Searching chapter](../README.md) · [Repository](../../README.md)

An array can be rotated and still contain useful order. For `[4,5,6,7,0,1,2]`, the values do not increase from the first position to the last, but there is only one break. Searching for `0` should return physical index `4`. It should not return its rank in a separately sorted array. The source maps this row to Modified Binary Search and Sorted Half Identification. Both need a proof about which candidates remain possible.

Read the chapter's ordinary binary search first. Here the whole interval need not be sorted, so comparing target with the midpoint alone is unsafe. A plain scan still works. `linear` returns the first physical match in O(n) time and constant auxiliary space. It provides an independent oracle. Sorting would add work and change the answer's coordinates unless I retained a separate index mapping. Search itself does not mutate the input.

![Diagram: Find the ordered half before discarding candidates](../diagrams/09-search-in-rotated-sorted-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Candidate indices 0 to 6"] --> N1
 N1["Mid 3 has value 7; target is 0"] --> N2
 N2["Left values 4 through 7 are sorted"] --> N3
 N3["Target is outside that left range"] --> N4
 N4["Keep indices 4 to 6"] --> N5
 N5["Mid 5 value 1: keep left index 4"] --> N6
 N6["Mid 4 matches: physical answer 4"]
```

</details>

## Contract before the faster loop

`distinct` assumes that the input is a rotation of a strictly increasing array. Empty arrays and all int values are allowed. Null throws NullPointerException. It returns the unique matching physical index or `-1`. It does not certify its structural precondition on every query. `checkedDistinct` does that certification in O(n), then runs the same core. Calling the wrapper logarithmic would hide its scan.

The candidate interval is closed: `[low,high]`. Initially it contains the whole array. The invariant is that a present target remains in this interval. An empty interval means absence. Compute `mid=low+(high-low)/2`, compare midpoint equality first, and only then exclude mid. The arithmetic subtracts valid nonnegative bounds before adding, so no sum of two large endpoints is needed.

## The half I can trust

If `values[low] <= values[mid]`, the left interval is sorted under the distinct-rotation premise. A single descending seam cannot lie there and still leave those ordered endpoints: the high run's values all exceed the low run's values. Otherwise the seam is in the left side, and `[mid,high]` is sorted. A singleton left half counts as sorted. This is why equality belongs in the endpoint test.

When the left half is sorted, retain its interior candidates only if `values[low] <= target && target < values[mid]`. The outer endpoint remains inclusive because it has not been tested. The midpoint is exclusive because equality already failed. Set high to mid minus one. Otherwise discard that half by setting low to mid plus one. The right-sorted case uses `values[mid] < target && target <= values[high]` and the symmetric updates.

These updates preserve every possible match. A failed value-range test rules out every value in the sorted half. A successful test confines a match to that half because distinct rotated runs have disjoint value ranges. Every unsuccessful step removes mid and roughly half the active interval. After at most floor(log2(n))+1 probes for nonempty input, the loop finds a match or exhausts candidates. The fast core uses O(log n) time and O(1) auxiliary space.

## Compiled implementation

The full original library below includes a scan, fast distinct search, checked methods, a pivot alternative, duplicate-aware search and immutable diagnostic steps. `inspect` adds O(log n) stored steps on a valid distinct input. It stores values and bounds, not a live array reference. No concurrent mutation is supported while a search is in progress.

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Read-only search. Fast distinct methods assume a rotation of a strictly increasing array. */
public final class RotatedSearch {
    private RotatedSearch() { }

    public record Step(int low, int high, int mid, int value, String decision,
                       int nextLow, int nextHigh) { }
    public record Trace(int index, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }

    /** First physical match, useful as an independent baseline even on arbitrary arrays. */
    public static int linear(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        for (int i = 0; i < values.length; i++) if (values[i] == target) return i;
        return -1;
    }

    public static int distinct(int[] values, int target) {
        return search(values, target, null);
    }

    public static Trace inspect(int[] values, int target) {
        List<Step> steps = new ArrayList<>();
        int index = search(values, target, steps);
        return new Trace(index, steps);
    }

    private static int search(int[] values, int target, List<Step> steps) {
        Objects.requireNonNull(values, "values");
        int low = 0, high = values.length - 1;
        while (low <= high) {
            int oldLow = low, oldHigh = high;
            int mid = low + (high - low) / 2;
            if (values[mid] == target) {
                if (steps != null) steps.add(new Step(low, high, mid, values[mid], "found", low, high));
                return mid;
            }
            String decision;
            if (values[low] <= values[mid]) {
                if (values[low] <= target && target < values[mid]) {
                    high = mid - 1;
                    decision = "left sorted, keep left";
                } else {
                    low = mid + 1;
                    decision = "left sorted, discard left";
                }
            } else {
                if (values[mid] < target && target <= values[high]) {
                    low = mid + 1;
                    decision = "right sorted, keep right";
                } else {
                    high = mid - 1;
                    decision = "right sorted, discard right";
                }
            }
            if (steps != null) steps.add(new Step(oldLow, oldHigh, mid, values[mid], decision, low, high));
        }
        return -1;
    }

    /** Linear certification is additional work. It is not part of the logarithmic fast core. */
    public static int checkedDistinct(int[] values, int target) {
        requireRotation(values, true);
        return distinct(values, target);
    }

    /** Duplicates allowed. Returns any physical match, not necessarily the first. */
    public static int withDuplicates(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int low = 0, high = values.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (values[mid] == target) return mid;
            if (values[low] == values[mid] && values[mid] == values[high]) {
                low++;
                high--;
            } else if (values[low] <= values[mid]) {
                if (values[low] <= target && target < values[mid]) high = mid - 1;
                else low = mid + 1;
            } else {
                if (values[mid] < target && target <= values[high]) low = mid + 1;
                else high = mid - 1;
            }
        }
        return -1;
    }

    public static int checkedDuplicates(int[] values, int target) {
        requireRotation(values, false);
        return withDuplicates(values, target);
    }

    /** Two-pass distinct alternative: identify a seam, then search one sorted physical run. */
    public static int viaPivot(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        if (values.length == 0) return -1;
        int low = 0, high = values.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (values[mid] > values[high]) low = mid + 1;
            else high = mid;
        }
        int pivot = low;
        low = 0;
        high = values.length - 1;
        if (pivot != 0) {
            if (target >= values[0]) high = pivot - 1;
            else low = pivot;
        }
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (values[mid] == target) return mid;
            if (values[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    /** Circular adjacent edges certify one sorted run after a possible cut. */
    private static void requireRotation(int[] values, boolean strict) {
        Objects.requireNonNull(values, "values");
        if (values.length < 2) return;
        int breaks = 0;
        for (int i = 0; i < values.length; i++) {
            int next = i == values.length - 1 ? 0 : i + 1;
            if (strict && values[i] == values[next]) throw new IllegalArgumentException("duplicate edge");
            if (values[i] > values[next] && ++breaks > 1) throw new IllegalArgumentException("not a sorted rotation");
        }
    }
}
```

## Follow the actual transitions

For target 0 in `[4,5,6,7,0,1,2]`, the first midpoint is 3,value 7. The left half is sorted, but 0 is outside `[4,7)`, so low becomes 4. The next midpoint is 5,value 1. Its left half `[0,1]` is sorted and includes 0 below the midpoint, so high becomes 4. Midpoint 4 then matches. The result is 4 after three probes. The worked example also traces a miss and a duplicate ambiguity.

The demo prints 4, then -1, then the three-step trace, then true for duplicate-aware membership. From the repository root run `mvn -pl 06-searching-algorithms -am test`, then `java -cp 06-searching-algorithms/target/classes atlas.searching.RotatedSearchDemo`.

## Duplicates change what comparisons prove

`[1,0,1,1,1]` makes equal low/mid/high values ambiguous. Applying the distinct rule can discard the 0. `withDuplicates` first checks midpoint equality, then shrinks both endpoints when all three values tie. Because their shared value is already known not to be the target, dropping those endpoints is safe. Otherwise the ordered-half test regains enough information. This method returns any matching index, not necessarily the first. Its worst-case time is O(n), with O(1) auxiliary storage. A target hidden among equal values prevents a guaranteed logarithmic elimination rule.

`checkedDuplicates` certifies a nondecreasing rotation before searching. The linear certifier counts strict descents around the circular edges, including last to first. At most one descending edge is allowed. The strict variant also rejects equal circular neighbors. Testing only internal descents would wrongly accept `[2,1,3]`, because its closing edge adds a second break. The wrapper has linear total work even when the fast query happens to finish immediately.

## Alternatives and mistakes

`viaPivot` first finds the unique minimum seam on distinct valid input, then searches one sorted physical run. It remains O(log n) time and constant auxiliary space. This is an alternative for this search row, not completion of the later Find Minimum source row. It avoids sorting and does not convert a sorted rank into an answer by accident.

Test empty and singleton arrays, both rotations of two values, all rotations of small distinct subsets, targets at each endpoint, absence inside and outside the value range, integer limits and duplicates in the separate API. Never use ordinary binary search directly on the rotated interval. Never keep mid after checking it. Do not promise a first occurrence from the duplicate method. Do not hide validation or trace-storage costs inside the fast-core bound.

## Revision

Can I identify which half is ordered without assuming the whole interval is ordered? Why are the outer inequalities inclusive and midpoint inequalities strict? Which comparison becomes ambiguous with duplicate endpoints? Can I state whether the returned coordinate belongs to the input or to a sorted copy? Explain those before relying on memorised branches.



## Related teaching

[Modified search](../../patterns/rotated-search-modified-binary-search.md) · [Sorted half](../../patterns/rotated-search-sorted-half-identification.md) · [Worked trace](../../worked-examples/rotated-search-present-missing-and-ties.md) · [Comparison](../../comparisons/rotated-search-scan-pivot-and-duplicates.md) · [Practice](../../problem-sets/rotated-search-practice.md) · [Solutions](../../solutions/rotated-search-33-and-81.md)
