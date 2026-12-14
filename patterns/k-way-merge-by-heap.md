[Patterns](../README.md) | [Repository root](../README.md)

# K-Way Merge by Heap

![Diagram: one cursor per sorted list](diagrams/k-way-merge-by-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Many sorted lists, one merged run] --> B[One cursor per list]
  B --> C[A min heap holds the fronts]
  C --> D[Take the root, advance that cursor]
  D --> E[One heap step per value]
  E --> F[The work is the values times the log of the lists]
```

</details>

## Central idea and why it works

When several lists are already sorted, the smallest value not yet taken is the front of one of them, because nothing behind a front can be smaller than that front. So the heap never needs to hold more than one entry per list: the front value, which list it came from, and how far that list has been read.

The root is the smallest front, so a value is taken from the root and the same list moves on by one place. The heap never grows past the number of lists, which is what keeps the repair cheap: it walks the logarithm of the number of lists rather than the logarithm of the number of values.

## Complexity and when to choose it

The work is the values times the logarithm of the number of lists, and the space is one entry per list. Merging two lists at a time instead needs the values times the number of rounds, because a value that survives every round is compared again in every round. On a thousand values in eight lists the heap made 4005 comparisons where the pair reading touched 4375 values.

Choose the heap when the lists are many, long, or read from somewhere slow one page at a time. Choose the pair merge when there are two lists, where one comparison per value already settles the smaller value and a heap would only add work.

## Template implementation

```java
            merged[out] = value[0];
            int which = list[0];
            if (at[0] < lists[which].length) {
                value[0] = lists[which][at[0]];
                at[0]++;
                heapSteps++;
```

## Pitfalls

- Pushing every value of every list into the heap, which costs the whole count times its logarithm and defeats the reading.
- Keeping a max heap, whose root would be the largest front and not the next value of the answer.
- Forgetting to move the cursor of the list the root came from, which repeats a value and loses another.
- Leaving an empty list in the heap, where it would keep offering a front that does not exist.
- Refilling the root without repairing down, which leaves the fronts out of order and breaks the next read.
- Merging two lists at a time out of habit, when the number of lists is what the heap is for.
- Reaching the same value from two streams without a set, which counts one number twice.

## Where to read next

- [Sift Down](sift-down.md) is the repair the merge makes on every value it takes.
- [Heap Sort](heap-sort.md) is the other reading that empties a heap in order, one front at a time.
- [K-Way Merge by Cursors](../07-sorting-algorithms/patterns/k-way-merge-cursors.md) is the same merge written over the lists themselves.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/11-merge-k-sorted-lists.md)
