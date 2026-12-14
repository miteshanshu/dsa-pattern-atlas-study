[Patterns](../README.md) | [Repository root](../README.md)

# Two Heaps Facing Each Other

![Diagram: a max heap and a min heap facing each other](diagrams/two-heaps-facing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A stream whose middle is wanted] --> B[A max heap holds the smaller half]
  B --> C[A min heap holds the larger half]
  C --> D[Their counts differ by one at most]
  D --> E[The median is at a front]
```

</details>

## Central idea and why it works

A question about the middle of a stream only ever needs the two values beside the middle, never the whole order. Split the values into a smaller half and a larger half: the largest of the smaller half and the smallest of the larger half are exactly those two values, and each is the front of a heap ordered the right way round, so a max heap for the smaller half and a min heap for the larger.

The counts are kept within one of each other, which is what keeps the split honest: the max heap holds the same number of values as the min heap or one more. An add is then a push, at most one crossing between the heaps, and one balance move, so the work per add is a constant number of heap steps and the median is a read.

## Complexity and when to choose it

An add costs the logarithm of the count and a median costs nothing, with every value kept once. A single sorted array answers the same question with a free read and an add that costs the count, because every larger value shifts; on a thousand random values that was 247703 shifts against 2002 pushes and 1002 moves. Choose the two heaps whenever the median is asked repeatedly and the arrival order is not known to be friendly.

The same shape answers any question about a split into a lower and an upper group: servers that are free and servers that are busy, tasks that are done and tasks that are waiting, and the smaller and larger halves of a window. What changes is the key each heap is ordered by.

## Template implementation

```java
        lower.add(value);
        pushes++;
        if (!upper.isEmpty() && lower.peek() > upper.peek()) {
            upper.add(lower.poll());
            pushes++;
            moves++;
```

## Pitfalls

- Making the smaller half a min heap, whose front would be the value furthest from the middle.
- Letting the counts drift by two, which leaves the median buried inside a heap.
- Pushing the value into the wrong heap first and then repairing only one direction.
- Reading both fronts when the count is odd, which is the even case.
- Forgetting that an even count needs the mean of two fronts and an odd count one front.
- Keeping a sorted array for a long stream, where every add shifts the whole tail.
- Adding a second heap of the same kind, which faces nothing and answers nothing.

## Where to read next

- [Two Heaps with Lazy Deletion](two-heaps-lazy-deletion.md) is the same pair of heaps when values also leave.
- [Bounded Max Heap](bounded-max-heap.md) is the one-heap reading for the k smallest of a stream.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/13-find-median-from-data-stream.md)
