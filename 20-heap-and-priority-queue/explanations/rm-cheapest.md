[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why the two shortest are the cheapest pair

## Every rope is paid for once per join it takes part in

A rope that is joined early takes part in more joins than one joined late, because the rope it becomes is joined again. So the cost of a rope is its length times the number of joins it is inside, and the plan that keeps the total small puts the shortest ropes deepest in the tree of joins and the longest ropes nearest the top.

That is exactly what joining the two shortest ropes every round does: the two ropes that go in first are the two that will be inside the most joins, and they are the two cheapest to pay for repeatedly. The joined rope goes back into the pool, because it is a rope now and whatever it joins next pays for it again.

## What happens in a round

| Moment | What happens | Cost |
| --- | --- | --- |
| read the front | the shortest rope comes off | one heap read |
| read the front again | the second shortest comes off | one heap read |
| join them | their lengths are added | that sum |
| push it back | the joined rope re-enters the pool | one heap write |

Two joins of two ropes each give one rope, so a plan over n ropes makes n minus one joins, whatever order it takes them in. The order is the only thing that changes the total.

## The lesson run by hand

For the ropes 4, 3, 2, 6 the two shortest are 2 and 3, which join for 5. The pool is now 4, 5, 6, so 4 and 5 join for 9, and the pool is 6, 9, so the last join costs 15. The total is 5 plus 9 plus 15, which is 29. Joining 4 and 3 first would have cost 7 and put a longer rope deeper, which is why the greedy never does it.

![Diagram: the shortest ropes go deepest](../diagrams/rm-cheapest.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[An early join pays for its rope again] --> B[So short ropes go deepest]
  B[So short ropes go deepest] --> C[Take the two shortest each round]
  C[Take the two shortest each round] --> D[Push the join back into the pool]
```

</details>

## Where to read next

- [The reading without a heap](rm-queues.md)
- [Heap, two queues or a re-sort](../comparisons/rm-forms.md)
- [The row that teaches the reading](../notes/17-minimum-cost-to-connect-ropes.md)
