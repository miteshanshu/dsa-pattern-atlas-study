# Reading the gaps

## The rule

Walk the merged list in order, remember the furthest end seen, and report a gap whenever the next interval starts after it.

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

## Why the furthest end is the right one

Every interval before the current one starts at or before the current start, so the only question a later interval can ask is whether it begins after everything seen so far has ended. Keeping the furthest end answers that in one comparison, and it is also why a long interval that swallows shorter ones hides them without any extra work.

## The touching rule

An interval that starts exactly where the last one ended leaves no gap, because the schedules are half-open and the shared moment belongs to neither. Reading the comparison as strictly greater is what keeps a touching pair from printing a zero-length gap.

## The length and the busy count

The same scan gives the total free length by adding each gap, and the schedules still busy at a moment are the ones whose intervals contain it:

```java
    /** The total length of the shared free time. */
    public static int freeTimeLength(int[][][] schedules) {
        int total = 0;
        for (int[] gap : freeTime(schedules)) {
            total += gap[1] - gap[0];
        }
        return total;
    }
```

```java
    /** How many of the schedules are busy at a moment. */
    public static int busyAt(int[][][] schedules, int moment) {
        int busy = 0;
        for (int[][] schedule : schedules) {
            for (int[] interval : schedule) {
                if (interval[0] <= moment && moment < interval[1]) {
                    busy++;
                    break;
                }
            }
        }
        return busy;
    }
```

## What it costs

One pass over the merged list, so the intervals once more, with the output being the gaps. Nothing is rescanned and no gap is stored before it is known to be one.

## Where to read next

- [The k-way merge](../explanations/eft-kway.md)
- [The readings side by side](../comparisons/eft-forms.md)
- [Sorting with a greedy merge](../../patterns/sorting-greedy-merge.md)

![Diagram: reading the gaps](../diagrams/eft-gaps.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The merged list in order] --> B[Remember the current end]
    B[Remember the current end] --> C[Next start past the end]
    C[Next start past the end] --> D[That stretch is a gap]
    C[Next start past the end] --> E[Otherwise extend the end]
```

</details>
