# 5. Remove Overlapping Intervals

## The problem in one line

Sort on the right end and keep the interval that finishes first whenever the last kept one is behind it; what has to be removed is the length of the list minus what is kept.

## The rule

An interval contributes one thing to whatever comes after it: the point at which it is free. The interval that ends earliest leaves the largest stretch behind it, so keeping it can never be worse than keeping any other, and the same argument repeats on what is left. That is the exchange argument the guide this row reuses sets out.

The row uses closed intervals, so two intervals that meet at one point cannot both stay.

## On the lesson runs

The lesson is 1 to 2, 2 to 3, 3 to 4 and 1 to 3. Sorted on the right end they are 1 to 2, 2 to 3, 1 to 3 and 3 to 4. The rule keeps 1 to 2, skips 2 to 3 and 1 to 3 because both share a point with it, and keeps 3 to 4 because 3 is past 2. Two are kept and two are removed.

Intervals 1 to 2, 4 to 5 and 7 to 8 keep all three and remove none. Three copies of 1 to 3 keep one and remove two. The nested collection 1 to 10, 2 to 3 and 4 to 5 keeps the two inner intervals and removes the container. An empty list keeps nothing. Two hundred random collections agree with a search over every subset.

## The code

```java
    /** How many intervals can be kept so that no two share a point, taking the one that ends first. */
    public static int maxKeep(int[][] intervals) {
        int[][] sorted = sortedByEnd(intervals);
        int kept = 0;
        boolean started = false;
        int lastEnd = 0;
        for (int[] interval : sorted) {
            if (!started || interval[0] > lastEnd) {
                kept++;
                lastEnd = interval[1];
                started = true;
            }
        }
        return kept;
    }
```

## What it costs

The sort dominates, so the time is that of sorting the list and the scan after it is linear. The extra space is the sorted copy, and the input list is left alone.

## What the rule stops doing

The rule answers how many intervals can stay, not which ones earn the most. Once the intervals carry weights the choice stops being greedy, because a heavy interval may be worth more than two light ones that fit around it, and the row's weighted reading is a dynamic program over the same end order.

## Where to read next

- [Practice](../problem-sets/rmv-practice.md)
- [The ledger](../worked-examples/rmv-ledger.md)
- [Sort by ending time](../../patterns/sort-by-ending-time.md), the guide this row reuses
- [Chapter 22](../README.md)

![Diagram: remove overlapping intervals](../diagrams/05-remove-overlapping-intervals.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the right end] --> B[Keep the one that ends first]
    B --> C[Skip what shares a point]
    C --> D[Count the rest as removed]
```

</details>
