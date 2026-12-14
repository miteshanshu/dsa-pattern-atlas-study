# The events reading

## The rule

Every train contributes two boundary events: one that adds it at its arrival and one that takes it away at its departure. Sorted by time, one pass keeps a running count, and the largest count is the number of platforms the timetable needs.

```java
    /** The platforms needed, with a departure freeing its platform before an arrival at the same instant. */
    public static int minPlatformsByEvents(int[] arrivals, int[] departures) {
        int platforms = 0;
        int standing = 0;
        for (int[] event : events(arrivals, departures, true)) {
            standing += event[1];
            platforms = Math.max(platforms, standing);
        }
        return platforms;
    }
```

## Why the count is the answer

The count at an instant is exactly the number of trains standing then, because every train has been added at its arrival and not yet removed at its departure. So the largest count is the number of platforms needed, and no smaller number works, since at that instant that many trains are standing.

## The tie rule

Two events can share a time, and the order between them decides the count. A departure first means the train leaving frees its platform for the train arriving, which is the handover a real station makes. An arrival first means the two trains need two platforms.

```java
    /** The same count with an arrival taking its platform first at a shared instant. */
    public static int minPlatformsByEventsArrivalFirst(int[] arrivals, int[] departures) {
        int platforms = 0;
        int standing = 0;
        for (int[] event : events(arrivals, departures, false)) {
            standing += event[1];
            platforms = Math.max(platforms, standing);
        }
        return platforms;
    }
```

## The closed reading

If a shared instant counts for both trains, the platform is not free until the instant after the departure. The row reads that with a difference array: add one at the arrival, subtract one past the departure, and take the largest prefix sum.

```java
    /** The platforms needed when intervals that share an instant need separate platforms. */
    public static int minPlatformsClosed(int[][] intervals) {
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
        int standing = 0;
        int platforms = 0;
        for (int delta : slots) {
            standing += delta;
            platforms = Math.max(platforms, standing);
        }
        return platforms;
    }
```

## What it costs

One sort of two events per train, then one step per event.

![Diagram: the events reading](../diagrams/plt-events.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Add a train at its arrival] --> B[Remove it at its departure]
    B[Remove it at its departure] --> C[Sort the events]
    C[Sort the events] --> D[The largest count wins]
```

</details>
