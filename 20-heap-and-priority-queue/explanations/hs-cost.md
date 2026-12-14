[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# What the sort costs

## Two phases, two shapes of work

The build is the linear pass from the previous row. The extraction is not: every value taken off the top may need a repair that walks the whole height, so the extraction costs the count times the logarithm in the worst case.

| Phase | On a thousand values | Shape |
| --- | --- | --- |
| Build | 1928 comparisons, 787 swaps | bounded by the count |
| Extraction | 15030 comparisons, 8360 swaps | the count times the height |
| Both | 16958 comparisons, 9147 swaps | the extraction decides it |

Twice the count times the logarithm of the count is 19931 for a thousand values, and the measured total stays under it because most values do not walk the full height.

## The order of the input changes the build, not the extraction

| Array | Build | Extraction |
| --- | --- | --- |
| descending | 6 comparisons, 0 swaps | 12 comparisons, 11 swaps |
| mixed | 8 comparisons, 4 swaps | 10 comparisons, 11 swaps |
| ascending | 8 comparisons, 4 swaps | 13 comparisons, 12 swaps |

The descending array is already a max heap, so the build swaps nothing. The ascending array is a min heap, so the build moves values down and the extraction meets values that travel furthest, which makes the sorted array the worst of the three on seven values. Neither order gets near a quadratic count: the two phases bound the work whatever the order.

## What it does not need

The sort asks for no second array and no recursion, so its extra space is a handful of variables. That is the property it is chosen for, and it is paid for in comparisons: a merge sort of the same thousand values would use more space and fewer comparisons.

![Diagram: the build is linear, the extraction is not](../diagrams/hs-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The build repairs half the array once] --> B[So the build is bounded by the count]
  B --> C[Each extraction may walk the whole height]
  C --> D[So the extraction is the count times the height]
  D --> E[On a thousand values the total is 16958 comparisons]
```

</details>

## Where to read next

- [Why the two phases fit together](hs-two-phases.md)
- [Heap sort or another sort](../comparisons/hs-forms.md)
- [The ledger of this row](../worked-examples/hs-ledger.md)
