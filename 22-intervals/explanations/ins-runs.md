# The same walk reads runs

## The rule

A sorted list of numbers can be read as runs of consecutive values by the same carried-end walk the insert uses: hold the end of the open run and continue it while the next value is exactly one past that end. Anything else starts a new run.

```java
    /** The runs of consecutive values in a sorted list, as closed pairs. */
    public static int[][] runsOf(int[] sorted) {
        List<int[]> out = new ArrayList<>();
        int i = 0;
        while (i < sorted.length) {
            int start = sorted[i];
            int end = start;
            while (i + 1 < sorted.length && sorted[i + 1] == end + 1) {
                i++;
                end = sorted[i];
            }
            out.add(new int[] {start, end});
            i++;
        }
        return out.toArray(new int[0][]);
    }
```

## Why it is the same walk

The insert continues a piece while the next start is no later than the carried end; the run reading continues a run while the next value is exactly one past the carried end. Both decisions depend only on the carried end and the next value, so both are one pass over an ordered list, and neither needs to look further than one position ahead.

The difference is the boundary rule. The insert joins anything that shares a point, so a value that equals the carried end would be inside; the run reading joins only values that step by one, so two equal values would start a new run. That is why the two are written as separate readings even though they share a shape.

## On the lesson runs

The list 0, 1, 2, 4, 5, 7 gives the runs 0 to 2, 4 to 5 and 7 to 7, which the row prints as 0->2, 4->5 and 7. The list 0, 2, 3, 4, 6, 8, 9 gives 0, 2->4, 6 and 8->9. An empty list gives no runs, and a single value gives one run of one.

## Why the arrow only appears for a longer run

A run of one is written as the value alone, because 7->7 says nothing that 7 does not. The tests state both shapes, since the writing is where this problem is usually lost.

## What it costs

The time is the length of the list and the extra space is the runs, which are at most as many as the values.

![Diagram: the run reading](../diagrams/ins-runs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Carry the open run] --> B[Next value one past]
    B --> C[Continue the run]
    C --> D[Otherwise start one]
```

</details>
