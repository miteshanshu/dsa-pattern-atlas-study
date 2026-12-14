[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: the largest value halved, and the smallest value multiplied

Both problems read one value from the front of a heap, change it, and put it back. The first takes the largest, the second the smallest.

## 2208. Minimum Operations to Halve Array Sum

Medium. Halving the largest value removes the most per operation, so a max heap of the values gives the one to halve, and the half goes back for the next round. The total removed only has to be tracked as a running sum.

- Answer the values 5, 19, 8 and 1, and check that the answer is 3.
- Then the values 3, 8 and 20, which also answer 3.
- Then a single value, where one operation is enough.

## 3264. Final Array State After K Multiplication Operations I

Easy. The smallest value is found again after every operation, so a min heap of the value and its index gives it in constant time. The tie is broken by the index, because the statement takes the first of equal values.

- Answer 2, 1, 3, 5, 6 with five rounds and a multiplier of 2, and check 8, 4, 6, 5, 6.
- Then 1, 2 with three rounds and a multiplier of 4.
- Then two equal values with one round, where the leftmost is taken.

## The order to try them

1. Read [why the walk goes up](../explanations/in-up.md) and write the walk from memory.
2. Solve 2208, then say what the heap is ordered by.
3. Solve 3264, then say why the index has to travel with the value.
4. Come back to [the row](../notes/03-heap-insertion.md) and write both walks, up and down, from memory.

![Diagram: the practice route](../diagrams/in-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[2208 halves the largest value each round] --> B[The total removed is tracked]
  B --> C[3264 multiplies the smallest value each round]
  C --> D[Both read one value and put it back]
```

</details>

## Where to read next

- [Minimum Operations to Halve Array Sum](../solutions/minimum-operations-to-halve-array-sum-2208.md)
- [Final Array State After K Multiplication Operations I](../solutions/final-array-state-after-k-multiplication-operations-i-3264.md)
- [The guide this row writes](../../patterns/sift-up.md)
