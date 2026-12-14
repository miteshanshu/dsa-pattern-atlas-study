# 757. Set Intersection Size At Least Two

## The statement

Given intervals of integers, choose the fewest points so that every interval contains at least two of them, and return how many points are needed.

## Hints

1. Sort on the right end, so an interval is handled after every interval that ends before it.
2. Count how many chosen points already lie inside the current interval.
3. When one is missing, add the interval's right end; when two are missing, add the right end and the value just below it.

## The solution

```java
    /** The fewest points so that every interval holds at least two. */
    public static int intersectionSizeTwo(int[][] intervals) {
        int[][] sorted = Arrays.copyOf(intervals, intervals.length);
        Arrays.sort(sorted, (a, b) -> a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(b[0], a[0]));
        List<Integer> chosen = new ArrayList<>();
        for (int[] interval : sorted) {
            int start = interval[0];
            int end = interval[1];
            int inside = 0;
            for (int point : chosen) {
                if (point >= start && point <= end) {
                    inside++;
                }
            }
            int candidate = end;
            while (inside < 2 && candidate >= start) {
                if (!chosen.contains(candidate)) {
                    chosen.add(candidate);
                    inside++;
                }
                candidate--;
            }
        }
        return chosen.size();
    }
```

## What it costs

One sort and one pass, and the chosen points are kept in a list that the pass reads. On the official limits that is fast enough, and the count is at most twice the number of intervals.

## On the official examples

- [1, 3], [3, 7] and [8, 9] need five points: two in the first interval, two more in the second, and two in the third.
- [1, 3], [1, 4], [2, 5] and [3, 5] need three: points 2, 3 and 4 cover every interval.

## Why the right end is where the points go

An interval that ends earlier cannot be helped by a point placed after its end, so the only useful points are at or below it. Placing them as far right as possible leaves them available to the intervals that come later, which is the same reasoning as keeping the interval that ends first.

![Diagram: points in every interval](../diagrams/nov-solution-757.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the right end] --> B[Count points inside]
    B --> C[Two inside, nothing to do]
    C --> D[Else add the right end]
    D --> E[And the value below if needed]
```

</details>
