[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 5. Build Heap

## The problem in one line

The second half of an array is already a set of heaps of one, so repairing the nodes before it from the last to the first builds the whole heap in one pass.

## Why the bottom half needs no work

The children of index i are at 2i+1 and 2i+2, so a node has a child only while that index is inside the array. For an array of n values the last node with a child is at n/2-1, which means every index after it is a leaf, and a leaf on its own already obeys the rule.

| Array | First index with a child | Nodes repaired |
| --- | --- | --- |
| Seven values | 2 | 3 |
| Two values | 0 | 1 |
| One value | none | 0 |
| Empty | none | 0 |

## The pass on the lesson arrays

| Array | After the build | Repairs | Comparisons | Swaps |
| --- | --- | --- | --- | --- |
| 80, 70, 60, 50, 40, 30, 20 | 20, 40, 30, 50, 70, 80, 60 | 3 | 8 | 4 |
| 50, 30, 70, 20, 40, 60, 80 | 20, 30, 60, 50, 40, 70, 80 | 3 | 8 | 4 |
| 3, 2 | 2, 3 | 1 | 1 | 1 |
| 7 | 7 | 0 | 0 | 0 |

The two arrays look very different and cost exactly the same, because the work depends on the shape of the tree rather than on the order of the values. A build on a heap changes nothing at all: the second build of the same array makes six comparisons and no swap.

## The code

```java
public HeapBuild buildBottomUp() {
    comparisons = 0;
    swaps = 0;
    repairs = 0;
    for (int i = firstRepairIndex(); i >= 0; i--) {
        repairs++;
        siftDown(i);
    }
    return this;
}
```

The loop runs backwards, which is the whole trick: by the time a node is repaired, both of its subtrees have already been repaired, so the repair meets only heaps and one pass is enough.

## What it costs

| Reading | Work on a thousand random values |
| --- | --- |
| The bottom-up build | 1878 comparisons and 741 swaps |
| Pushing every value | 2244 comparisons and 1249 swaps |

The build repairs half the nodes and most of them are near the bottom, where a repair is one or two levels deep, so the total work is bounded by the count rather than by the count times the logarithm.

![Diagram: one pass from the last node with a child](../diagrams/05-build-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The second half of the array holds only leaves] --> B[So each of those nodes is already a heap]
  B --> C[Repair the nodes before them, last first]
  C --> D[Every repair meets subtrees that are heaps]
  D --> E[One pass builds the whole array]
```

</details>

## Where to read next

- [Why the bottom half is already done](../explanations/bh-half.md)
- [What the build costs](../explanations/bh-cost.md)
- [A build or a push for every value](../comparisons/bh-forms.md)
- [The ledger of this row](../worked-examples/bh-ledger.md)
- [Practice route](../problem-sets/bh-practice.md)
- [The guide this row writes](../../patterns/bottom-up-heapify.md)
