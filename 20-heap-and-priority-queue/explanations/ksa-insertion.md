[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The reading without a heap

## The same fact, read from the other side

The heap reading says that nothing further ahead can be smaller than the window's front. The insertion reading says that a value never has to travel more than k places to reach its home. Both come from the same assumption, and the second one turns into a loop that stops early: walk a value back while its left neighbour is larger, but never more than k steps.

## What happens in a round

| Moment | What happens | Cost |
| --- | --- | --- |
| a value is taken | it starts at its own place | nothing |
| the neighbour is larger | the two are swapped | one swap |
| k steps have been made | the walk stops | nothing |

That early stop is what keeps the reading linear in the number of values times k, and it is also what makes it safe: a value that has not found its place within k steps would contradict the assumption about the input.

## When it is worth it

When k is tiny, the insertion reading is a handful of comparisons per value and needs no heap at all. When k grows towards the number of values, the heap reading is the one to use, because the logarithm grows far more slowly than k.

On the lesson values 3, 4, 2, 6, 5, 8 with a k of two the insertion reading made 7 comparisons and 3 swaps, and on the already sorted 1 to 5 it made 4 comparisons and no swap at all, because every value was already behind a smaller neighbour.

![Diagram: walk back, but only k steps](../diagrams/ksa-insertion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Take the next value] --> B[Walk it back while the neighbour is larger]
  B[Walk it back while the neighbour is larger] --> C[Stop after k steps]
  C[Stop after k steps] --> D[The assumption says it is home]
```

</details>

## Where to read next

- [Why the window is k plus one](ksa-window.md)
- [Heap, insertion or a full sort](../comparisons/ksa-forms.md)
- [The row that teaches the reading](../notes/18-sort-k-sorted-array.md)
