# Weighted interval scheduling

[Intervals chapter](../22-intervals/README.md) · [Repository root](../README.md)

## Central idea and why it works

Sort the intervals by end. Every interval that can precede another then sits before it, so the compatible set is a prefix of the sorted list, and the last member of that prefix is found by a binary search over the ends. With that index in hand a one-dimensional recurrence reads the best total up to each interval: skip it, or take it and add the best total up to the last interval that fits.

The reason one dimension is enough is the prefix property. Without the sort the compatible set would be scattered and the answer for one interval would depend on the whole list; with it, the answer depends on a position, and positions are read in order. The skip branch is what makes the recurrence necessary rather than greedy: a heavy interval can still lose to two lighter ones that fit around it.

## Complexity and when to choose it

The sort dominates, then one binary search and one step per interval, so the time is the sort plus the intervals times the logarithm of the intervals, and the space is one value per interval. Reach for it when the intervals carry weights and no two chosen ones may overlap. When every interval counts the same, the greedy rule of taking the earliest end answers the count without a table. When the intervals carry more than one resource, the same shape becomes a longer recurrence rather than this page.

## Template implementation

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

## The search the recurrence depends on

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

## Pitfalls

- Sorting by start instead of end leaves the compatible set scattered, and the recurrence then reads the wrong prefix.
- The binary search has to keep the last index that passes. Keeping the first that fails returns an interval that overlaps.
- A weight can be zero or negative in a variant of the question, and then the skip branch has to be able to win outright rather than only on ties.
- The half-open rule decides ties: an interval that ends where another starts can follow it, so the comparison is not strict.

## Where to read next

- [Sorting by end](../22-intervals/explanations/wis-sort-end.md)
- [The recurrence](../22-intervals/explanations/wis-dp.md)
- [Sorting with a greedy merge](sorting-greedy-merge.md)

![Diagram: weighted interval scheduling](diagrams/weighted-interval-scheduling.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Jobs with weights] --> B[Sort by end]
    B[Sort by end] --> C[Binary search the last compatible job]
    C[Binary search the last compatible job] --> D[Take or skip recurrence]
    D[Take or skip recurrence] --> E[Largest total weight]
```

</details>
