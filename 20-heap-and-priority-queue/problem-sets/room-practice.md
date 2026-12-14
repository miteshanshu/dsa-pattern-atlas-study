[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: the shortest interval over a query, and the seats on a route

Meeting Rooms II itself is premium, so this row practices the reading on two free problems where a sort fixes the order of the intervals and a heap holds the ones that are still open.

## 1851. Minimum Interval to Include Each Query

Hard. For every query, the answer is the size of the smallest interval that contains it. Sorting the intervals by their left end and answering the queries in increasing order means a pointer pushes every interval whose left end has been reached, and a min heap keyed by size holds the open ones.

- Take the intervals 1 to 4, 2 to 4, 3 to 6 and 4 to 4 with the queries 2, 3, 4 and 5, where the answers are 3, 3, 1 and 4.
- Then the intervals 2 to 3, 2 to 5, 1 to 8 and 20 to 25 with the queries 2, 19, 5 and 22, where the answers are 2, -1, 4 and 6.
- Then say why an interval that ends before the query is taken off the heap rather than kept.

## 1094. Car Pooling

Medium. Every trip picks up passengers at one place and drops them at another, and passengers leave before new ones board at the same place. Sorting by pick-up and keeping a min heap of drop-off places lets each trip leave the car before the next one boards.

- Take the trips of 2 passengers from 1 to 5 and 3 passengers from 3 to 7 with a capacity of 4, where the answer is false.
- Then the same trips with a capacity of 5, where the answer is true.
- Then say why the drop-off is compared with the pick-up place rather than the other way round.

## The order to try them

1. Read [why the peak is the answer](../explanations/room-peak.md) and write the free and take loop from memory.
2. Solve 1851, then say what the heap is keyed by and why the size comes first.
3. Read [the reading without a heap](../explanations/room-sweep.md), then solve 1094.
4. Come back to [the row](../notes/21-meeting-rooms-ii.md) and say what all three problems have in common.

![Diagram: the practice route](../diagrams/room-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[1851 sorts intervals by left end] --> B[1094 sorts trips by pick-up]
  B[1094 sorts trips by pick-up] --> C[Both keep a heap of what is still open]
```

</details>

## Where to read next

- [Minimum Interval to Include Each Query](../solutions/minimum-interval-to-include-each-query-1851.md)
- [Car Pooling](../solutions/car-pooling-1094.md)
- [The guide this row writes](../../patterns/min-heap-interval-sorting.md)
