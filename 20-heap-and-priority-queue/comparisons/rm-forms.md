[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Heap, two queues or a re-sort

## Three readings of the same plan

| Reading | Keeps | Work |
| --- | --- | --- |
| a min heap | the ropes, shortest at the front | joins times log ropes |
| two queues after a sort | the unjoined and the joined ropes | sorting, then one pass |
| a re-sort each round | the ropes in an array | joins times the ropes |

All three charge the same total on every input they were tried on, because all three join the two shortest ropes available at each round. What differs is what they pay to find those two ropes.

## When each one wins

The heap is the one to reach for when the ropes arrive over time, when the pool changes for reasons other than the joins, or when the answer needs the order of the joins rather than the total.

The two queues are the one to reach for when every rope is in hand at the start, because one sort replaces every heap operation and the round itself becomes two comparisons.

The re-sort is the one to reach for when the number of ropes is tiny, since sorting a handful of values costs less than the machinery of either of the others. It is also the reading to write down first, because it makes the greedy obvious: sort, join the first two, put the sum back, sort again.

## What they cost on the lesson runs

On the four ropes 4, 3, 2, 6 all three charge 29, and on the five ropes 1, 2, 3, 4, 5 all three charge 33. On a thousand ropes the heap and the two queues both charge 484711, and the re-sort pays for its simplicity with a thousand sorts.

![Diagram: three readings, one total](../diagrams/rm-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The heap finds the two shortest] --> B[Two queues read them from the fronts]
  B[Two queues read them from the fronts] --> C[A re-sort finds them again each round]
  C[A re-sort finds them again each round] --> D[All three charge the same total]
```

</details>

## Where to read next

- [Why the two shortest are the cheapest pair](../explanations/rm-cheapest.md)
- [The reading without a heap](../explanations/rm-queues.md)
- [The row that teaches the reading](../notes/17-minimum-cost-to-connect-ropes.md)
