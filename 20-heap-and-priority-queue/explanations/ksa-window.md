[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why the window is k plus one

## The smallest value cannot be hiding further ahead

If every value is at most k places from where it belongs, then a value that belongs at position i is somewhere in positions i minus k to i plus k. So when the reader has seen the first k plus one values, nothing that comes later can be smaller than the smallest of those: a later value belongs at a position at least k plus one ahead, and would have to be more than k places from home to be smaller.

That is why the window holds exactly k plus one values. One fewer and the front might still be beaten by the next value; one more and the reading is doing work the assumption has already made unnecessary.

## What happens in a round

| Moment | What happens | Cost |
| --- | --- | --- |
| a value arrives | it goes into the heap | a walk up |
| the window is full | the front is written out | a walk down |
| the input ends | the rest of the heap drains in order | one walk down each |

The drain at the end is not an extra idea: the same argument holds for the last k values, whose successors never arrive, so the heap is simply emptied in order.

## The lesson run by hand

For the values 3, 4, 2, 6, 5, 8 with a k of two, the first three values fill the window and 2 is written out. Then 6 arrives, 3 is written out, then 5 arrives, 4 is written out, and the drain gives 5, 6 and 8. The output is 2, 3, 4, 5, 6, 8, which is the sorted order, and the window never held more than three values.

![Diagram: k plus one is exactly enough](../diagrams/ksa-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A value sits within k of its home] --> B[So nothing later beats the window front]
  B[So nothing later beats the window front] --> C[Hold exactly k plus one values]
  C[Hold exactly k plus one values] --> D[Drain the window at the end]
```

</details>

## Where to read next

- [The reading without a heap](ksa-insertion.md)
- [Heap, insertion or a full sort](../comparisons/ksa-forms.md)
- [The row that teaches the reading](../notes/18-sort-k-sorted-array.md)
