[Patterns](../README.md) | [Repository root](../README.md)

# Min Heap with a Running Maximum

![Diagram: the front, the running maximum and the range](diagrams/min-heap-running-maximum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One value from every list must fit] --> B[A heap holds the smallest head]
  B --> C[A running maximum holds the top]
  C --> D[Measure the range between them]
  D --> E[Advance the list of the front]
```

</details>

## Central idea and why it works

When a range has to cover one value from each of several sorted lists, the bottom of the best range is always some list head and the top is always the largest head reached so far. A min heap of the heads gives the bottom in one read, and one variable carries the top, so each round measures a range that is known to cover every list and then advances the list that holds the bottom.

The reading stops when a list runs out, because from then on no range can cover every list. Every range it measured was a candidate, and the narrowest is the answer, which is the same as the smallest range found by any other reading.

## Complexity and when to choose it

The heap holds one head per list, so each round costs the logarithm of the number of lists and the whole reading costs the total number of values times that, with the running maximum in one variable. Choose this reading when the lists are streams or when only the heads are worth holding. When every value is in hand, pairing each value with its list, sorting the pairs and sliding a window that covers every list finds the same range in one pass after the sort.

## Template implementation

```java
        while (true) {
            int[] head = heap.poll();
            pops++;
            int low = head[0];
            windows++;
            if (first || largest - low < bestHigh - bestLow) {
                bestLow = low;
                bestHigh = largest;
                first = false;
            }
```

## Pitfalls

- Keeping only the heap and forgetting the running maximum, which gives the bottom of the range and no top.
- Updating the maximum only when a head comes off, which misses values that are larger.
- Advancing a list other than the front one, which raises the top without moving the bottom.
- Continuing after a list runs out, which measures ranges that miss a list.
- Taking the widest range instead of the narrowest, which inverts the comparison.
- Recomputing the maximum from the heap each round, which costs a scan and can be wrong once a head has left.
- Reading the problem as a fixed window size, when the window here is decided by the values.

## Where to read next

- [Min Heap of Size K Plus One](min-heap-of-size-k-plus-one.md) is the other reading whose window is decided by an assumption about the input.
- [Min Heap + K-Way Merge](k-way-merge-by-heap.md) holds one head per list for a different question.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/19-smallest-range-covering-k-lists.md)
