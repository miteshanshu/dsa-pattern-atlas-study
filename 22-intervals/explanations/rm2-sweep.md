# The sweep and the events

## The two-pointer sweep

The rooms needed are how many meetings are open at the worst instant, and that count only changes at an endpoint. So sort the starts and the ends apart, walk them with one pointer each, and keep the largest count. A start takes a room; an end gives one back.

```java
    /** The same count from the starts and the ends sorted apart and walked with two pointers. */
    public static int minRoomsBySweep(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        int open = 0;
        int rooms = 0;
        int ended = 0;
        for (int i = 0; i < n; i++) {
            while (ended < n && ends[ended] <= starts[i]) {
                open--;
                ended++;
            }
            open++;
            rooms = Math.max(rooms, open);
        }
        return rooms;
    }
```

## The same walk as events

Two events per meeting, one opening at the start and one closing at the end, sorted by time with the closing first at a shared moment. One pass over the events keeps the count.

```java
    /** The same count from the boundary events, closing before opening at a shared moment. */
    public static int minRoomsByEvents(int[][] intervals) {
        int rooms = 0;
        int open = 0;
        for (int[] event : boundaryEvents(intervals)) {
            open += event[1];
            rooms = Math.max(rooms, open);
        }
        return rooms;
    }
```

## Why the count is enough

If the number open never exceeds some number, that many rooms are enough, because each meeting can take any room free when it starts and the count says one is free. Nothing can do better, because at the worst instant that many meetings are open at once.

## Why the closing comes first

At a shared moment the meeting that ends frees its room before the meeting that starts takes one. Sorting the closing first is how the event pass states that, and the sweep states the same thing by comparing an end with `<=`.

## The closed reading

If a shared point counts for both meetings, the room is not free until the moment after the end. The row reads that with a difference array: add one at the start, subtract one past the end, and take the largest prefix sum.

```java
    /** The rooms needed when intervals that share a boundary need separate rooms. */
    public static int minRoomsClosed(int[][] intervals) {
        if (intervals.length == 0) {
            return 0;
        }
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int[] interval : intervals) {
            low = Math.min(low, interval[0]);
            high = Math.max(high, interval[1]);
        }
        int[] slots = new int[high - low + 2];
        for (int[] interval : intervals) {
            slots[interval[0] - low]++;
            slots[interval[1] - low + 1]--;
        }
        int open = 0;
        int rooms = 0;
        for (int delta : slots) {
            open += delta;
            rooms = Math.max(rooms, open);
        }
        return rooms;
    }
```

## What it costs

Two sorts and one walk, or one sort of two events per meeting. The closed reading is one pass over the span between the earliest start and the latest end.

![Diagram: the sweep](../diagrams/rm2-sweep.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort starts and ends apart] --> B[Walk with one pointer each]
    B[Walk with one pointer each] --> C[A start needs a room]
    C[A start needs a room] --> D[The largest count wins]
```

</details>
