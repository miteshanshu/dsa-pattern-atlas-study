[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1338. Reduce Array Size to The Half

## The statement

Given an array, choose a set of values and remove every occurrence of them. Return the smallest size of such a set that removes at least half of the array.

## Hints

1. Each value is worth as many positions as it occurs, so a set's worth is the sum of the counts of its members.
2. To remove the most with the fewest members, take the values in order of how often they occur.
3. A max heap of the counts hands out that order without sorting the values.

## The solution

```java
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/** LeetCode 1338. Reduce Array Size to The Half. */
public final class Q1338 {

    private Q1338() {
    }

    /**
     * The fewest distinct values that together account for at least half of the array.
     *
     * <p>Each value is worth as many positions as it occurs, so the set that removes the most with
     * the fewest members takes the values in order of how often they occur, which is a max heap of
     * the counts.</p>
     */
    public static int minSetSize(int[] arr) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : arr) {
            counts.merge(value, 1, Integer::sum);
        }
        PriorityQueue<Integer> largest = new PriorityQueue<>((x, y) -> y - x);
        largest.addAll(counts.values());
        int removed = 0;
        int taken = 0;
        int half = arr.length / 2;
        while (removed < half) {
            removed += largest.poll();
            taken++;
        }
        return taken;
    }
}
```

## What it costs

One pass to count, then one heap of the distinct counts, and at most one heap read per value taken, so the work is the count plus the distinct values sorted by size.

## On the official examples

- The array 3, 3, 3, 3, 5, 5, 5, 2, 2, 7 has ten values, so five must go: the two counts of four and three are enough.
- Six copies of 7 need one value, because removing it removes all six.

## Why the counts and not the values

The question never asks which values to remove, only how many, and the count of a value is the only thing that decides what removing it is worth. That is why the heap holds counts and the values themselves are dropped after the counting pass.

![Diagram: the counts in a heap of the largest](../diagrams/mx-solution-1338.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count how often each value occurs] --> B[Put the counts in a heap of the largest]
  B --> C[Take counts until half the array is removed]
  C --> D[The number taken is the answer]
```

</details>

## Where to read next

- [The guide this row reuses](../../patterns/heap-invariant-and-heapify.md)
- [The letters that may not repeat](longest-happy-string-1405.md)
- [The row that states the rule](../notes/02-max-heap.md)
