# Follow the probes, not the apparent matrix shape

[Lesson](../06-searching-algorithms/notes/13-search-in-2d-matrix.md) | [Repository](../README.md)

![Diagram: Follow the probes, not the apparent matrix shape](diagrams/searching-matrix-probe-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Flat trace for target 18\nActive offsets: 0..9, 5..9, 5..7, 5..6\nValues: 14, 28, 23, 18"]
 B["Corner trace for target 11\nCells: 0,2 then 1,2 then 1,1 then 2,1\nValues: 9, 13, 8, 11"]
 C["Different promises\nDifferent safe candidate sets\nBoth traces are read-only"]
 A ~~~ B
 B ~~~ C
```

</details>

A three-by-three drawing can hide two different order contracts. I use the exact [demo](../06-searching-algorithms/src/main/java/atlas/searching/MatrixOrderSearchDemo.java) output to check what each comparison removes. Coordinates are zero-based. The trace methods record observations only; they do not change the input.

## Reading order, target 18

The matrix is `[[2,5,9],[12,14,18],[23,28,31]]`. Every next row starts above the previous end, so virtual binary search is valid.

1. Active `[0,9)`. Middle 4 is `(1,1)=14`. Keep `[5,9)`.
2. Active `[5,9)`. Middle 7 is `(2,1)=28`. Keep `[5,7)`.
3. Active `[5,7)`. Middle 6 is `(2,0)=23`. Keep `[5,6)`.
4. Active `[5,6)`. Middle 5 is `(1,2)=18`. Return `(1,2)`.

At the second probe, setting high to middle-1 would mix inclusive bounds into a half-open invariant. At the first probe, setting low to middlecould fail to progress on a one-cell interval. Derive the update from what the comparison proved, not from a remembered loop shape.

For absent target 19, the first three probes match this trace. At offset 5 value 18 is too small, low becomes 6 and equals high. No interval remains. A success and an absence can share almost all their probes.

## Overlapping ranges, target 11

Use `[[2,5,9],[4,8,13],[7,11,16]]`. Row 0 ends 9 but row 1 starts 4. Flattened order is invalid.

1. Corner `(0,2)=9`. Remove row 0. Keep rows 1..2 and columns 0..2.
2. Corner `(1,2)=13`. Remove column 2. Keep rows 1..2 and columns 0..1.
3. Corner `(1,1)=8`. Remove row 1. Keep row 2 and columns 0..1.
4. Corner `(2,1)=11`. Found. No further side is removed.

The first comparison does not prove anything about row 1 column 0 other than its own row/column promises. The candidate rectangle states exactly which cells remain possible. Do not discard a diagonal region without deriving it.

## A deliberately invalid binary-search promise

For `[[1,4,7],[2,5,8]]`, target 4 is at (0,1). A virtual midpoint 3 reads 2 and discards offsets 0..3, incorrectly removing the target. Later probes 8 and 5 cannot recover it. This is expected behavior outside the binary method's documented precondition, not evidence that midpoint arithmetic is broken. The checked ROW_MAJOR snapshot rejects that boundary before a query. The ROW_AND_COLUMN snapshot accepts it and staircase finds 4.

## What preparation changes

Create a checked snapshot of `[[1,4,7],[2,5,8]]` using ROW_AND_COLUMN. After it returns, change the caller's first row value or replace an entire row with null. The snapshot still returns the original values. The tests verify that difference. A borrowed view still refers to the caller's rows and has no such guarantee. It must not be used while row shapes or order change.

The compiled demo prints the two successful coordinates, four FlatProbe records, four CornerProbe records and count 3. Full tests also verify unsuccessful searches and bounds. A trace uses stored memory proportional to its probes, unlike plain membership. The [comparison](../comparisons/searching-matrix-query-and-preparation.md) keeps those costs separate.
