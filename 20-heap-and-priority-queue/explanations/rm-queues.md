[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The reading without a heap

## A sort and two fronts

If the ropes are sorted once, the two shortest ropes still unjoined are either the front of the unjoined list or the front of the joined list, because the joined rope is the sum of two ropes and is never shorter than either of them. So the joined list stays increasing on its own, and both fronts can be compared in constant time.

That gives a reading with no heap at all: sort once, keep the unjoined ropes in one queue and the joined ropes in another, and each round take the two shortest of the two fronts. The cost is the same, because the pairs are the same.

## What happens in a round

| Moment | What happens | Cost |
| --- | --- | --- |
| compare the fronts | the shortest of the two queues is taken | one comparison |
| compare again | the second shortest is taken | one comparison |
| join and enqueue | the sum goes to the back of the joined queue | one write |

The joined queue is increasing because the sums are taken from the two shortest available ropes, which never decrease. That is the only fact the reading needs, and it is why the sorted order never has to be repaired.

## When it is worth it

The heap reading costs a logarithm per read, and the two-queue reading costs a sort once and nothing per read. On a thousand ropes the two readings charge the same total, and the two-queue reading avoids a thousand heap operations in exchange for one sort.

The catch is that the two-queue reading needs every rope in hand before it starts. When the ropes arrive over time, or when a join produces something that has to be joined again before the next rope arrives, the heap is the reading that still works.

![Diagram: two fronts, one comparison each](../diagrams/rm-queues.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the ropes once] --> B[Keep unjoined and joined queues]
  B[Keep unjoined and joined queues] --> C[Take the two shortest fronts]
  C[Take the two shortest fronts] --> D[The joined queue stays increasing]
```

</details>

## Where to read next

- [Why the two shortest are the cheapest pair](rm-cheapest.md)
- [Heap, two queues or a re-sort](../comparisons/rm-forms.md)
- [The row that teaches the reading](../notes/17-minimum-cost-to-connect-ropes.md)
