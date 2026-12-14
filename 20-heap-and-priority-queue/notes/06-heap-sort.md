[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 6. Heap Sort

## The problem in one line

Build a max heap over the whole array, then swap the top value to the end and repair the shorter heap, which puts one more value in its final place each time.

## The two phases

The build is the pass from the previous row, and the extraction is the move from the row before it. Together they sort the array in place, with no second array and no recursion.

| Phase | What it does | Work |
| --- | --- | --- |
| Build | repairs half the array from the bottom up | bounded by the count |
| Extract | swaps the top to the end, then repairs the root | one path down, per value |

## The extraction on seven values

The heap is 80, 70, 60, 50, 40, 30, 20 from the build. The top value 80 goes to the last place, the value 20 comes to the root, and the repair walks it down over the six values that are still a heap. After six extractions the array reads 20, 30, 40, 50, 60, 70, 80.

| Array | Build | Extract |
| --- | --- | --- |
| 80, 70, 60, 50, 40, 30, 20 | 6 comparisons, 0 swaps | 12 comparisons, 11 swaps |
| 50, 30, 70, 20, 40, 60, 80 | 8 comparisons, 4 swaps | 10 comparisons, 11 swaps |
| 20, 30, 40, 50, 60, 70, 80 | 8 comparisons, 4 swaps | 13 comparisons, 12 swaps |

The descending array is already a max heap, so its build swaps nothing at all. The ascending array is a min heap, so its build has to move values down and its extraction meets values that travel furthest, which makes it the most expensive of the three.

## The code

```java
public HeapSort sort() {
    for (int i = firstRepairIndex(); i >= 0; i--) {
        siftDown(i, data.length, true);
    }
    for (int end = data.length - 1; end > 0; end--) {
        int held = data[0];
        data[0] = data[end];
        data[end] = held;
        extractionSwaps++;
        siftDown(0, end, false);
    }
    return this;
}
```

The second loop shrinks by one each time, so the values already placed at the back are never read again, and that is what makes the sort in place.

## What it costs

On a thousand random values the build made 1928 comparisons and 787 swaps, and the extraction made 15030 comparisons and 8360 swaps, for 16958 comparisons in all. Twice the count times the logarithm of the count is 19931, so the total sits under the bound.

![Diagram: build the heap, then take the top](../diagrams/06-heap-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Build a max heap over the whole array] --> B[The largest value is at the top]
  B --> C[Swap it with the last value of the heap]
  C --> D[That value is now in its final place]
  D --> E[Repair the root over the shorter heap]
  E --> F[Repeat until one value is left]
```

</details>

## Where to read next

- [Why the two phases fit together](../explanations/hs-two-phases.md)
- [What the sort costs](../explanations/hs-cost.md)
- [Heap sort or another sort](../comparisons/hs-forms.md)
- [The ledger of this row](../worked-examples/hs-ledger.md)
- [Practice route](../problem-sets/hs-practice.md)
- [The guide this row writes](../../patterns/heap-sort.md)
