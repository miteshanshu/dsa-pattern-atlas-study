[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 17. Minimum Cost to Connect Ropes

## The problem in one line

Joining two ropes costs their lengths, so the cheapest plan joins the two shortest ropes first every time, and the total is the least because every rope is paid for once per join it takes part in.

## The two readings

| Reading | Keeps | Work |
| --- | --- | --- |
| a min heap of lengths | the ropes, shortest at the front | joins times log ropes |
| two queues after a sort | the unjoined ropes and the joined ones | sorting, then one pass |

The heap reading takes the two shortest ropes, pays their sum, and pushes the sum back, so the next round sees the joined rope as a rope. The two-queue reading sorts the ropes once and then keeps two increasing queues, the ropes not yet joined and the ropes already joined, and takes the two shortest from their fronts.

## On the lesson runs

| Ropes | Cost |
| --- | --- |
| 4, 3, 2, 6 | 29 |
| 1, 2, 3, 4, 5 | 33 |
| 8, 4, 6, 12 | 58 |
| 5, 5 | 10 |
| 10 | 0 |

| Ropes | Merges | Pops |
| --- | --- | --- |
| 4, 3, 2, 6 | 3 | 6 |
| 1, 2, 3, 4, 5 | 4 | 8 |
| 8, 4, 6, 12 | 3 | 6 |
| 5, 5 | 1 | 2 |

A pop is one rope taken off the heap. The number of joins is always one fewer than the number of ropes, and the pushes are the joins whose result goes back into the heap, which is every join but the last.

## The code

```java
        while (heap.size() > 1) {
            long first = heap.poll();
            long second = heap.poll();
            pops += 2;
            long joined = first + second;
            cost += joined;
            merges++;
```

The loop is the whole reading: two reads give the two shortest ropes, one addition is what the join costs, and the result goes back so it can be joined again.

## What it costs

The heap holds one entry per rope, and there are one fewer joins than ropes, so the whole plan costs the number of ropes times the logarithm of the number of ropes. The two-queue reading pays a sort once and then one pass with two fronts. On a thousand ropes the heap reading made 999 joins, 1998 pops and 998 pushes, and both readings charged the same 484711.

![Diagram: the two shortest joined first](../diagrams/17-minimum-cost-to-connect-ropes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Joining two ropes costs their lengths] --> B[The two shortest are cheapest to join now]
  B[The two shortest are cheapest to join now] --> C[Pay their sum and push it back]
  C[Pay their sum and push it back] --> D[Every rope is paid once per join it is in]
```

</details>

## Where to read next

- [Why the two shortest are the cheapest pair](../explanations/rm-cheapest.md)
- [The reading without a heap](../explanations/rm-queues.md)
- [Heap, two queues or a re-sort](../comparisons/rm-forms.md)
- [The ledger of this row](../worked-examples/rm-ledger.md)
- [Practice route](../problem-sets/rm-practice.md)
- [The guide this row writes](../../patterns/min-heap-greedy-merge.md)
