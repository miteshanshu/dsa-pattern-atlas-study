# 1326. Minimum Number of Taps to Open to Water a Garden

## The statement

A tap at position i waters the closed interval from i minus its range to i plus its range, clipped to the garden. Return the fewest taps that water every point from 0 to n, or minus one when no set of taps does.

## Hints

1. Turn each tap into the furthest right end reachable from every position it can water.
2. Walk the garden one reach at a time, taking the tap that extends the covered prefix furthest.
3. If no tap reaches past the covered prefix, the garden has a gap and the answer is minus one.

## The solution

```java
    /** The fewest taps that water every point from 0 to n, or minus one when no set does. */
    public static int minTaps(int n, int[] ranges) {
        int[] reach = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            int left = Math.max(0, i - ranges[i]);
            int right = Math.min(n, i + ranges[i]);
            reach[left] = Math.max(reach[left], right);
        }
        int taps = 0;
        int covered = 0;
        int furthest = 0;
        int next = 0;
        while (covered < n) {
            taps++;
            int best = furthest;
            while (next <= covered && next <= n) {
                best = Math.max(best, reach[next]);
                next++;
            }
            if (best <= covered) {
                return -1;
            }
            furthest = best;
            covered = best;
        }
        return taps;
    }
```

## What it costs

One pass to build the reach table, one pass over the garden and one pass over the positions, so the time is linear in n and the extra space is one array of n plus one.

## On the official examples

- n = 5 with ranges `3 4 1 1 0 0` gives 1: the tap at position 1 reaches from 0 to 5 on its own.
- n = 3 with ranges all zero gives minus one: each tap waters only its own point, so the garden between the points stays dry.
- n = 7 with ranges `1 2 1 0 2 1 0 1` gives 3: the taps at 1, 4 and 7 cover the garden in three reaches.

The demo prints these as `q1326 first 1 brute 1`, `q1326 second -1 brute -1` and `q1326 third 3 brute 3`.

## Why the garden is not a set of points

The second example is the one that catches a reading which treats the garden as points. If only the points 0 to n had to be wet, four taps would do it, one per point, and the answer would be 4. The garden is the whole stretch between the points, so a tap that reaches only its own position leaves the ground either side of it dry, and no number of such taps closes the gap.

The row's search checks exactly that: it merges the chosen taps' intervals and asks whether the union covers the garden without a break, which is why the search and the reading agree on every small garden the tests try.

## Where to read next

- [Practice](../problem-sets/mna-practice.md)
- [Why the shot goes at the right end](../explanations/mna-scan.md)
- [Interval stabbing with a greedy shot](../../patterns/interval-stabbing.md)
- [Chapter 21](../README.md)

![Diagram: minimum taps for a garden](../diagrams/mna-solution-1326.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Each tap becomes the furthest end it reaches] --> B[Walk the garden from zero]
    B --> C[Open the tap that extends the prefix furthest]
    C --> D[If none extends it the garden has a gap]
    D --> E[Otherwise count one and carry on]
```

</details>
