# 436. Find Right Interval

## The statement

Each interval in a list has a right interval: an interval that starts at or after this one ends, with the smallest such start. Return the index of that interval in the given list, or -1 when there is none. Every start is distinct.

## Hints

1. The answer depends only on the starts, so sort them once.
2. Carry the original index through the sort, because the answer is a position in the input.
3. For each interval, search the sorted starts for the first one that is not before its end.

## The solution

```java
    /** For each interval, the original index of the first interval to start at or after its end, or -1. */
    public static int[] rightInterval(int[][] intervals) {
        int n = intervals.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(intervals[one][0], intervals[other][0]));
        int[] starts = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[order[i]][0];
        }
        int[] out = new int[n];
        for (int i = 0; i < n; i++) {
            int end = intervals[i][1];
            int position = firstAtLeast(starts, end);
            out[i] = position == n ? -1 : order[position];
        }
        return out;
    }
```

## What it costs

The sort dominates, so the time is that of sorting the starts plus a logarithm for each of the n searches, and the extra space is the sorted order and the sorted starts.

## On the official examples

The single interval 1 to 2 answers -1, because nothing starts at or after 2. The intervals 3 to 4, 2 to 3 and 1 to 2 answer -1, 0 and 1: the first has no interval starting at or after 4, the second is followed by 3 to 4 at position 0, and the third by 2 to 3 at position 1. The nested 1 to 4, 2 to 3 and 3 to 4 answer -1, 2 and -1: the third interval is the only one that starts at or after 3, and it sits at position 2.

## Why the index has to travel

Sorting the intervals would lose the answer, because the question names positions in the input. Sorting an array of indices by the start of the interval at that index keeps both: the sorted starts come out in order, and the index that produced each start comes with it.

## Where to read next

- [Practice](../problem-sets/ins-practice.md)
- [The ledger](../worked-examples/ins-ledger.md)
- [Sorting with a greedy merge](../../patterns/sorting-greedy-merge.md)
- [Chapter 22](../README.md)

![Diagram: Find Right Interval](../diagrams/ins-solution-436.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort by start with the index] --> B[Search the sorted starts]
    B --> C[Answer with the index]
```

</details>
