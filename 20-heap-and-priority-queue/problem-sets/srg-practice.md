[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: the frontier of candidates, and the smallest free chair

The smallest range problem itself is the row reading in its purest form, so this row practices it on two free problems where a heap holds the candidates that are still in play and a running value decides what happens next.

## 2462. Total Cost to Hire K Workers

Medium. Each session may take only the cheapest of the first or last candidates workers still available, breaking a tie by the smaller index. Two min heaps hold the candidates at the two ends, and a session takes the cheaper front and refills that side.

- Take the costs 17, 12, 10, 2, 7, 2, 11, 20, 8 with k of three and four candidates, where the total is 11.
- Then the costs 1, 2, 4, 1 with k of three and three candidates, where the total is 4.
- Then say why the tie has to go to the smaller index.

## 1942. The Number of the Smallest Unoccupied Chair

Medium. Every friend takes the smallest free chair, and chairs are freed at the moment their friend leaves. Friends are met in order of arrival, a heap keyed by leaving time frees chairs, and a heap of free chair numbers gives the smallest one.

- Take the times 1 to 4, 2 to 3 and 4 to 6 with friend one as the target, where the chair is 1.
- Then the times 3 to 10, 1 to 5 and 2 to 6 with friend zero as the target, where the chair is 2.
- Then say why a friend leaving at the same moment another arrives frees the chair in time.

## The order to try them

1. Read [why the running maximum is needed](../explanations/srg-window.md) and write the measure and advance loop from memory.
2. Solve 2462, then say what the two heaps hold and when a side refills.
3. Read [the reading without a heap](../explanations/srg-sweep.md), then solve 1942.
4. Come back to [the row](../notes/19-smallest-range-covering-k-lists.md) and say what all three problems have in common.

![Diagram: the practice route](../diagrams/srg-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[2462 takes the cheaper end] --> B[1942 frees chairs and takes the smallest]
  B[1942 frees chairs and takes the smallest] --> C[Both keep a heap at the frontier]
```

</details>

## Where to read next

- [Total Cost to Hire K Workers](../solutions/total-cost-to-hire-k-workers-2462.md)
- [The Number of the Smallest Unoccupied Chair](../solutions/the-number-of-the-smallest-unoccupied-chair-1942.md)
- [The guide this row writes](../../patterns/min-heap-running-maximum.md)
