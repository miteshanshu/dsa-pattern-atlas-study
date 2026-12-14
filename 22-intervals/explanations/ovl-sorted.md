# Why the neighbour is enough

## The rule

Sort on the left end. An interval shares a point with the one before it exactly when it starts no later than that one ends. If it does, the answer is yes and the walk stops; if it does not, no earlier interval can reach it either, because the list is sorted and everything earlier starts no later than the neighbour does.

That last step is the whole reason the test is one pass. Without the sort the same loop would miss pairs that are not adjacent, and with the sort there is nothing to miss.

```java
        int[][] sorted = sortedByStart(intervals);
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= sorted[i - 1][1]) {
                return true;
            }
        }
        return false;
```

## Why the right end is the wrong key here

Sorting on the right end puts the intervals that end earliest first, which is the order for choosing how many fit. It says nothing about which intervals start inside another, so the adjacent check in that order answers a different question and would miss overlaps.

## Why the boundary has to be stated

Closed intervals that meet at one point share it, so 1 to 5 and 5 to 8 overlap and the room cannot take both. Half-open intervals do not share that point, so the same pair is fine. The row uses closed intervals and says so, because the difference is exactly one meeting that starts when another ends.

## What it costs

One sort and one pass. The sort is what makes the pass enough, which is why the reading is written as a sort followed by a comparison rather than as a loop over pairs.

## What the row checks

The test is compared with the pair count on every triple from a small pool, on two hundred random collections in the tests and three hundred in the harness. The pair count is the definition: two intervals share a point when each starts no later than the other ends.

![Diagram: why the neighbour is enough](../diagrams/ovl-sorted.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the left end] --> B[Compare with the neighbour]
    B --> C[Nothing earlier can reach back]
    C --> D[One pass decides it]
```

</details>
