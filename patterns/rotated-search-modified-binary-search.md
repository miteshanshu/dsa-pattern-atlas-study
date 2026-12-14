# Modify the discard proof, not just the pointer updates

[Searching chapter](../06-searching-algorithms/README.md) · [Repository](../README.md)

Modified Binary Search is an exact source mapping for this row. Ordinary exact-match search compares a midpoint and uses global nondecreasing order. A rotation removes that global premise. Keeping the old pointer updates while changing only a comment is not a new proof. For `[4,5,6,7,0,1,2]`, target 0 is smaller than midpoint value 7 but lies to its right.

The answer is still a physical input position or -1. Begin with a scan to fix that contract. The faster distinct method keeps the same answer while changing the elimination rule. At each loop entry, every possible target position remains within the closed candidate interval. Midpoint equality succeeds immediately. Every unsuccessful transition must preserve the invariant and strictly shrink the interval.

## Rebuild enough order

A valid distinct rotation has one seam at most. If the left endpoint is no greater than the midpoint, the left side is sorted. Otherwise the right side is sorted. Choose the side that supplies a trustworthy value range. Do not call a range sorted solely because the target seems to belong there.

For a sorted left side, target inside the interval from left value inclusive to midpoint value exclusive can only remain left. If it is outside, that entire half is impossible. The symmetric right-side test excludes midpoint and includes high. Excluding an already-tested midpoint gives low=mid+1 or high=mid-1, never a pointer that can get stuck at mid.

The invariant holds initially. Each range proof excludes only impossible positions. The remaining interval is at most half as large after an unsuccessful probe. Termination at low>high therefore proves absence. The distinct core needs logarithmic probes and constant auxiliary storage. Diagnostic steps are a separate stored output. A checked structural wrapper scans first and has linear total time.

## Template implementation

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

The code is the original compiled library, not a detached pseudocode promise. `distinct` is the constant-space fast query. `inspect` uses the same decision core and records immutable snapshots. The later pivot-based alternative is useful for comparison but does not replace the direct sorted-half proof.

## Where this pattern stops

A rotation of arbitrary unsorted values does not satisfy the premise. Multiple seams defeat the range proof. Duplicates can make equal low and mid values consistent with a seam in either half. Use the separate duplicate-aware method, which sometimes drops only endpoints and has linear worst-case time. Do not transfer the distinct logarithmic bound to that method.

The circular-edge validator is worth checking independently. One internal descent alone is insufficient: `[2,1,3]` has another descent on closing the circle. For a strict rotation all non-seam circular edges increase strictly. For a duplicate rotation they may stay equal. At most one strict descent is the common structure rule.

A useful recognition question is: what ordered fragment survives the broken global ordering? The answer here is a half-interval, not the whole array. Similar-looking midpoint loops in peak search or answer-space search need their own proof and are not completed by this guide.

![Diagram: Modify the discard proof, not just the pointer updates](diagrams/rotated-search-modified-binary-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Every possible match is in low to high"] --> N1
 N1["Check midpoint equality first"] --> N2
 N2["Identify a sorted half"] --> N3
 N3["Test target against ordered endpoints"] --> N4
 N4["Discard only impossible candidates"] --> N5
 N5["Move beyond the tested midpoint"] --> N6
 N6["Empty interval proves absence"]
```

</details>

## Related teaching

[Main note](../06-searching-algorithms/notes/09-search-in-rotated-sorted-array.md) · [Sorted half](rotated-search-sorted-half-identification.md) · [Worked trace](../worked-examples/rotated-search-present-missing-and-ties.md) · [Comparison](../comparisons/rotated-search-scan-pivot-and-duplicates.md) · [Practice](../problem-sets/rotated-search-practice.md) · [Solutions](../solutions/rotated-search-33-and-81.md)
