# Sort Colors with an Unknown Region

![Diagram: 05-color-three-way](../07-sorting-algorithms/diagrams/05-color-three-way.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Maintain 0-prefix, 1-middle, unknown and 2-suffix"]
 N1["Read value at scan; choose exactly one case"]
 N2["Zero: swap to low; move low and scan"]
 N3["One: move scan only"]
 N4["Two: shrink high and swap; scan stays"]
 N5["Stop when scan meets high"]
 N0 --- N1
 N1 --- N2
 N2 --- N3
 N3 --- N4
 N4 --- N5
```

</details>

[LeetCode 75 Sort Colors](https://leetcode.com/problems/sort-colors/) is Medium and free. It requires in-place ordering of only 0,1 and 2 without the library sort function. Length is 1 to 300. The follow-up asks for one pass with constant extra space.

## Baseline and recognition

Counting each label then overwriting the array gives O(n) time, constant counters and two passes. The fixed three-label domain is what makes that baseline valid. A general quicksort would be unnecessary. The three-way loop instead keeps four regions and satisfies the follow-up in one pass.

Use `[0,low)` for 0, `[low,scan)` for 1, `[scan,high)` unknown and `[high,n)` for 2. This is the same structural invariant as a quicksort partition around 1, but the entire result is sorted after one pass because each completed group has one possible value.

## Original native adapter

```java
package atlas.sorting.adapters.colorpartition;

public class Solution {
    public void sortColors(int[] nums) {
        int low = 0, scan = 0, high = nums.length;
        while (scan < high) {
            if (nums[scan] == 0) swap(nums, low++, scan++);
            else if (nums[scan] == 2) swap(nums, scan, --high);
            else scan++;
        }
    }
    private void swap(int[] a, int i, int j) {
        int hold = a[i]; a[i] = a[j]; a[j] = hold;
    }
}
```

The native method is `void sortColors(int[] nums)`. Remove the package line for an isolated judge starter. The adapter depends only on its own swap helper. It assumes the native 0/1/2 contract; arbitrary integers and nulls are not a supported extension.

## Detailed dry run

| Current array | Boundaries before action | Action |
| --- | --- | --- |
| `[2,0,2,1,1,0]` | `(0,0,6)` | Move 2 to high-1, yielding `[0,0,2,1,1,2]` |
| `[0,0,2,1,1,2]` | `(0,0,5)` | Place 0, advance both |
| `[0,0,2,1,1,2]` | `(1,1,5)` | Place 0, advance both |
| `[0,0,2,1,1,2]` | `(2,2,5)` | Move 2 to index 4, yielding `[0,0,1,1,2,2]` |
| `[0,0,1,1,2,2]` | `(2,2,4)` | Advance past 1 |
| `[0,0,1,1,2,2]` | `(2,3,4)` | Advance past 1 and stop |

The greater-value branch does not advance scan. The first swap brings 0 from the unseen suffix, and skipping it would leave classification unproved.

## Correctness, cost and failure cases

All regions start empty except unknown. Each branch places one occurrence into a known region and preserves the existing regions. The length high-scan decreases by one, so exactly n iterations occur. When it reaches zero, the three adjacent known regions give the required sorted array. Time O(n), extra state O(1), no recursive stack or sorting buffer. Swapping does not preserve tagged equal-key order.

Empty input works as a local extension. Singletons, repeated labels, all identical values, already sorted, reverse order and the maximum 300 values are checked. The independent oracle counts/sorts labels rather than repeating the partition loop. Both official examples are checked. These local tests are not an online submission record.

## Hints and revision

Start by naming the four regions. Identify the first unclassified position. For a 2, ask whether the value brought from the far end has been examined. That answers whether scan should move. Compare [quick sort](../07-sorting-algorithms/notes/05-quick-sort.md), which still needs to sort its side groups, and [predicate partition](parity-predicate-partition-905.md), which has only two groups.

Source is the [official problem](https://leetcode.com/problems/sort-colors/), including the fetched native Java starter and follow-up. [Princeton](https://algs4.cs.princeton.edu/23quicksort/) explains the related three-way partition structure.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
