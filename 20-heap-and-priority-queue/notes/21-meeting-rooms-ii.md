[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 21. Meeting Rooms II

## The problem in one line

Two meetings cannot share a room while they overlap, so the number of rooms needed is the largest number of meetings in progress at one moment: sort the meetings by start, keep a min heap of the times the rooms in use become free, and free every room whose end has been reached before the next meeting starts.

## The two readings

| Reading | Keeps | Work |
| --- | --- | --- |
| a sort and a min heap | the end time of every room in use | meetings times log of meetings |
| a sweep of starts and ends | every start and every end, in order | meetings times log of meetings |

The heap reading sorts the meetings once by start, and the heap holds one end time per room in use, so its size after each push is the number of rooms busy at that moment. The sweep reading sorts the starts and the ends apart, walks both with two pointers, and adds one at every start and takes one away at every end already reached.

## On the lesson runs

| Case | Rooms |
| --- | --- |
| three overlapping | 2 |
| two apart | 1 |
| all at once | 3 |
| touching ends | 1 |
| nested | 2 |
| a thousand meetings | 26 |

| Case | Pushes | Pops | Moves |
| --- | --- | --- | --- |
| three overlapping | 3 | 1 | 4 |
| two apart | 2 | 1 | 3 |
| all at once | 3 | 0 | 3 |
| touching ends | 2 | 1 | 3 |
| nested | 3 | 1 | 4 |
| a thousand meetings | 1000 | 993 | 1993 |

A push is one meeting taking a room and a pop is one room being freed, so the pushes are every meeting. The moves are what the sweep looked at: one per start and one per end it passed. Both readings gave the same number of rooms on every case, including the touching pair, where the room freed at the second meeting's start is used again at that same moment.

## The code

```java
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

The comparison is at or before, not strictly before: a meeting that ends at the moment another starts has already given up its room. That one detail is the whole difference between the touching pair needing one room and needing two.

## What it costs

The sort costs the meetings times the logarithm of the meetings, and every meeting is pushed once and popped at most once, so the heap work is the meetings times the logarithm of the rooms in use. The sweep reading pays two sorts and then one pass with no heap, which is the same order and a smaller constant. On a thousand meetings the heap pushed 1000 and freed 993, and the sweep looked at 1993 starts and ends.

![Diagram: sort by start, free the rooms that ended](../diagrams/21-meeting-rooms-ii.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the meetings by start] --> B[Free every room that ended by now]
  B[Free every room that ended by now] --> C[The heap size is the rooms in use]
  C[The heap size is the rooms in use] --> D[Keep the largest size seen]
  D[Keep the largest size seen] --> E[That is the number of rooms needed]
```

</details>

## Where to read next

- [Why the peak is the answer](../explanations/room-peak.md)
- [The reading without a heap](../explanations/room-sweep.md)
- [A heap of ends or a sweep](../comparisons/room-forms.md)
- [The ledger of this row](../worked-examples/room-ledger.md)
- [Practice route](../problem-sets/room-practice.md)
- [The guide this row writes](../../patterns/min-heap-interval-sorting.md)
