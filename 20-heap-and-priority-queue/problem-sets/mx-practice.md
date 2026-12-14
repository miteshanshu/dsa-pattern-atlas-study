[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: the values that remove the most, and the letters that may not repeat

Both problems read the top of a max heap and put a smaller value back. The first keeps counts, the second keeps letters.

## 1338. Reduce Array Size to The Half

Medium. Every value is worth as many positions as it occurs, so the set that removes the most with the fewest members takes the values in order of how often they occur, which is a max heap of the counts.

- Answer the array 3, 3, 3, 3, 5, 5, 5, 2, 2, 7 and check that the answer is 2.
- Then six copies of 7, where one value is enough.
- Then a single value twice, where the answer is one as well.

## 1405. Longest Happy String

Medium. The letter with the most of itself left is the one worth spending, so the counts sit in a max heap. When the top letter would make three in a row, the next letter is spent instead and the top goes back untouched.

- Answer one a, one b and seven c, and check the length and the absence of three in a row.
- Then seven a, one b and no c.
- Then nothing of any letter, where the answer is empty.

## The order to try them

1. Read [the repair that moves the largest](../explanations/mx-repair.md) and write it from memory.
2. Solve 1338, then say what the heap is ordered by.
3. Solve 1405, then say what happens when the top letter cannot be spent.
4. Come back to [the row](../notes/02-max-heap.md) and write the rule and the check for both directions.

![Diagram: the practice route](../diagrams/mx-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[1338 keeps the counts in a heap of the largest] --> B[The most frequent values go first]
  B --> C[1405 keeps the letters in a heap of the most left]
  C --> D[Both read the top and put a smaller value back]
```

</details>

## Where to read next

- [Reduce Array Size to The Half](../solutions/reduce-array-size-to-the-half-1338.md)
- [Longest Happy String](../solutions/longest-happy-string-1405.md)
- [The guide this row reuses](../../patterns/heap-invariant-and-heapify.md)
