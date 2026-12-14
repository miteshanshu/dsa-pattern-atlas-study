# Solution: Max Value of Equation (1499)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1499: points are sorted by strictly increasing `x`. Return the maximum of `yi + yj + |xi - xj|` over pairs `i < j` with `|xi - xj| <= k`. A valid pair is guaranteed to exist. Official limits: `2 <= points.length <= 100000`, coordinates from -100000000 to 100000000, and `0 <= k <= 200000000`.

![Diagram: Solution: Max Value of Equation (1499)](../diagrams/deque-min-solution-1499.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["New point j arrives"] --> B
 B["Front farther than k? Expire it"] --> C
 C["Front gives best y minus x"] --> D
 D["Pop weaker tails, append j"]
```

</details>

[Editable diagram](../diagrams/deque-min-solution-1499.mmd).

## Approach

Because `x` is increasing, `|xi - xj| = xj - xi` for `i < j`. So the value is `(yi - xi) + (yj + xj)`. For each `j`, the best partner is the earlier point inside distance `k` with the largest `yi - xi`. That is a window maximum over a key, where the window is defined by `x` distance instead of by count.

Keep a deque of indices with non-increasing `y - x`. For each `j`: expire front points with `xj - xi > k`, combine `j` with the front if the deque is not empty, then pop tail points whose `y - x` is not better than `j` and append `j`. Because `x` only grows, an expired point stays expired for every later `j`.

## Native code

```java
/** Standalone solution: maximise yi + yj + xj - xi over pairs with xj - xi at most k. */
public final class PointEquationWindow {
    public int findMaxValueOfEquation(int[][] points, int k) {
        int n = points.length;
        int[] deque = new int[n];
        int head = 0, tail = 0;
        long best = Long.MIN_VALUE;
        for (int j = 0; j < n; j++) {
            while (tail > head && points[j][0] - points[deque[head]][0] > k) head++;
            if (tail > head) {
                int i = deque[head];
                best = Math.max(best, (long) points[i][1] - points[i][0] + points[j][1] + points[j][0]);
            }
            long mine = (long) points[j][1] - points[j][0];
            while (tail > head && (long) points[deque[tail - 1]][1] - points[deque[tail - 1]][0] <= mine) tail--;
            deque[tail++] = j;
        }
        return (int) best;
    }
}
```

## Complexity

Time O(n). Space O(n). The sum of two coordinates and a difference reaches about 4 * 10^8, which still fits in `int`, but the intermediate `y - x` and the sum use `long` and the result is cast at the end. The best starts at the lowest `long`, and the guarantee that a pair exists means it is always replaced.

## What was tested

The native class returns 4 and 3 on the two official examples. It matches a direct check of every pair within distance `k` on 4000 random point sets of 2 to 31 points, with `y` from -10 to 10 and `k` from 0 to 11, skipping sets where no pair exists because the official contract forbids them. Two points at the extreme coordinates, `(-100000000, 100000000)` and `(100000000, 100000000)` with `k = 200000000`, give 400000000. These are local checks, not an online verdict.

## Mistakes to avoid

Pairing `j` with itself by pushing before reading the front. Expiring by index count instead of by `x` distance. Keeping the deque by `y` instead of `y - x`. Forgetting that a deque can be empty after expiry.

## A dry run on the first official example

Points (1,3), (2,0), (5,10), (6,-10), `k = 1`. The official answer is 4.

- **j 0.** The deque is empty, so no pair. Push point 0, whose key `y - x` is 2.
- **j 1, point (2,0).** Point 0 is at distance 1. Value 2 + (0 + 2) = 4. Best 4. The key of point 1 is -2, which is less than 2, so both stay.
- **j 2, point (5,10).** Point 0 is at distance 4 and point 1 at distance 3, both over 1, so both expire. No pair. Push point 2, key 5.
- **j 3, point (6,-10).** Point 2 is at distance 1. Value 5 + (-10 + 6) = 1. Best stays 4.

The answer is 4.

## Why this is a window extreme

Once the pair value is split into a part that depends on `i` and a part that depends on `j`, the `i` part is the only thing that has to be maximised, over the points still in reach. That is a sliding window maximum with a distance based window.
