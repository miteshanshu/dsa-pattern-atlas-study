[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: a heap of k that drops its smallest, and one that drops its largest

Both problems keep a heap of exactly k values and remove one whenever a new value arrives. The first drops the smallest, the second the largest.

## 2542. Maximum Subsequence Score

Medium. Sort the pairs by the second array downwards, so the pair being considered always has the smallest second value of the set. A min heap of the k largest first values keeps the sum as large as it can be, and the smallest of the heap leaves as soon as a better value arrives.

- Answer the firsts 1, 3, 3, 2 with the seconds 2, 1, 3, 4 and k of three, and check 12.
- Then the firsts 4, 2, 3, 1, 1 with the seconds 7, 5, 10, 9, 6 and k of one, and check 30.
- Then say why the heap holds the largest first values and not the smallest.

## 857. Minimum Cost to Hire K Workers

Hard. Sort the workers by wage per unit of quality, so the worker being considered sets the rate. A max heap of the k smallest qualities keeps the total quality as small as it can be, and the largest quality leaves when a cheaper one arrives.

- Answer the qualities 10, 20, 5 with the wages 70, 50, 30 and k of two, and check 105.
- Then the qualities 3, 1, 10, 10, 1 with the wages 4, 8, 2, 2, 7 and k of three.
- Then one worker, where the answer is the cheapest wage.

## The order to try them

1. Read [why the last value fills the hole](../explanations/dl-move.md) and write the removal from memory.
2. Solve 2542, then say which end of the heap leaves and why.
3. Solve 857, then say why the direction of the heap is the other way round.
4. Come back to [the row](../notes/04-heap-deletion.md) and write the push and the removal side by side.

![Diagram: the practice route](../diagrams/dl-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[2542 keeps k values and drops the smallest] --> B[The sum stays as large as it can]
  B --> C[857 keeps k qualities and drops the largest]
  C --> D[The total quality stays as small as it can]
```

</details>

## Where to read next

- [Maximum Subsequence Score](../solutions/maximum-subsequence-score-2542.md)
- [Minimum Cost to Hire K Workers](../solutions/minimum-cost-to-hire-k-workers-857.md)
- [The guide this row writes](../../patterns/sift-down.md)
