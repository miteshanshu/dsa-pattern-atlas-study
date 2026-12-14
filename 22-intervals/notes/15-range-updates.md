# 15. Range Updates

## The problem in one line

Many inclusive range updates land on one array and the values are wanted only afterwards. Record each update in two cells and rebuild every value with one prefix walk.

## The convention first

An update over left to right is inclusive at both ends, so its end mark belongs one cell past the right end. The marks array therefore has one more cell than the array, which is what lets an update that reaches the last position still find a home for its end mark.

## Two marks per update

An update adds its delta where it starts and takes the same delta away just past where it stops:

```java
    /** The values after every inclusive update {@code [left, right, delta]}. */
    public static long[] applyUpdates(int n, int[][] updates) {
        long[] marks = new long[n + 1];
        for (int[] update : updates) {
            marks[update[0]] += update[2];
            marks[update[1] + 1] -= update[2];
        }
        long[] values = new long[n];
        long running = 0;
        for (int i = 0; i < n; i++) {
            running += marks[i];
            values[i] = running;
        }
        return values;
    }
```

## Why one walk is enough

The running total at a position has collected the start of every update that covers it and the end of every update that has already finished, so the two cancel exactly where they should. Nothing is read between updates, which is the assumption that makes the batching safe.

## On the lesson runs

The lesson is 1 to 3 by 2, 2 to 4 by 3 and 0 to 2 by 1 on an array of five, which ends as 1, 3, 6, 5 and 3. One update over 0 to 2 by 5 on three cells ends as 5, 5 and 5. No updates leave four zeros. A single cell updated by 7 on an array of two ends as 0 and 7. Two updates, 0 to 1 by -3 and 2 to 3 by 4, end as -3, -3, 4 and 4, and a 5 followed by a -5 over the same range leaves three zeros.

## Coverage as the same machinery

With every delta set to one the same array counts how many ranges cover each position, which answers the busiest position and the first position reaching a target:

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

## What it costs

One step per update to write its two marks, then one step per position to rebuild, so the updates plus the length, whatever the ranges are. Applying each update cell by cell would cost the range lengths instead.

## What the marks do not answer

The marks answer the values after the batch, never a value in the middle of it. An update that has to be read before the next one arrives needs a structure that can answer a read, not a batch.

![Diagram: range updates](../diagrams/15-range-updates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[An update over a range] --> B[Add its delta at the start]
    B[Add its delta at the start] --> C[Subtract it past the end]
    C[Subtract it past the end] --> D[One prefix walk]
    D[One prefix walk] --> E[Every value recovered]
```

</details>
