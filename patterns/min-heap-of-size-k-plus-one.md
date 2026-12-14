[Patterns](../README.md) | [Repository root](../README.md)

# Min Heap of Size K Plus One

![Diagram: the window of k plus one](diagrams/min-heap-of-size-k-plus-one.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The next item is within k of its home] --> B[So the window of k plus one holds it]
  B --> C[A min heap gives the smallest of the window]
  C --> D[Write it out and take the next item]
  D --> E[Drain the window at the end]
```

</details>

## Central idea and why it works

When every item is at most k places from where it belongs, the smallest item still to come is inside the next k plus one items. A min heap of that size therefore always has the next output at its front: once the window is full, nothing that arrives later can be smaller than the front, because a later item belongs further ahead and would be more than k places from home to be smaller.

The size is exact in both directions. One fewer and the front could still be beaten by the next item; one more and the reading does work the assumption has already made unnecessary. The same fact read from the other side gives an insertion sort that never walks back more than k steps.

## Complexity and when to choose it

The heap never holds more than k plus one items, so the work is the items times the logarithm of k, and the output goes into its own array. Choose this reading when the items arrive over time and the order has to be produced as they arrive, because the window is exactly the state such a stream needs. When the whole array is in hand and k is tiny, the bounded insertion sort is cheaper; when the input is not known to be k-sorted, a full sort is the honest choice.

## Template implementation

```java
        for (int i = 0; i < values.length; i++) {
            heap.add(values[i]);
            pushes++;
            if (heap.size() > window) {
                window = heap.size();
            }
            if (heap.size() > k) {
                out[at++] = heap.poll();
                pops++;
            }
        }
```

## Pitfalls

- Writing out a value before the window holds k plus one, which can put a larger value before a smaller one still to come.
- Using a window of k, which is one short and lets the next value beat the front.
- Forgetting the drain at the end, which drops the last k values.
- Releasing the window's front only when the input ends, which sorts nothing.
- Applying the reading to an array that is not k-sorted, where the front is no longer safe.
- Walking back more than k steps in the insertion reading, which loses the early stop that makes it cheap.
- Building the test input by compounding swaps, which can move a value further than k and quietly break the assumption.

## Where to read next

- [Min Heap of Size K](kth-largest-selection.md) is the bounded heap that answers a question about the kth value instead of sorting.
- [Min Heap with a Greedy Merge](min-heap-greedy-merge.md) is the heap that always takes the smallest first for a different reason.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/18-sort-k-sorted-array.md)
