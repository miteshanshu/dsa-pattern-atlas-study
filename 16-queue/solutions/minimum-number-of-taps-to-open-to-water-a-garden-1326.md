[Queue](../README.md) | [Repository root](../../README.md)

# 1326. Minimum Number of Taps to Open to Water a Garden

## What the problem asks

A garden runs from zero to `n`, and a tap sits at every whole point. The tap at point `i` waters the interval from `i - ranges[i]` to `i + ranges[i]`, cut to the garden. The question is the fewest taps that water every point of the garden, or minus one when no choice of taps does.

The official contract is at https://leetcode.com/problems/minimum-number-of-taps-to-open-to-water-a-garden/ and its examples answer `1` and `-1`.

## Three hints, in order

- Turn each tap into the furthest point it reaches from its left edge, and keep the best reach per left point.
- Keep the point already covered and take the furthest reach among the points up to it.
- If that reach does not pass the covered point, the garden cannot be watered; otherwise count the tap and move the covered point to the reach.

## The solution

```java
    public static int minTaps(int n, int[] ranges) {
        if (ranges == null || ranges.length != n + 1) {
            throw new IllegalArgumentException("a garden of n needs n + 1 taps");
        }
        if (n < 1) {
            throw new IllegalArgumentException("a garden is at least one unit long");
        }
        for (int range : ranges) {
            if (range < 0) {
                throw new IllegalArgumentException("a range is zero or more");
            }
        }
        int[] reach = new int[n + 1];
        for (int tap = 0; tap <= n; tap++) {
            int left = Math.max(0, tap - ranges[tap]);
            int right = Math.min(n, tap + ranges[tap]);
            reach[left] = Math.max(reach[left], right);
        }
        int taps = 0;
        int covered = 0;
        int farthest = 0;
        while (covered < n) {
            int next = farthest;
            for (int point = 0; point <= covered; point++) {
                next = Math.max(next, reach[point]);
            }
            if (next <= covered) {
                return -1;
            }
            taps++;
            farthest = next;
            covered = next;
        }
        return taps;
    }
```

The first pass turns the taps into reaches, and the second walks forward: at each step it takes the furthest reach among the points already covered, which is the same rule the row's tank uses when it decides that a dry prefix cannot be part of the answer.

## What it costs

- One pass to build the reaches and one pass over the covered points.
- One array of `n + 1` reaches, and no queue and no sort.
- The covered point only moves forward, so no point is visited twice.

## What the tests check

- Both official examples, which answer 1 and -1.
- A garden of one unit with a tap that covers it from either side, which answer 1 and 1.
- A garden of two units covered by one tap, and a garden of four units whose gap is covered by one tap in the middle, which answer 1 and 1.
- A longer garden, which answers 2.
- A short range list, a garden of no length and a negative range, all refused.
- The agreement with a slow reach on four hundred random gardens.

![Diagram: reaches, the furthest point, the count](../diagrams/ct-solution-1326.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Taps reach intervals"]
 A --> B["Cover the furthest point"]
 B --> C["Count the taps"]
```

</details>
