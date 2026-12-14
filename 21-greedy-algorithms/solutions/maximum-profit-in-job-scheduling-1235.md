[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 1235. Maximum Profit in Job Scheduling

## The statement

Every job runs from a start time to an end time and pays a profit. Choose a set of jobs with no two overlapping, where a job that ends at a time may be followed by one that starts at that time, and return the largest total profit.

## Hints

1. A job contributes its profit and the time it frees, and the end is still the key that decides what can follow.
2. Sorting by the end and keeping the best total up to every end turns the choice into take it or leave it.
3. Taking a job means its profit plus the best total of the jobs that finish by its start, which a binary search over the ends finds.

## The solution

```java
package atlas.greedy;

import java.util.Arrays;

/** LeetCode 1235. Maximum Profit in Job Scheduling. */
public final class Q1235 {

    private Q1235() {
    }

    /**
     * Returns the largest profit from a set of jobs no two of which overlap, where a job that ends at
     * a time may be followed by one that starts at that time.
     *
     * <p>The reading is the row's weighted one: the jobs are sorted by their end time and a table
     * holds the best total up to every end, so the job under consideration is either taken with the
     * best total that finishes by its start or left out, whichever is larger.</p>
     */
    public static int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(endTime[one], endTime[other]));
        int[] ends = new int[n];
        int[] best = new int[n];
        for (int place = 0; place < n; place++) {
            int index = order[place];
            ends[place] = endTime[index];
            int previous = lastFinished(ends, place, startTime[index]);
            int withIt = profit[index] + (previous < 0 ? 0 : best[previous]);
            best[place] = place == 0 ? withIt : Math.max(best[place - 1], withIt);
        }
        return n == 0 ? 0 : best[n - 1];
    }

    /** The last place whose end is at or before the given start, or minus one. */
    private static int lastFinished(int[] ends, int place, int start) {
        int low = 0;
        int high = place - 1;
        int found = -1;
        while (low <= high) {
            int middle = (low + high) >>> 1;
            if (ends[middle] <= start) {
                found = middle;
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return found;
    }
}
```

## What it costs

The sort costs the jobs times the logarithm of the jobs, and each job costs one binary search over the ends already seen, so the whole reading is the jobs times the logarithm of the jobs and a table of one number per job. The profits are added into an int, which the statement's limits allow.

## On the official examples

- The jobs 1 to 3, 2 to 4, 3 to 5 and 3 to 6 with profits 50, 10, 40 and 70 give 120, from the first and the fourth.
- The five jobs of the second example give 150.
- The three jobs 1 to 2, 1 to 3 and 1 to 4 with profits 5, 6 and 4 give 6.

## Why the count is not enough

The greedy count would take the job that ends first and move on, which is right when every job is worth the same and wrong here: the job that ends first can be worth less than one that ends later and blocks nothing else. The table keeps the best total rather than the count, so the weighted question is answered without giving up the order.

![Diagram: sort by the end and keep the best total](../diagrams/asl-solution-1235.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the jobs by their end] --> B[Search the last job that finishes by the start]
  B[Search the last job that finishes by the start] --> C[Take the job or leave it]
  C[Take the job or leave it] --> D[Keep the best total up to each end]
```

</details>

## Where to read next

- [Sort by Ending Time](../../patterns/sort-by-ending-time.md)
- [Maximum Length of Pair Chain](maximum-length-of-pair-chain-646.md)
- [The row that teaches the reading](../notes/02-activity-selection.md)
