[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: what comes back, and what loses half

Both problems read one value from the front of a heap and put a value back. The first keeps a heap of the values that were returned, the second keeps a heap of the piles by size.

## 2336. Smallest Number in Infinite Set

Medium. The set holds every positive integer, so nothing is stored for the values that were never taken. A counter says which value comes next, a heap holds the values that came back, and a flag array keeps a value from coming back twice.

- Take two values and check that they are 1 and 2.
- Put 1 back and take it again, and check that the answer is 1.
- Then put a value back that the set still holds, and check that nothing changes.

## 1962. Remove Stones to Minimize the Total

Medium. Halving the largest pile removes at least as much as halving any other, so a heap of the largest gives the pile to halve in constant time, and the halved pile goes back for the next round.

- Answer the piles 5, 4, 9 with two rounds, and check 12.
- Then the piles 4, 3, 6, 7 with three rounds, and check 12 again.
- Then one pile of 10 with one round, and no rounds at all.

## The order to try them

1. Read [one repair down a path](../explanations/hp-repair.md) and write the repair without looking at the code.
2. Solve 2336, then say why the counter and the heap cannot disagree.
3. Solve 1962, then say what the heap is ordered by.
4. Come back to [the row](../notes/01-min-heap.md) and write the three cases of the repair from memory.

![Diagram: the practice route](../diagrams/hp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[2336 keeps the values that came back in a heap] --> B[The smallest of them is the answer]
  B --> C[1962 keeps the piles in a heap of the largest]
  C --> D[Both read the top and put a value back]
```

</details>

## Where to read next

- [Smallest Number in Infinite Set](../solutions/smallest-number-in-infinite-set-2336.md)
- [Remove Stones to Minimize the Total](../solutions/remove-stones-to-minimize-the-total-1962.md)
- [The guide this row writes](../../patterns/heap-invariant-and-heapify.md)
