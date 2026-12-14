# 13. Weighted Interval Scheduling

## The problem in one line

Each interval carries a weight, and no two chosen intervals may overlap: which set has the largest total weight? Sort by end, then decide for each interval whether to take it, with a binary search for the last one it can follow.

## The convention first

The row uses half-open intervals, so a job that ends where the next begins can follow it. That is why the touching pair below keeps both weights, and it is the same rule the chapter's earlier rows use.

## Two steps

Sorting by end puts every job that can precede another before it, so the set of compatible jobs is always a prefix of the sorted list. A binary search finds the last of those for each job, and the recurrence then needs one value per job.

```java
    /** The jobs as start, end and weight triples, sorted by end and then by start. */
    public static int[][] sortByEnd(int[][] jobs) {
        int[][] sorted = new int[jobs.length][];
        for (int i = 0; i < jobs.length; i++) {
            sorted[i] = new int[] {jobs[i][0], jobs[i][1], jobs[i].length > 2 ? jobs[i][2] : 1};
        }
        Arrays.sort(sorted, Comparator.<int[]>comparingInt(a -> a[1]).thenComparingInt(a -> a[0]));
        return sorted;
    }
```

```java
    /** The last interval before this one that ends at or before it starts, or -1 when none does. */
    public static int lastCompatible(int[][] sortedByEnd, int index) {
        int low = 0;
        int high = index - 1;
        int found = -1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            if (sortedByEnd[mid][1] <= sortedByEnd[index][0]) {
                found = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return found;
    }
```

## The recurrence

The best total up to a job is the larger of skipping it and taking it with the best total that ends before it starts:

```java
    /** The largest total weight of a set of non-overlapping intervals. */
    public static int bestProfit(int[][] jobs) {
        int[][] sorted = sortByEnd(jobs);
        int[] best = new int[sorted.length + 1];
        for (int i = 0; i < sorted.length; i++) {
            int previous = lastCompatible(sorted, i);
            int take = sorted[i][2] + best[previous + 1];
            best[i + 1] = Math.max(best[i], take);
        }
        return best[sorted.length];
    }
```

## On the lesson runs

The lesson is 1 to 3 worth 50, 2 to 5 worth 20, 4 to 6 worth 70 and 6 to 7 worth 60, which totals 180 by taking the first, third and fourth. A single job 1 to 5 worth 10 totals 10. A touching pair 1 to 3 worth 40 and 3 to 5 worth 50 totals 90, because the second may follow the first. Two jobs apart, 1 to 2 worth 5 and 5 to 6 worth 7, total 12. A long 1 to 10 worth 100 with 2 to 3 worth 50 and 4 to 5 worth 60 inside it totals 110, which is why the long job is not always the answer. An empty list totals nothing.

## The count as the same reading

With every weight set to one the recurrence counts intervals instead, and the nested list above then answers two:

```java
    /** The largest number of non-overlapping intervals, which is the same recurrence with unit weights. */
    public static int bestCount(int[][] intervals) {
        int[][] unit = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            unit[i] = new int[] {intervals[i][0], intervals[i][1], 1};
        }
        return bestProfit(unit);
    }
```

## What it costs

The sort dominates, then one binary search and one step per job, so the time is the sort plus the jobs times the logarithm of the jobs. The space is one value per job.

## What the weight does not answer

The total says nothing about which jobs were chosen, and a heavier job is not always the better one: the nested case takes two light jobs over one heavy one.

![Diagram: weighted interval scheduling](../diagrams/13-weighted-interval-scheduling.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort the jobs by end] --> B[Binary search the last one that fits]
    B[Binary search the last one that fits] --> C[Take it or skip it]
    C[Take it or skip it] --> D[The best total up to here]
    D[The best total up to here] --> E[Read the last entry]
```

</details>
