[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why the peak is the answer

## Two meetings need two rooms exactly when they overlap

A room can hold one meeting at a time, so a set of meetings can share a room only when no two of them overlap. The number of rooms a list of meetings needs is therefore the largest number of meetings that are in progress at the same moment, which is the peak of the count over time.

The count changes in only two places: it rises by one at a start and falls by one at an end. So the peak is reached at some start, which is why the heap reading only has to look at the moment each meeting begins.

## What happens at a start

| Moment | What happens | Cost |
| --- | --- | --- |
| a room ends | the room is freed | one heap read |
| a meeting starts | its end is pushed | one heap write |
| the size is read | the rooms in use | one read |
| the largest is kept | the answer so far | one comparison |

## The rule at a shared moment

A meeting that ends at time t has given up its room by time t, so a meeting that starts at t can take that room. The heap reading frees every end that is at or before the new start, and the sweep reading takes the end before the start at the same time. Both are the same rule, and the touching pair in the lesson shows what it buys: two meetings that share a boundary need one room, not two.

If the comparison were strictly before, that pair would need two rooms, and every case with a shared boundary would over-count by one.

## The lesson run by hand

The three overlapping meetings 0 to 30, 5 to 10 and 15 to 20 start in that order. The first takes a room with end 30, so one room is in use. The second starts at 5, finds nothing to free, and takes a second room with end 10, so two are in use. The third starts at 15, frees the room that ended at 10, and takes it, so two are in use again. The peak is 2, which is the answer, and the nested case 1 to 10, 2 to 3 and 4 to 5 reaches the same peak for the same reason.

![Diagram: the count rises at starts and falls at ends](../diagrams/room-peak.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two meetings need two rooms when they overlap] --> B[The answer is the peak of the count]
  B[The answer is the peak of the count] --> C[The count rises at a start]
  C[The count rises at a start] --> D[An end frees its room first]
```

</details>

## Where to read next

- [The reading without a heap](room-sweep.md)
- [A heap of ends or a sweep](../comparisons/room-forms.md)
- [The row that teaches the reading](../notes/21-meeting-rooms-ii.md)
