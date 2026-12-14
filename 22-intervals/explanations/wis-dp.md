# The recurrence

## The rule

The best total up to a job is the larger of two numbers: the best total up to the job before it, and its own weight plus the best total up to the last job that can precede it.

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

## Why one dimension is enough

Because the compatible jobs form a prefix, the answer for a job depends only on answers for earlier positions. That is what makes a single array of best totals enough, with one extra cell at the front holding zero so an empty prefix needs no special case.

## Why skipping is in the recurrence

A job with a large weight can still lose to two lighter jobs that fit around it, so taking every job that fits is not an option. The skip branch is what carries the better answer forward, and the take branch adds the weight to the best prefix that ends before the job starts.

## The count and the weight

Setting every weight to one turns the same recurrence into a count of non-overlapping intervals, which is the reading the greedy sort-by-end rule answers without any table. The two agree because a unit weight makes the count the only thing there is to maximise.

## What it costs

One pass over the sorted jobs with one binary search each, so the sort plus the jobs times the logarithm of the jobs, and one value per job of space.

## Where to read next

- [Sorting by end](../explanations/wis-sort-end.md)
- [The two readings side by side](../comparisons/wis-forms.md)
- [The ledger](../worked-examples/wis-ledger.md)

![Diagram: the recurrence](../diagrams/wis-dp.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Best up to the job before] --> B[Or take this job]
    B[Or take this job] --> C[Plus the best before the last that fits]
    C[Plus the best before the last that fits] --> D[The larger of the two]
```

</details>
