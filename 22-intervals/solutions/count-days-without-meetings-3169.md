# 3169. Count Days Without Meetings

## The statement

You are given a positive integer days, the number of days an employee is available starting from day 1, and a two-dimensional array meetings where meetings[i] is the inclusive start and end day of a meeting. Return the number of days with no meeting. The meetings may overlap.

## Hints

1. A meeting is a closed interval of days, so the days it covers are its end minus its start plus one.
2. The covered days are the union of the meeting intervals, and overlapping meetings must not be counted twice.
3. Sort the starts and the ends separately and pair them by position: that gives the union without building it.

## The solution

```java
    /** The number of days with no meeting. */
    public static long countDays(int days, int[][] meetings) {
        int n = meetings.length;
        if (n == 0) {
            return days;
        }
        long[] starts = new long[n];
        long[] ends = new long[n];
        for (int i = 0; i < n; i++) {
            starts[i] = meetings[i][0];
            ends[i] = meetings[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        long covered = 0;
        long runStart = starts[0];
        for (int i = 0; i < n; i++) {
            boolean last = i == n - 1;
            if (last || starts[i + 1] > ends[i]) {
                covered += ends[i] - runStart + 1;
                if (!last) {
                    runStart = starts[i + 1];
                }
            }
        }
        return days - covered;
    }
```

## What it costs

Two sorts and one pass, so O(n log n) in the number of meetings, with two arrays of ends and starts as the extra space. Marking every day instead costs time proportional to the number of days, which the constraints make impossible at the top end.

## On the official examples

- Ten days with meetings 5 to 7, 1 to 3 and 9 to 10 leaves 2, the 4th and the 8th.
- Five days with meetings 2 to 4 and 1 to 3 leaves 1, the 5th.
- Six days with one meeting 1 to 6 leaves 0.

The demo prints these as `q3169 first 2 brute 2`, `q3169 second 1 brute 1` and `q3169 third 0 brute 0`.

## Why the pairing is right

Sorting the ends on their own is the step that makes this work. After both sorts, the end at position k closes the k-th piece of the union, because an end that sorts earlier cannot belong to a piece that starts later. Walking the starts in order, a start inside the open piece extends nothing and a start past the open end closes the piece and opens a new one at itself. Overlap and containment both fall out of that walk, so no interval has to be examined twice.

## Where to read next

- [Practice](../problem-sets/sep-practice.md)
- [The ledger](../worked-examples/sep-ledger.md)
- [Pairing a start with an end](../../patterns/start-end-pairing.md)
- [Chapter 22](../README.md)

![Diagram: count days without meetings](../diagrams/sep-solution-3169.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort the meeting starts] --> B[Sort the meeting ends]
    B --> C[Walk the starts together]
    C --> D[Add each closed piece]
    D --> E[Subtract from the total days]
```

</details>
