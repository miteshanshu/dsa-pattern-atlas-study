[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# What a push costs

## One comparison per level

A push compares the new value with one parent per level, so the work is the number of levels it climbs. The height of a complete tree with n values is the logarithm of n, so a push costs at most that many comparisons and swaps.

| Reading | Comparisons | Swaps |
| --- | --- | --- |
| A value that stays put | 1 | 0 |
| A value that climbs two levels | 2 | 2 |
| The smallest value in a heap of seven | 3 | 3 |
| The smallest value in a heap of a thousand | 10 | 10 |

The last two rows are the same shape at different sizes: every doubling of the count adds one comparison.

## The array that grows

The heap is held in an array, and an array has a fixed length, so a push that arrives when the array is full copies the values into an array twice the size. The copy costs the count, but it happens after 1, 2, 4, 8 and so on pushes, so the average cost of a push stays constant.

| Event | Cost |
| --- | --- |
| A push into a heap with room | the logarithm of the count |
| A push that fills the array | the count, then twice the room |
| The average over many pushes | a constant, because the copies get rarer |

## What the growth does not change

The order of the values is untouched by a copy, because the copy keeps every index where it was. The shape is complete before and after, so the invariant survives the growth without a single comparison.

![Diagram: the logarithm and the copy](../diagrams/in-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A push makes one comparison per level] --> B[The height is the logarithm of the count]
  B --> C[The array doubles when it fills]
  C --> D[So a push costs the logarithm in time]
  D --> E[And nothing extra in space]
```

</details>

## Where to read next

- [Why the walk goes up](in-up.md)
- [Insert, remove or build](../comparisons/in-forms.md)
- [The ledger of this row](../worked-examples/in-ledger.md)
