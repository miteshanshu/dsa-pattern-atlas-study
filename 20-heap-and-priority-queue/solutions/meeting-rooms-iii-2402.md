[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 2402. Meeting Rooms III

## The statement

There are n rooms and a list of meetings, each with a start and an end. Every meeting takes the free room with the lowest number; a meeting that finds no free room waits for the room that frees first and then runs for its own length. Return the room that hosted the most meetings, and the lowest-numbered one if several rooms tie.

## Hints

1. The meetings are offered in the order they start, so sorting by start time fixes the order the rooms have to be considered in.
2. A min heap of free room numbers gives the lowest free room in one read, and a heap keyed by the time a room frees and then by its number releases rooms in the order they become free.
3. A meeting that has to wait takes the room that frees first and finishes at that free time plus its own duration, so a long meeting that waits does not shorten itself.

## The solution

```java
package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 2402. Meeting Rooms III. */
public final class Q2402 {

    private Q2402() {
    }

    /**
     * Returns the room that hosted the most meetings when every meeting takes the free room with the
     * lowest number, and a meeting that finds no free room waits for the room that frees first.
     *
     * <p>The reading is the row's: the meetings are sorted by start time, a min heap of free room
     * numbers gives the lowest free room in one read, and a heap of busy rooms keyed by the time they
     * free and then by their number releases rooms in the order they become free.</p>
     */
    public static int mostBooked(int n, int[][] meetings) {
        int[][] byStart = meetings.clone();
        Arrays.sort(byStart, (one, other) -> Integer.compare(one[0], other[0]));
        PriorityQueue<Integer> free = new PriorityQueue<>();
        for (int room = 0; room < n; room++) {
            free.add(room);
        }
        PriorityQueue<long[]> busy = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Long.compare(one[0], other[0]);
            }
            return Long.compare(one[1], other[1]);
        });
        int[] hosted = new int[n];
        for (int[] meeting : byStart) {
            long start = meeting[0];
            long end = meeting[1];
            while (!busy.isEmpty() && busy.peek()[0] <= start) {
                free.add((int) busy.poll()[1]);
            }
            int room;
            long finish;
            if (!free.isEmpty()) {
                room = free.poll();
                finish = end;
            } else {
                long[] next = busy.poll();
                room = (int) next[1];
                finish = next[0] + (end - start);
            }
            hosted[room]++;
            busy.add(new long[] {finish, room});
        }
        int best = 0;
        for (int room = 1; room < n; room++) {
            if (hosted[room] > hosted[best]) {
                best = room;
            }
        }
        return best;
    }
}
```

## What it costs

The sort costs the meetings times the logarithm of the meetings. Every meeting releases the rooms that have become free, which happens at most once per meeting, and then makes one read of the free heap or one read of the busy heap, so the whole reading costs the meetings times the logarithm of the rooms.

## On the official examples

- With two rooms and the meetings 0 to 10, 1 to 5, 2 to 7 and 3 to 4, room 0 hosts the most.
- With three rooms and the meetings 1 to 20, 2 to 10, 3 to 5, 4 to 9 and 6 to 8, room 1 hosts the most.

## Why a waiting meeting keeps its length

The rule is that the meeting waits and then runs, not that it takes over the room's remaining time. So the room's free time moves to that free time plus the meeting's own duration, which is why the busy heap stores the finish rather than the end the meeting asked for. A meeting that finds a free room simply finishes at its own end, which is the same arithmetic when the room is free at the start.

![Diagram: sort by start, free rooms and busy rooms](../diagrams/ipo-solution-2402.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the meetings by start] --> B[Release rooms free by now]
  B[Release rooms free by now] --> C[Take the lowest free room]
  C[Take the lowest free room] --> D[Or wait for the first to free]
  D[Or wait for the first to free] --> E[Count the room and mark it busy]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/sorting-max-heap.md)
- [Maximum Performance of a Team](maximum-performance-of-a-team-1383.md)
- [The row that teaches the reading](../notes/20-ipo-project-selection.md)
