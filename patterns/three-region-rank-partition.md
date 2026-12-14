# Three-region rank partition

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

## Classify values around a copied pivot

Partitioning is useful when the question needs a boundary rather than a complete order. The output says which values are less than a pivot, which equal it and which are greater. It does not sort the values inside those groups. [Quickselect](../07-sorting-algorithms/notes/15-quickselect.md) uses this boundary to keep one candidate interval. Quicksort can use the same local idea and then sort two sides.

Read [the array chapter](../04-arrays/README.md) and [quick sort](../07-sorting-algorithms/notes/05-quick-sort.md) first. The pivot must be one of the active values, and comparisons must define a consistent order. A changing score or a comparator that overflows can destroy the region claim. For integer keys, compare values directly. For point distances, compute a widened score before comparison.

![Diagram: rank-partition](../07-sorting-algorithms/diagrams/rank-partition.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Invariant: less, equal, unknown, greater<br/>Inspect the first unknown value"]
 space
 B["Case below pivot<br/>Swap at lt, advance lt and i"]
 space
 C["Case equal to pivot<br/>Advance i only"]
 space
 D["Case above pivot<br/>Decrease gt and swap<br/>Keep i for the incoming value"]
```

</details>

## Preserve four regions while scanning

Use `[lo, hi)` bounds. The local state is `lt = lo`, `i = lo`, `gt = hi`. The left region `[lo, lt)` is less than pivot. `[lt, i)` is equal. `[i, gt)` is unknown. `[gt, hi)` is greater. Keep the pivot value in a separate variable because the array slot that supplied it can move.

If `a[i] < pivot`, exchange positions `lt` and `i` and advance both. When the equal region is nonempty, the displaced equal value goes to the end of that region; when it is empty, this is a self-swap. If the value equals pivot, advance `i`. If it is larger, decrement `gt` and exchange `i` with `gt`. Do not advance `i` in this branch. The incoming value still belongs to the unknown region.

Every step reduces `gt - i` by one. Once it is zero, all active values are classified. The equal band `[lt, gt)` is nonempty when the pivot came from the active interval. No element outside `[lo, hi)` was touched. The full working template is the `partition` method in [RankSelection](../07-sorting-algorithms/src/main/java/atlas/sorting/RankSelection.java); the native [215 class](../07-sorting-algorithms/native/quick-rank-215/Solution.java) repeats it without project dependencies.

## Follow an actual scan

For `[7, 2, 7, 4, 1, 7, 9]`, choose pivot 7. The first 7 extends the equal region. The 2 swaps before it. The next 7 extends equal. The 4 and 1 each move into the smaller region. The next 7 extends equal. Finally 9 moves to the greater region, leaving `[2, 4, 1, 7, 7, 7, 9]`. Bounds are `lt = 3`, `gt = 6`.

The fourth through sixth smallest positions all contain 7, but their identities are not stable. If equal keys carry records, swapping may change their original order. A stable partition needs a different implementation, usually extra storage. This routine only preserves the multiset and the region inequalities.

## What this improves and what it does not

A separate-output baseline scans into three lists and joins them. That uses O(m) extra storage for an m-value interval. The swapping method classifies in O(m) time and O(1) local space. A two-way method that places all equal values on one side may discard only one duplicate per selection step. The equal band removes that failure on all-equal data.

This does not prove expected linear selection on its own. Repeated bad pivots among distinct values still give quadratic total work. Nor does it provide a pivot-final-index contract if used as a different partition scheme. Keep the method's postcondition with its caller.

## Recognition, practice and checks

Look for selection by value, distance or frequency after the score is fixed. The [practice set](../07-sorting-algorithms/problem-sets/quickselect-practice.md) shows all three. A streaming score that changes after every update calls for a different structure. A question asking for a completely sorted result needs more than one partition.

Check empty intervals only inside an already validated caller, a one-value interval, all equal values, extreme integers and a last-position larger value. In a review, ask why `i` stays put after the right swap, what happens when `lt == i`, whether the pivot slot can move and what exactly the returned bounds mean. The [selection guide](one-active-rank-interval.md) is the next step in the proof, not a replacement for these local checks.


## Template implementation

This method is copied exactly from the tested [RankSelection class](../07-sorting-algorithms/src/main/java/atlas/sorting/RankSelection.java). Its Band record, swap helper and imports are defined in that complete class, embedded in the main note.

```java
    private static Band partition(int[] a, int lo, int hi, int pivot) {
        int lt = lo, i = lo, gt = hi;
        while (i < gt) {
            if (a[i] < pivot) swap(a, lt++, i++);
            else if (a[i] > pivot) swap(a, i, --gt); // inspect the incoming value again
            else i++;
        }
        return new Band(lt, gt);
    }
```
