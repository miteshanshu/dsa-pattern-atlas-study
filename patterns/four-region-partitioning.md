# Four-Region Partitioning

![Diagram: 05-four-region-partitioning](../07-sorting-algorithms/diagrams/05-four-region-partitioning.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Each iteration: choose exactly one case"]
 N1["Smaller: swap with lt; move lt and scan"]
 N2["Equal: move only scan"]
 N3["Greater: decrease gt and swap; scan stays"]
 N4["Every branch reduces unknown length by one"]
 N0 --- N1
 N1 --- N2
 N2 --- N3
 N3 --- N4
```

</details>

I use partitioning when the answer needs values grouped by a predicate or by their relation to a pivot. The question is membership, not complete order. A parity partition is done when all evens precede all odds, even if each group is unsorted.

## Preconditions and recognition

The array is mutable and relative equal-key order is not required. For the three-way template, take the pivot from the nonempty selected range. That guarantees a nonempty equal band and gives recursive sorting a strict reduction. A pivot value absent from the range can still classify values, but an empty equal band would break this sort's termination argument.

The invariant is `[lo,lt)<pivot`, `[lt,scan)==pivot`, `[scan,gt)` unknown, `[gt,hi)>pivot`. The unknown length falls on every step. When a large value goes right, the incoming value is still unknown. Advancing scan then skips it. On `[2,1,0]` with pivot 1, the initial exchange puts 0 at scan. It must be examined next.

## Template implementation and worked example

```java
package atlas.sorting;

import java.util.Objects;

/** Small contracts used by the partition and divide-and-conquer guides. */
public final class PivotPartitionTemplates {
    private PivotPartitionTemplates() { }
    public record Band(int lessEnd, int greaterStart) { }
    /** Returns a nonempty equal band for a pivot taken from a nonempty input range. */
    public static Band partition(int[] a, int lo, int hi, int pivotIndex) {
        Objects.requireNonNull(a);
        if (lo < 0 || lo >= hi || hi > a.length || pivotIndex < lo || pivotIndex >= hi)
            throw new IllegalArgumentException("invalid range or pivot");
        int pivot = a[pivotIndex], lt = lo, scan = lo, gt = hi;
        while (scan < gt) {
            if (a[scan] < pivot) swap(a, lt++, scan++);
            else if (a[scan] > pivot) swap(a, scan, --gt);
            else scan++;
        }
        return new Band(lt, gt);
    }
    public static void sort(int[] a) {
        Objects.requireNonNull(a);
        divide(a, 0, a.length);
    }
    private static void divide(int[] a, int lo, int hi) {
        while (hi - lo > 1) {
            Band b = partition(a, lo, hi, lo + (hi - lo) / 2);
            if (b.lessEnd() - lo < hi - b.greaterStart()) {
                divide(a, lo, b.lessEnd()); lo = b.greaterStart();
            } else {
                divide(a, b.greaterStart(), hi); hi = b.lessEnd();
            }
        }
    }
    private static void swap(int[] a, int i, int j) {
        int value = a[i]; a[i] = a[j]; a[j] = value;
    }
}
```

The partition method is the reusable classification template. `sort` is included so its recursion contract is executable without hidden helpers. With `[3,1,3,5,2,3]` and pivot 3, one partition produces less `[1,2]`, equal `[3,3,3]`, greater `[5]`. The detailed scan-by-scan states are in the [ledger](../worked-examples/quick-partition-ledger.md). Within-group order is not promised.

## Cost and variants

Classification scans m positions in O(m) time and uses constant state. A two-region predicate partition needs only a processed-prefix boundary and a scan. The color problem has three fixed labels and requires just one three-way pass. Generic quick sort has many possible values and recursively partitions the unfinished sides.

Stable partitioning needs a different mechanism, such as an auxiliary buffer that appends each group in encounter order. Its extra memory buys preservation of original order, which the [smaller-right problem](../solutions/smaller-right-stable-partition-315.md) needs for counting. Do not quietly replace that stable buffer with this swapping template.

## Failures and alternatives

A read-only input needs a copy or another strategy. A stable ordering requirement favors buffered grouping or stable merge sort. Invalid comparator order can make grouping meaningless. A one-pass partition does not prove either side sorted. [Merge sort](../07-sorting-algorithms/notes/04-merge-sort.md) instead combines already sorted ranges.

## Practice, checks and sources

Try [905](https://leetcode.com/problems/sort-array-by-parity/) for two-way grouping and [75](https://leetcode.com/problems/sort-colors/) for the exact unknown-region rule. [Practice hints](../problem-sets/quick-partition-practice.md) reveal the boundaries gradually. Explain why each branch reduces unknown length and why swapping preserves occurrences. Then compare [return contracts](../comparisons/quick-partition-contracts.md) and [pivot selection](quick-pivot-selection.md).

Sources are [Princeton](https://algs4.cs.princeton.edu/23quicksort/) and [Open Data Structures](https://opendatastructures.org/ods-java/11_1_Comparison_Based_Sorti.html). The Java template above is original code tested against independent ordering and occurrence checks.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
