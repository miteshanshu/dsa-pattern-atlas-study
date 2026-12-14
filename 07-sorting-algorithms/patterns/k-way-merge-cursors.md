# K-way merge with source cursors

[Sorting chapter](../README.md) · [Repository root](../../README.md)

## Central idea and purpose

A cursor names the first occurrence not consumed from one source. K-way merge coordinates those cursors so that each emitted value advances exactly one source. The pattern is about source order and progress. A heap is one way to select the next cursor.

## Recognition and preconditions

Use it when each source is non-decreasing and the desired output combines all occurrences or an ordered prefix. Cursors need a current value, an exhausted test, and a successor. Inputs are static during this merge. If a source is unsorted or changes while merging, a cursor no longer proves that its head is the smallest remaining value.

![Diagram: k-way-merge-cursors](../diagrams/k-way-merge-cursors.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A = 2, 5; B empty; C = 1, 2, 9<br/>Cursors 0, 0, 0"] --> B["Choose C0 = 1<br/>Cursors become 0, 0, 1"]
 B --> C["A0 = 2 ties C1 = 2<br/>Earlier row A wins"]
 C --> D["Choose C1 = 2, then A1 = 5<br/>Only chosen cursors move"]
 D --> E["Choose C2 = 9, all exhausted<br/>Result 1, 2, 2, 5, 9"]
```

</details>

## Template implementation, scanning current heads

The scan method keeps one index per supplied row. Its O(k) selection per output makes the repeated work obvious. `checkedLength` is the library's null/order/total-length validation. The complete independent source is [SortedSources.java](../src/main/java/atlas/sorting/SortedSources.java).

```java
    public static int[] scanHeads(int[][] rows) {
        int[] result = new int[checkedLength(rows)];
        int[] positions = new int[rows.length];
        for (int write = 0; write < result.length; write++) {
            int best = -1;
            for (int r = 0; r < rows.length; r++) {
                if (positions[r] < rows[r].length && (best < 0
                        || rows[r][positions[r]] < rows[best][positions[best]])) best = r;
            }
            result[write] = rows[best][positions[best]++];
        }
        return result;
    }
```

## Example and detailed working

Rows A=[2,5], B=[], C=[1,2,9] start with cursor positions [0,0,0]. Scan chooses C0=1, then positions become [0,0,1]. A0=2 and C1=2 tie, so the smaller row index A wins. Positions become [1,0,1]. C1=2 wins next, then A1=5, then C2=9. The final positions [2,0,3] equal the row lengths. Empty B was already exhausted.

The scan and heap versions use the same eligibility invariant. Only selection changes. Replacing a scan with a heap removes repeated comparisons against inactive or nonwinning rows.

## Correctness and termination

Before each iteration, each cursor marks the smallest value left in its source. Selecting the minimum cursor cannot skip a smaller hidden value. Appending it preserves order and all previous outputs. Increasing that cursor by one consumes exactly one occurrence. The total remaining count falls by one, so N outputs terminate.

## Complexity

The reference checks rows in O(k+N), allocates k cursor indices, and scans all k rows for each of N outputs. Total is O(k+Nk), with O(k) cursors and O(N) output. A heap changes selection to O(log(1+r)), yielding O(k+N log(1+r)). The number of supplied rows and active rows differ when many rows are empty.

## Variants and ownership

Array cursors store integer columns. Linked-list cursors hold a node, and the successor is node.next. A copying list solution creates new output nodes and keeps input links unchanged. A relinking solution has a different ownership contract and needs acyclic disjoint inputs to avoid shared-node problems. Pair-sum cursors store two indices and compute a long key.

The library returns fresh arrays, including the single-row case. Aliased input row objects are allowed because nothing is changed. Each row occurrence remains logically distinct, so two references to the same row contribute its values twice.

## Mistakes and failure cases

Do not advance all cursors after one output. Do not use -1 as a value sentinel when negative values are legal. The scan uses best=-1 as an index state, not a data value. Do not assume nonempty input. A cyclic linked source never exhausts and is outside the list practice contract. Do not confuse independent algorithm alternatives with consecutive merge stages.

## Practice and related patterns

Start with [Easy 88](../problem-sets/multiway-practice.md), where two cursors fill backwards. Then use the same cursor idea for [Medium 373 and Hard 23](../problem-sets/multiway-practice.md). Compare [one-head heap](one-head-per-source.md), [heap versus rounds](../../comparisons/frontier-heap-vs-merge-rounds.md), and [the complete row note](../notes/13-merge-k-sorted-arrays.md).

## Revision questions

Can a cursor move backwards? Not in this sorted merge. Why preserve coordinates? They identify exactly which source advances. Does one cursor per row imply O(k) total memory? No, returned output still stores N values.
