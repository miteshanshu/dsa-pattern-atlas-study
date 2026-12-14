[Patterns](../README.md) | [Repository root](../README.md)

# Heap Sort

![Diagram: build the heap, then take the top](diagrams/heap-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Build a max heap over the whole array] --> B[Swap the top to the last place of the heap]
  B --> C[Repair the root over the shorter heap]
  C --> D[One more value is in its final place]
  D --> E[Repeat until one value is left]
```

</details>

## Central idea and why it works

A max heap keeps the largest value of the array at the top, so that value's final place is the last place of the heap. Swapping the top with the last value of the heap therefore puts one value where it belongs, and the only node that can then break the rule is the root, because the value that arrived there came from the bottom. One repair down the root fixes it.

That gives two phases: the build, which turns the array into a heap in one backward pass, and the extraction, which repeats the swap and the repair while the heap shrinks from the right. Each pass shortens the heap by one and lengthens a sorted tail by one, and the tail is never read again.

## Complexity and when to choose it

The build is bounded by the count and the extraction is the count times the height in the worst case, so the sort stays inside the count times the logarithm whatever the input order. On a thousand random values the build made 1928 comparisons and 787 swaps and the extraction made 15030 and 8360, for 16958 comparisons in total, under twice the count times its logarithm at 19931.

Choose it when no second array is allowed and the logarithm bound has to hold in the worst case. It is not stable, so it is the wrong sort when equal keys must keep their order, and its reads jump between a parent and a child, so a merge sort of the same values is often faster in practice.

## Template implementation

```java
    public HeapSort sort() {
        buildComparisons = 0;
        buildSwaps = 0;
        extractionComparisons = 0;
        extractionSwaps = 0;
        extractions = 0;
        for (int i = firstRepairIndex(); i >= 0; i--) {
            siftDown(i, data.length, true);
        }
        for (int end = data.length - 1; end > 0; end--) {
            extractions++;
            int held = data[0];
            data[0] = data[end];
            data[end] = held;
            extractionSwaps++;
            siftDown(0, end, false);
        }
        return this;
    }
```

## Pitfalls

- Extracting until the heap is empty instead of until one value is left, which repairs a heap of one for nothing.
- Repairing over the whole array instead of the shorter heap, which reads values that are already placed.
- Building a min heap and expecting ascending order, which gives the array from largest to smallest.
- Ranking a value the same way in both phases of a counting problem, when the in-place sort and the take-k reading need opposite rankings.
- Calling the sort stable: two equal values can come out in either order.

## Where to read next

- [Bottom-Up Heapify](bottom-up-heapify.md) is the build this sort starts with.
- [Sift Down](sift-down.md) is the repair the extraction repeats.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/06-heap-sort.md)
