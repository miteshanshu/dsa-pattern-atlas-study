[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why the two phases fit together

## What the swap leaves behind

The heap rule says the top value is the largest of the heap, so its final place is the last place of the heap. Swapping it with the value that sits there puts the largest value where it belongs and moves one value to the top, where it may break the rule.

Nothing else is broken. Every other node still has a parent that is no smaller than it, because the two swapped positions were the root and the last leaf, and the last leaf had no children. One repair from the root over the shorter heap restores the rule.

## Why the sorted tail is never read again

The heap now ends one place earlier. The value placed at the back is the largest of the values that are still in the heap, so it is smaller than or equal to every value placed after it. Each pass grows that tail by one and shrinks the heap by one, and after the last pass only one value is left, which is the smallest and needs no work.

| Pass | Heap size | Values placed |
| --- | --- | --- |
| first | 7 | 1 |
| third | 5 | 3 |
| last | 1 | 6 |

## Why a max heap gives an ascending array

The top of a max heap is the largest value, so the first value taken out is the largest and it lands at the very end. A min heap does the same in the other direction: its top is the smallest, so the array comes out from largest to smallest. The two readings are the same sort read backwards, and the chapter uses the max heap because ascending order is what the practice problems want.

![Diagram: the tail grows while the heap shrinks](../diagrams/hs-two-phases.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The top is the largest of the heap] --> B[Swap it with the last value of the heap]
  B --> C[The largest value is now in its final place]
  C --> D[Only the root can break the rule]
  D --> E[Repair the root over the shorter heap]
  E --> F[The sorted tail is never read again]
```

</details>

## Where to read next

- [What the sort costs](hs-cost.md)
- [Heap sort or another sort](../comparisons/hs-forms.md)
- [The row that teaches the sort](../notes/06-heap-sort.md)
