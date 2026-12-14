[Patterns](../README.md) | [Repository root](../README.md)

# Min Heap with Interval Sorting

![Diagram: sort the intervals, free what has ended](diagrams/min-heap-interval-sorting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the intervals by their start] --> B[A heap holds what is still open]
  B[A heap holds what is still open] --> C[Free everything that ended by now]
  C[Free everything that ended by now] --> D[Read the front or the size]
  D[Read the front or the size] --> E[That is the answer at this moment]
```

</details>

## Central idea and why it works

When a list of intervals has to be answered one moment at a time, sorting the intervals by their start fixes the order in which they open, and a min heap keyed by their end holds the ones that are still open. Everything that has ended by the current moment comes off the heap before the question is answered, so the heap holds exactly the intervals that are in play.

Two questions fall out of that one structure. When the question is how many intervals are in play at once, the size of the heap is the answer and the largest size is the answer for the whole list, because the count only rises at a start. When the question is which open interval is best by some measure, the heap is keyed by that measure and its front is the answer.

The rule that makes it correct is the boundary rule: an interval that ends at a moment is finished at that moment, so it is freed before an interval that starts then. That is why the reading compares ends with at or before, and it is what lets two intervals that share a boundary use one room or one seat.

## Complexity and when to choose it

The sort costs the intervals times the logarithm of the intervals, and every interval is pushed once and popped at most once, so the heap work is the same order. Choose this reading when the intervals arrive as a stream, when the question is asked at many moments, or when the answer needs the best open interval rather than only how many are open. When every interval is in hand and the only question is how many are open at once, sorting the starts and the ends apart and sweeping them with two pointers gives the same count with no heap at all.

## Template implementation

```java
        PriorityQueue<Integer> busy = new PriorityQueue<>();
        int pushes = 0;
        int pops = 0;
        int rooms = 0;
        for (int[] meeting : byStart) {
            while (!busy.isEmpty() && busy.peek() <= meeting[0]) {
                busy.poll();
                pops++;
            }
            busy.add(meeting[1]);
            pushes++;
            rooms = Math.max(rooms, busy.size());
        }
```

## Pitfalls

- Comparing ends with strictly before, which charges a room to two intervals that share a boundary.
- Sorting by the end instead of the start, so an interval is pushed before it opens.
- Forgetting to free the intervals that ended, so the heap holds stale ones and the size over-counts.
- Keeping the smallest size instead of the smallest end when the question is which interval is open.
- Reading the heap size before the new interval is pushed, which misses the peak at that start.
- Pushing an interval once per query, which turns the pointer into a rescan.
- Assuming the heap holds every interval seen rather than only the open ones, which breaks the count and the front.

## Where to read next

- [Min Heap of Size K Plus One](min-heap-of-size-k-plus-one.md) also decides what to keep by an assumption about the input.
- [Min Heap + Running Maximum](min-heap-running-maximum.md) keeps a running value beside the heap.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/21-meeting-rooms-ii.md)
