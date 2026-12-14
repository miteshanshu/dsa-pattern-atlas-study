# The readings the marks give

## The rule

With unit deltas the running total is a coverage count, so one batch answers how many ranges cover each position, the largest coverage, and the first position reaching a target.

```java
    /** How many of the ranges cover each position. */
    public static int[] coverage(int n, int[][] ranges) {
        long[] values = applyUpdates(n, unitUpdates(ranges));
        int[] counts = new int[n];
        for (int i = 0; i < n; i++) {
            counts[i] = (int) values[i];
        }
        return counts;
    }
```

```java
    /** The largest coverage any position reaches. */
    public static int maxCoverage(int n, int[][] ranges) {
        int best = 0;
        for (int count : coverage(n, ranges)) {
            best = Math.max(best, count);
        }
        return best;
    }
```

```java
    /** The first position covered by at least this many ranges, or -1 when none is. */
    public static int firstCoveredBy(int n, int[][] ranges, int target) {
        int[] counts = coverage(n, ranges);
        for (int i = 0; i < n; i++) {
            if (counts[i] >= target) {
                return i;
            }
        }
        return -1;
    }
```

## Why coverage is the same machinery

A range is an update by one, so the coverage count is the value array of the same batch. Nothing about the batching changes: the ranges are written as two marks and the counts come out of one walk.

## The three questions

The largest coverage is the busiest position, which is the answer to a placement question like how many rooms or cars are needed at once. The first position reaching a target is the earliest moment a load is met. Both read the same array, so asking all three costs one walk rather than three.

## Where it stops

Coverage counts ranges, so it cannot say which ranges cover a position, and a weighted version needs the deltas to carry the weights rather than ones. A read between updates breaks the batching entirely, because the marks are only meaningful once every update is known.

## On the lesson

Three ranges, 0 to 2, 1 to 3 and 2 to 4, over five positions give coverage 1, 2, 3, 2 and 1, with a largest coverage of 3, the first position covered twice at 1, and no position covered four times.

## Where to read next

- [Two marks and a running total](../explanations/rng-marks.md)
- [The readings side by side](../comparisons/rng-forms.md)
- [Range update with a final prefix](../../patterns/range-update-final-prefix.md)

![Diagram: the readings the marks give](../diagrams/rng-readings.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Unit deltas] --> B[Coverage per position]
    B[Coverage per position] --> C[The largest coverage]
    C[The largest coverage] --> D[The first position reaching a target]
```

</details>
