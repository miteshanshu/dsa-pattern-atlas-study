# Pivot-Based Binary Search for a minimum

[Minimum lesson](../06-searching-algorithms/notes/10-find-minimum-in-rotated-array.md) · [Searching chapter](../06-searching-algorithms/README.md) · [Repository](../README.md)

The exact mapped technique is Pivot-Based Binary Search. Here pivot means the minimum's physical index in a rotation of strictly increasing values. I search for that boundary directly. This is not quicksort partitioning, a guessed split or binary search for a known target.

![Diagram: Pivot-Based Binary Search for a minimum](diagrams/pivot-based-minimum-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Trust a distinct sorted rotation"] --> N1
 N1["Compare middle with current right value"] --> N2
 N2["Greater: minimum is strictly right"] --> N3
 N3["Smaller: midpoint remains a candidate"] --> N4
 N4["Choose a shorter closed interval"] --> N5
 N5["One index remains: unique minimum split"]
```

</details>

## When the pattern fits

Use this pattern when a strictly increasing array was shifted cyclically and the minimum is needed. The order after the shift has at most two increasing physical runs. A comparison between the midpoint and right endpoint identifies which run matters. The runtime promise depends on distinctness and on the rotation guarantee.

For the duplicate extension, the goal weakens to a minimum occurrence. The value remains useful, but the returned index does not necessarily describe the sorted split. For arbitrary data, several descents or a different order, use a scan or another structure. A heap is not useful for one read-only minimum query over this already structured array.

## Template implementation

Keep an inclusive candidate interval. While it has at least two positions, compare the midpoint with its right endpoint. Greater means the minimum is strictly after mid. Smaller means keep mid and the left part. On distinct input these are the only cases. End when one candidate remains.

```java
// The judge guarantees nonempty input and the official sorted-rotation domain.
class Solution {
    public int findMin(int[] nums) {
        int low = 0, high = nums.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] > nums[high]) low = mid + 1;
            else high = mid;
        }
        return nums[low];
    }
}
```

This exact standalone template returns the minimum value. Its internal low index is the unique sorted split. The complete generic implementation is [RotatedMinimum](../06-searching-algorithms/src/main/java/atlas/searching/RotatedMinimum.java). Its generic empty/null contracts surround this template. A separate duplicate branch uses high-- on equality rather than claiming that half can be discarded.

## What makes the comparison informative

The high run contains larger values than the low run for distinct input. If mid exceeds the right value, the cut must occur after mid. If mid is smaller, it cannot be in the high run while high is in the low run. There is no smaller candidate strictly after mid that must be retained instead of mid. The closed left interval is sufficient.

The invariant concerns a surviving answer. It does not require every retained value to be smaller than every discarded value. On an unrotated array, all values are in one run and the loop repeatedly retains the left part. No special rotation detector is required.

## A boundary-search alternative

Keep the original final value fixed. On distinct input, `values[i] <= originalLast` is false on the high run and true on the low run. If the array is unrotated it is true everywhere. Find the first true position with the normal keep-mid boundary loop. `fixedLastIndex` implements this alternative.

Do not transfer this predicate to duplicates. For `[1,1,1,2,1]` it is true, true, true, false, true. That is not one false-to-true boundary. The moving-right duplicate algorithm remains correct for the minimum value because it uses the equal-copy argument, not because this fixed predicate became monotone.

## Trace the decision, not just the answer

For `[3,4,5,1,2]`, `[0,4]` has mid 2, value 5, right 2. Move low to 3. `[3,4]` has mid 3, value 1, right 2. Keep high 3. Index 3 is the only candidate. In the first step mid cannot be the answer. In the second it is the answer, which is why the updates differ.

On `[1,1,1,0,1]`, initial equality gives no direction. Dropping high leaves `[1,1,1,0]`; now the right zero supplies a useful comparison. On all-equal input no such information arrives and the loop reduces one endpoint at a time.

## Cost and choice

Distinct input takes logarithmic iterations with constant ordinary auxiliary space. Duplicate input can be linear. Trace allocation is separate, and a checked wrapper is linear overall. A scan may be the simpler choice when the rotation guarantee is unavailable or the full input must already be validated. Sorting is unnecessary if only the minimum is requested.

## Mistakes and variants

Keeping mid on the wrong side loses the answer. An unproved equality shortcut loses one of the two ambiguous hidden-zero arrays. Returning a minimum value while a caller expects a split index is a contract error. Reporting an arbitrary historical shift count is impossible from a rotated array alone; shifts differing by n have the same result.

A distinct split can divide repeated target lookups into two sorted physical runs, as in [the previous target-search lesson](../06-searching-algorithms/notes/09-search-in-rotated-sorted-array.md). A duplicate witness cannot be substituted without verifying an actual split. Find Peak Element needs another existence argument and belongs to its later source row. [153/154 practice](../problem-sets/rotated-minimum-practice.md) checks the exact pattern and its failure mode.
