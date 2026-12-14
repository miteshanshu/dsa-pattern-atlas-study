[Patterns](../README.md) | [Repository root](../README.md)

# Bottom-Up Heapify

![Diagram: one pass from the last node with a child](diagrams/bottom-up-heapify.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The last half of the array is already heaps] --> B[Start at the last node with a child]
  B --> C[Repair it, then move one index left]
  C --> D[Every repair meets heaps below it]
  D --> E[The whole array is a heap in one pass]
```

</details>

## Central idea and why it works

An array holds a complete tree, so the nodes after the middle are leaves, and a leaf on its own already obeys the heap rule. That gives a free starting point: every subtree in the second half of the array is a heap of one.

Repairing the nodes before the middle from the last to the first then meets only subtrees that are already heaps, which is the condition a repair needs. One pass over half the array is enough, and the loop runs backwards for the same reason a postorder walk visits children first.

## Complexity and when to choose it

Half the nodes are repaired and most of them sit near the bottom, where a repair is one or two levels deep, so the total work is bounded by the count rather than by the count times the height. On a thousand random values the build made 1878 comparisons and 741 swaps where pushing every value made 2244 and 1249.

Choose it when the whole array is known before the heap is needed: a heap that is then emptied, a heap built from counts, a heap of end times. It cannot be used when values arrive one at a time, because the leaves are not known until the array is complete, and then a push per value is the only reading.

## Template implementation

```java
    public HeapBuild buildBottomUp() {
        comparisons = 0;
        swaps = 0;
        repairs = 0;
        for (int i = firstRepairIndex(); i >= 0; i--) {
            repairs++;
            siftDown(i);
        }
        return this;
    }
```

## Pitfalls

- Repairing from the root downwards, which meets subtrees that are not heaps yet.
- Starting at the last index instead of the last node with a child, which repairs leaves for nothing.
- Reading the middle as n/2 instead of n/2-1, which skips the last node that has a child.
- Claiming the build is faster on small arrays, where the two readings cost the same.
- Building a heap from values that arrive one at a time, which the build cannot do.

## Where to read next

- [Sift Down](sift-down.md) is the repair this build repeats.
- [Heap Invariant and Heapify](heap-invariant-and-heapify.md) is the rule it establishes.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/05-build-heap.md)
