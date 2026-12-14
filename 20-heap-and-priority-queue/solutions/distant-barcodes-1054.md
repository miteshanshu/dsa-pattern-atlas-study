[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1054. Distant Barcodes

## The statement

Given an array of barcodes, rearrange it so that no two neighbours are equal, and return any arrangement that works.

## Hints

1. A barcode that appears more than half the time cannot be separated at all, so the counts are the whole question.
2. The barcode with the most copies left is the one most likely to collide with itself, so it should go out as early as possible.
3. Taking two of the most frequent at a time guarantees the two differ, and both go back with one fewer copy.

## The solution

```java
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/** LeetCode 1054. Distant Barcodes. */
public final class Q1054 {

    private Q1054() {
    }

    /**
     * A rearrangement of the barcodes in which no two neighbours are equal.
     *
     * <p>The barcode with the most copies left is the one most likely to collide with itself, so the
     * counts are put in a max heap. Two of the most frequent are taken at a time and written next to
     * each other, which guarantees they differ, and both go back with one fewer copy.</p>
     */
    public static int[] rearrangeBarcodes(int[] barcodes) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int code : barcodes) {
            counts.merge(code, 1, Integer::sum);
        }
        PriorityQueue<int[]> heap = new PriorityQueue<>((x, y) -> y[1] - x[1]);
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            heap.add(new int[] {entry.getKey(), entry.getValue()});
        }
        int[] out = new int[barcodes.length];
        int at = 0;
        while (!heap.isEmpty()) {
            int[] first = heap.poll();
            out[at++] = first[0];
            first[1]--;
            if (heap.isEmpty()) {
                break;
            }
            int[] second = heap.poll();
            out[at++] = second[0];
            second[1]--;
            if (first[1] > 0) {
                heap.add(first);
            }
            if (second[1] > 0) {
                heap.add(second);
            }
        }
        return out;
    }
}
```

## What it costs

One pass to count, one heap of the distinct barcodes, and one heap round for every two positions, so the work is the count plus the heap rounds.

## On the official examples

- 1, 1, 1, 2, 2, 2 answers 1, 2, 1, 2, 1, 2.
- 1, 1, 1, 1, 2, 2, 3, 3 answers 1, 3, 1, 2, 1, 2, 3, 1.

## Why two at a time

Two barcodes taken together are always different, because they are the two most frequent and the heap never holds the same value twice. Writing them next to each other therefore cannot break the rule, and putting both back keeps the counts in order for the next pair.

![Diagram: two of the most frequent at a time](../diagrams/bh-solution-1054.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count every barcode] --> B[Put the counts in a heap of the largest]
  B --> C[Take the two most frequent and write them]
  C --> D[Put both back with one fewer copy]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/bottom-up-heapify.md)
- [The intervals and their groups](divide-intervals-into-minimum-number-of-groups-2406.md)
- [The row that teaches the build](../notes/05-build-heap.md)
