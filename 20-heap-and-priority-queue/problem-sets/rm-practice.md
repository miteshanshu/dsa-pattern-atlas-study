[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: the cheapest joins, and the smallest value first

The connect-ropes problem itself is premium on the judge, so this row practices its reading on two free problems that both take the smallest values first: one joins the two smallest values each operation, and one raises the smallest value each operation.

## 3066. Minimum Operations to Exceed Threshold Value II

Medium. One operation removes the two smallest values and puts back twice the smaller plus the larger, and the work is done when every value is at least k. A min heap gives the two smallest in two reads, and the combined value is never smaller than either of them.

- Take the values 2, 11, 10, 1, 3 with a k of 10, where the answer is two operations.
- Then 1, 1, 2, 4, 9 with a k of 20, where the answer is four.
- Then say why the loop stops as soon as the smallest value reaches k.

## 2233. Maximum Product After K Increments

Medium. Each operation adds one to one value, and the product is wanted after at most k operations. An increment is worth most on the smallest value, so a min heap gives the value to raise, and the budget is spent level by level rather than one at a time.

- Take 0 and 4 with five operations, where the answer is 20.
- Then 6, 3, 3, 2 with two operations, where the answer is 216.
- Then say why levelling the smallest values up to the next one is the same as k single increments.

## The order to try them

1. Read [why the two shortest are the cheapest pair](../explanations/rm-cheapest.md) and write the join loop from memory.
2. Solve 3066, then say what the loop condition has to be.
3. Read [the reading without a heap](../explanations/rm-queues.md), then solve 2233.
4. Come back to [the row](../notes/17-minimum-cost-to-connect-ropes.md) and say which reading each problem needs.

![Diagram: the practice route](../diagrams/rm-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[3066 joins the two smallest] --> B[2233 raises the smallest]
  B[2233 raises the smallest] --> C[Both take the smallest first]
```

</details>

## Where to read next

- [Minimum Operations to Exceed Threshold Value II](../solutions/minimum-operations-to-exceed-threshold-value-ii-3066.md)
- [Maximum Product After K Increments](../solutions/maximum-product-after-k-increments-2233.md)
- [The guide this row writes](../../patterns/min-heap-greedy-merge.md)
