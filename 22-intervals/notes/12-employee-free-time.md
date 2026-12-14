# 12. Employee Free Time

## The problem in one line

Given k schedules, each a list of intervals sorted by start, which stretches of time is every schedule free over? Merge the schedules and read the gaps.

## The convention first

The row uses half-open intervals, so an interval that ends where the next begins leaves no gap between them. That is why a schedule 1 to 3 followed by 3 to 5 is busy without a break, and why the touching case below has no free time at all.

## Two steps

The k schedules are merged with one heap of their fronts: the smallest interval not yet taken is always the front of one schedule, so the heap says which one in one read. Then one scan over the merged list keeps the furthest end seen and reports a gap whenever the next interval starts after it.

```java
    /** The k-way merge of schedules that are each sorted by start, as one sorted list. */
    public static int[][] mergeSchedules(int[][][] schedules) {
        PriorityQueue<int[]> fronts = new PriorityQueue<>(
                (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        for (int s = 0; s < schedules.length; s++) {
            if (schedules[s].length > 0) {
                fronts.add(new int[] {schedules[s][0][0], schedules[s][0][1], s, 0});
            }
        }
        List<int[]> out = new ArrayList<>();
        while (!fronts.isEmpty()) {
            int[] front = fronts.poll();
            out.add(new int[] {front[0], front[1]});
            int next = front[3] + 1;
            if (next < schedules[front[2]].length) {
                fronts.add(new int[] {schedules[front[2]][next][0], schedules[front[2]][next][1], front[2], next});
            }
        }
        return out.toArray(new int[0][]);
    }
```

The scan is the whole of the gap reading:

```java
    /** The gaps every schedule is free over, in order. */
    public static int[][] freeTime(int[][][] schedules) {
        int[][] merged = mergeSchedules(schedules);
        List<int[]> out = new ArrayList<>();
        int end = merged.length == 0 ? 0 : merged[0][1];
        for (int i = 1; i < merged.length; i++) {
            if (merged[i][0] > end) {
                out.add(new int[] {end, merged[i][0]});
            }
            end = Math.max(end, merged[i][1]);
        }
        return out.toArray(new int[0][]);
    }
```

## On the lesson runs

The lesson is 1 to 3 and 6 to 7 for one schedule and 2 to 4 for the other, which merges into three intervals and leaves the gap 4 to 6, two long. Three schedules 1 to 2 and 5 to 6, 1 to 3, and 4 to 10 merge into four intervals and leave the gap 3 to 4, one long. A touching pair 1 to 3 and 3 to 5 leaves no gap, and neither do three copies of 2 to 4 or a long 1 to 10 with 2 to 3 and 4 to 5 inside it. Two schedules apart, 1 to 2 and 4 to 5, leave the gap 2 to 4, two long. An empty list of schedules leaves nothing.

## Merging one schedule against itself

The same absorb rule the chapter's third row teaches answers a single schedule:

```java
    /** One schedule merged against itself: sorted by start, then touching or overlapping runs joined. */
    public static int[][] mergeOverlaps(int[][] intervals) {
        int[][] sorted = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            sorted[i] = new int[] {intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[0]));
        List<int[]> out = new ArrayList<>();
        for (int[] interval : sorted) {
            if (!out.isEmpty() && interval[0] <= out.get(out.size() - 1)[1]) {
                int[] last = out.get(out.size() - 1);
                last[1] = Math.max(last[1], interval[1]);
            } else {
                out.add(new int[] {interval[0], interval[1]});
            }
        }
        return out.toArray(new int[0][]);
    }
```

## What it costs

The merge takes one heap step per interval, so the intervals times the logarithm of the number of schedules, and the scan is one pass over the merged list. The heap holds one entry per schedule and the output is the merged list.

## What the gaps do not answer

The gaps say when everyone is free, never which schedule forced a gap or how long the last schedule runs. A schedule that runs to the end of the day leaves no gap after it, because the row reports only the stretches between busy intervals.

![Diagram: employee free time](../diagrams/12-employee-free-time.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[K sorted schedules] --> B[A heap of the k fronts]
    B[A heap of the k fronts] --> C[Take the smallest front]
    C[Take the smallest front] --> D[Advance that schedule once]
    D[Advance that schedule once] --> E[Scan the merged list for gaps]
    E[Scan the merged list for gaps] --> F[Every schedule is free there]
```

</details>
