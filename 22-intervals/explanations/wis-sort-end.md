# Sorting by end, then searching backwards

## The rule

Sort the jobs by end. Every job that can precede a given job then sits before it, so the compatible set is a prefix and the last member of that prefix is the only one the recurrence needs.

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

## Why sorting by end is the right order

A job can precede another exactly when it ends no later than the other starts. Sorting by end makes that a statement about position rather than about time, so the compatible jobs form a prefix, and a prefix has a last element. Sorting by start instead would leave the compatible set scattered.

## Why the search is a binary search

The ends are sorted, so the test "does this job end before that one starts" is monotone along the array: true for a prefix, false after it. A binary search therefore finds the boundary in the logarithm of the jobs, and it keeps the largest index that passes, which is the last compatible job.

## What the demo prints

On the lesson the sorted order is 1 to 3, 2 to 5, 4 to 6 and 6 to 7, and the last compatible index is none, none, 0 and 2. The first two jobs have nothing before them, the third can follow the first, and the fourth can follow the third.

## Where it goes wrong

A search that keeps the first index that fails instead of the last that passes returns a job that overlaps, and a search over starts rather than ends finds nothing at all. Both mistakes leave the recurrence reading the wrong prefix.

## Where to read next

- [The recurrence](../explanations/wis-dp.md)
- [Weighted interval scheduling](../../patterns/weighted-interval-scheduling.md)
- [Binary search complexity](../../patterns/binary-search-complexity.md)

![Diagram: sorting by end](../diagrams/wis-sort-end.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort by end] --> B[Every earlier job ends no later]
    B[Every earlier job ends no later] --> C[Binary search the rightmost that fits]
    C[Binary search the rightmost that fits] --> D[One index per job]
```

</details>
