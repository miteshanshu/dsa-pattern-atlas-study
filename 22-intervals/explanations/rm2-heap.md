# The heap reading

## The rule

Sort the meetings by their start. A min heap holds the end of every meeting that is still running. Before a meeting is admitted, every end that is not after the new start comes off the heap, because that room is free. Then the new meeting's end goes on, and the size of the heap is the number of rooms in use at that moment.

```java
    /** The rooms needed when a room is free at the instant its interval ends. */
    public static int minRooms(int[][] intervals) {
        int[][] byStart = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            byStart[i] = new int[] {intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(byStart, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> running = new PriorityQueue<>();
        int rooms = 0;
        for (int[] interval : byStart) {
            while (!running.isEmpty() && running.peek() <= interval[0]) {
                running.poll();
            }
            running.add(interval[1]);
            rooms = Math.max(rooms, running.size());
        }
        return rooms;
    }
```

## Why the size is the answer

The heap holds exactly the meetings that are running at the current start: everything pushed has started, and everything that ended by now has been popped. So its size at that moment is the number of rooms in use, and the answer is the largest size the list ever reaches. Nothing smaller works, because at that moment that many meetings are running at once and each needs its own room.

## Why the sort is on the start

A meeting can only take a room at the moment it starts, so the moments to examine are the starts. Walking them in order means no meeting is pushed before it begins, and it means every end still on the heap belongs to a meeting that has already started.

## The boundary

The pop test is `<=`, not `<`, because a room is free at the instant its meeting ends. Two meetings that meet at 5 use one room. The closed reading, which charges the shared point to both, is a different count and the row prints it separately.

## What it costs

The sort is the largest term. Each meeting is pushed once and popped at most once, so the heap work is the same order as the list.

![Diagram: the heap reading](../diagrams/rm2-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort by start] --> B[Pop every room freed]
    B[Pop every room freed] --> C[Push this end]
    C[Push this end] --> D[Keep the largest size]
```

</details>
