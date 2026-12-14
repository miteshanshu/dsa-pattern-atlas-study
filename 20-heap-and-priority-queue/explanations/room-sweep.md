[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The reading without a heap

## Sort the two ends of the meetings apart

If the starts are sorted on their own and the ends on their own, then the count of rooms in use can be walked in time order without a heap. A pointer walks the starts, another walks the ends, and before each start the reading takes away every end that has been reached.

The reading keeps one number, the count of rooms in use, and the largest value it ever takes is the answer. Nothing is stored per room, so nothing has to be freed from the middle of a structure: the ends are already in the order they happen.

## What happens in a step

| Moment | What happens | Cost |
| --- | --- | --- |
| an end arrives | the count falls | one move |
| a start arrives | the count rises | one move |
| the count is compared | the peak so far | one comparison |

The sweep is correct because the two sorted lists together are the whole history of the count: between two consecutive events the count does not change, so the largest value it takes is reached just after some start, which is exactly what the sweep records.

## When it is worth it

The sweep needs both lists in hand and pays two sorts, but then it is one pass with no heap operations and no per-room storage. The heap reading pays one sort and one heap per meeting, and it is the reading to reach for when the meetings arrive as a stream, because it never needs the ends of the meetings that have not started.

On the thousand-meeting run the sweep looked at 1993 starts and ends, and the heap pushed 1000 meetings and freed 993 rooms. Both answered 26.

![Diagram: two pointers over sorted starts and ends](../diagrams/room-sweep.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the starts and the ends apart] --> B[Walk both with two pointers]
  B[Walk both with two pointers] --> C[An end takes a room away]
  C[An end takes a room away] --> D[A start adds a room]
  D[A start adds a room] --> E[Keep the largest count]
```

</details>

## Where to read next

- [Why the peak is the answer](room-peak.md)
- [A heap of ends or a sweep](../comparisons/room-forms.md)
- [The row that teaches the reading](../notes/21-meeting-rooms-ii.md)
