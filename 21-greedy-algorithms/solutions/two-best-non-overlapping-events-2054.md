# 2054. Two Best Non-Overlapping Events

## The statement

Given events as a start, an end and a value, choose at most two that do not overlap so that the sum of their values is as large as possible.

## Hints

1. Sort the events by their end.
2. For each event, the best single event that finishes before it starts is a prefix question.
3. Keep a running maximum of the values seen so far, and binary search the sorted ends.

## The solution

```java
    /** The largest value of at most two events that do not overlap. */
    public static int maxTwoEvents(int[][] events) {
        int n = events.length;
        int[][] sorted = new int[n][];
        for (int i = 0; i < n; i++) {
            sorted[i] = new int[] {events[i][0], events[i][1], events[i][2]};
        }
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[1], b[1]));
        int[] ends = new int[n];
        int[] bestUpTo = new int[n];
        for (int i = 0; i < n; i++) {
            ends[i] = sorted[i][1];
            bestUpTo[i] = Math.max(i == 0 ? 0 : bestUpTo[i - 1], sorted[i][2]);
        }
        int best = 0;
        for (int i = 0; i < n; i++) {
            int start = sorted[i][0];
            int value = sorted[i][2];
            best = Math.max(best, value);
            int j = lastEndBefore(ends, start);
            if (j >= 0) {
                best = Math.max(best, value + bestUpTo[j]);
            }
        }
        return best;
    }

    private static int lastEndBefore(int[] ends, int start) {
        int lo = 0;
        int hi = ends.length - 1;
        int found = -1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (ends[mid] < start) {
                found = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return found;
    }
```

## What it costs

One sort, one prefix pass and one binary search per event, so the time is the sort's plus a logarithmic step each, and the extra space is two arrays of the same length as the input.

## On the official examples

- `1-3 worth 2`, `4-5 worth 2`, `2-4 worth 3` gives 4: take the first and the second, since the middle one overlaps both.
- `1-3 worth 2`, `4-5 worth 2`, `1-5 worth 5` gives 5: take the single wide event, because every pair is worth 4.
- `1-5 worth 3` three times gives 3: all three overlap, so only one can be taken.

The demo prints these as `q2054 first 4 brute 4`, `q2054 second 5 brute 5` and `q2054 third 3 brute 3`.

## Why the plain greedy pick fails

Taking the most valuable event first and then the best that fits around it can miss. The second example is exactly that case: the most valuable event is the wide one, and the best answer is to take it alone, which the greedy pick also finds, but a cheaper event that leaves room for two others would defeat it.

What is safe is the sort. Once the events are sorted by end, the best partner for any event is decided by its start alone, and a prefix maximum answers that question for every event in one pass. That is why this page belongs in a greedy chapter even though the answer is a table: the ordering is the greedy part, and the table only reads it.

## Where to read next

- [Practice](../problem-sets/mna-practice.md)
- [The ledger](../worked-examples/mna-ledger.md)
- [Interval stabbing with a greedy shot](../../patterns/interval-stabbing.md)
- [Chapter 21](../README.md)

![Diagram: two best non-overlapping events](../diagrams/mna-solution-2054.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort the events by their end] --> B[Keep a prefix maximum of values]
    B --> C[For each event find the last end before its start]
    C --> D[Add its value to that prefix best]
    D --> E[Take the largest of all of them]
```

</details>
