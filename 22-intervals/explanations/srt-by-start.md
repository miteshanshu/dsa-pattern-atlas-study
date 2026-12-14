# Why the later start answers coverage

## The rule

Sort on the left end and one pass is enough for questions about coverage and containment, because a covering interval never starts later than the interval it covers. Carrying the largest right end seen so far, an interval is inside the covered region exactly when its start is not past that end.

```java
    /** How many neighbouring pairs share a point once the list is sorted on the left end. */
    public static int adjacentOverlaps(int[][] intervals) {
        int[][] sorted = sortedByStart(intervals);
        int touching = 0;
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= sorted[i - 1][1]) {
                touching++;
            }
        }
        return touching;
    }
```

## Neighbouring pairs

The same order answers a second question: after sorting on the left end, two intervals that touch are never separated by a third one, so counting neighbouring pairs counts the joins a merge would make. That is why a merge walks in start order and why the row's `adjacentOverlaps` reads the sorted list once.

The lesson's four intervals have exactly one touching neighbouring pair in start order, 1 to 4 against 2 to 2, and the pair 2 to 2 against 3 to 5 does not touch because 3 is past 2.

## Why the start order cannot be used for fitting

The fitting question needs the end order and cannot be answered in start order, because the interval that starts first may end last and block everything after it. The nested lesson collection shows it: 1 to 10 starts first and covers everything, so a start-order reading that kept it would keep one interval where two are possible.

That asymmetry is the reason the chapter treats the two keys as one technique with two questions rather than as two techniques.

## What the row checks

The start order is verified monotone on the start, with ties broken on the end, and the touching count is compared against the lesson cases. The fitting count is checked separately against the subset search, so a wrong key cannot hide behind a right answer.

![Diagram: why the later start answers coverage](../diagrams/srt-by-start.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the left end] --> B[A covering interval starts no later]
    B --> C[Carry the largest right end]
    C --> D[Count the survivors in one pass]
    D --> E[Neighbouring pairs are the joins]
```

</details>
