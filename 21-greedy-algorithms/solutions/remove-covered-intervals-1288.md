# 1288. Remove Covered Intervals

## The statement

Given a list of intervals, remove every interval that is covered by another interval, and return how many remain. An interval [a, b) is covered by [c, d) when c is at most a and d is at least b.

## Hints

1. A covering interval starts no later and ends no earlier, so sorting on the left end puts every cover before the interval it covers.
2. For equal left ends the longer interval comes first, so it covers the shorter one.
3. Then a single scan with the largest right end seen so far counts the survivors.

## The solution

```java
    /** How many intervals remain after removing the covered ones. */
    public static int removeCoveredIntervals(int[][] intervals) {
        int[][] sorted = Arrays.copyOf(intervals, intervals.length);
        Arrays.sort(sorted, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(b[1], a[1]));
        int kept = 0;
        int maxEnd = 0;
        for (int[] interval : sorted) {
            if (kept == 0 || interval[1] > maxEnd) {
                kept++;
                maxEnd = interval[1];
            }
        }
        return kept;
    }
```

## What it costs

One sort and one scan, so the time is that of the sort and the extra space is the copy the sort is made on.

## On the official examples

- [1, 4], [3, 6] and [2, 8] leave two: [1, 4] is covered by [2, 8], and the other two survive.
- [1, 4] and [2, 3] leave one, because [2, 3] is inside [1, 4].

## Why the largest right end is the state

After the sort, an interval can only be covered by something already scanned, because a cover never starts later. So the only question about an interval is whether some earlier interval reaches at least as far right, and the maximum right end answers exactly that.

![Diagram: covered intervals](../diagrams/nov-solution-1288.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort left up, right down] --> B[Carry the largest right end]
    B --> C[Right end beats it]
    C --> D[Keep and raise the maximum]
    D --> E[Else it is covered]
```

</details>
