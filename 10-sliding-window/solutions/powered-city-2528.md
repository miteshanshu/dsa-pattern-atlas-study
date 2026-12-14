# Solution: Maximize the Minimum Powered City (2528)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2528: given a 0-indexed integer array `stations` where `stations[i]` is the number of power stations in city `i`, a station in city `i` powers every city `j` with `|i - j| <= r`. The power of a city is the number of stations that power it. The government will build `k` more stations, each in any city and with the same range, and may build several in one city. Return the maximum possible minimum power of a city. Official limits: `1 <= n <= 10^5`, `0 <= stations[i] <= 10^5`, `0 <= r <= n - 1` and `0 <= k <= 10^9`.

![Diagram: Solution: Maximize the Minimum Powered City (2528)](../diagrams/window-feasibility-solution-2528.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Power of each city, from prefix sums"] --> B
 B["Guess a target T for the minimum"] --> C
 C["Left to right: add stations at the far edge of range"] --> D
 D["Used at most k: yes, try higher"]
```

</details>

[Editable diagram](../diagrams/window-feasibility-solution-2528.mmd).

## Approach

Search over the answer. Let `reach(T)` be true when every city can get power at least `T` with at most `k` new stations. If `T` can be reached, `T - 1` can too, since the same stations work, so the answers are yes up to an edge and no after it. The search starts at the smallest current power, which needs no new station, and ends at the total number of stations plus `k`, since no city can have more. To check one `T`, first compute the power of each city with prefix sums. Then walk the cities from left to right and keep `inRange`, the number of new stations that cover the current city. When a city is short by `need`, place `need` new stations at the farthest city that still covers it, which is `min(n - 1, i + r)`. These stations still cover city `i` and reach as far to the right as they can, so they help as many later cities as possible. Add `need` to a running total and stop with no if it passes `k`. A station placed at position `p` stops covering at city `p + r + 1`, so at each city the stations placed at `i - r - 1` leave the running count.

## Native code

```java
/** Standalone solution: the best minimum power, by binary search on the answer with a greedy scan that tracks the stations added in range. */
public final class PoweredCityWindow {
    private static boolean canReach(long[] power, int r, long k, long target) {
        int n = power.length;
        long[] added = new long[n];
        long inRange = 0, used = 0;
        for (int i = 0; i < n; i++) {
            if (i - r - 1 >= 0) inRange -= added[i - r - 1];
            long need = target - (power[i] + inRange);
            if (need > 0) {
                used += need;
                if (used > k) return false;
                added[Math.min(n - 1, i + r)] += need;
                inRange += need;
            }
        }
        return true;
    }

    public long maxPower(int[] stations, int r, int k) {
        int n = stations.length;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + stations[i];
        long[] power = new long[n];
        long lowest = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            power[i] = pre[Math.min(n, i + r + 1)] - pre[Math.max(0, i - r)];
            lowest = Math.min(lowest, power[i]);
        }
        long lo = lowest, hi = pre[n] + k;
        while (lo < hi) {
            long mid = lo + (hi - lo + 1) / 2;
            if (canReach(power, r, k, mid)) lo = mid; else hi = mid - 1;
        }
        return lo;
    }
}
```

## Complexity

Time O(n log(S + k)), where `S` is the total number of stations: the range is up to about 1.1 * 10^10, so the search asks at most 34 questions, and each is a scan of O(n). Space O(n) for the power array and the array of additions. Every sum is a `long`, since the total power can reach `10^10` and `k` is up to 10^9.

## What was tested

The native class returns 5 and 4 on the two official examples. It matches a brute force that tries every way to place `k` stations among `n` cities on 1500 random cases with `n` up to 6, stations from 0 to 4, every `r` from 0 to `n - 1` and `k` up to 6, in `WindowFeasibilityPracticeTest`. The same file runs 100000 cities with 100000 stations each. For `r = 0` and `k = 10^9` the answer is 110000. For `r = 99999` every city is covered by every station, and the answer 11000000000 is above the `int` range. The separate harness (seed 1020, 30000 cases) printed `ok 30000 seed 1020`. The saved official data has no Java method template, so `maxPower` follows the problem title and was not run against an online judge.

## Mistakes to avoid

Placing new stations at the city that is short instead of at the far edge of its range. The far edge helps more cities. Forgetting to remove stations from the running count when they stop covering. Using `int` for powers or for the search range. Starting the search at 0 and asking about values below the current minimum. Using `k` as an upper limit for the answer. The answer can be as large as the total power plus `k`.

## A dry run on 1 2 4 5 0 with r = 1 and k = 2

Official example 1 answers 5. The powers of the five cities are 3, 7, 11, 9 and 5. The smallest is 3 and the total number of stations is 12, so the range of targets is 3 to 14.

- **Ask 9.** City 0 has power 3 and needs 6, which is above `k = 2`. The answer is no and `hi` becomes 8.
- **Ask 6.** City 0 needs 3, which is above 2. The answer is no and `hi` becomes 5.
- **Ask 4.** City 0 needs 1. One station is placed at city `min(4, 0 + 1) = 1`, and every other city is already at least 4. The total used is 1, so the answer is yes and `lo` becomes 4.
- **Ask 5.** City 0 needs 2. Two stations are placed at city 1, which covers cities 0, 1 and 2. City 1 rises to 9 and city 2 to 13, and city 4 is already 5. The total used is 2, which is at most `k`, so the answer is yes and `lo` becomes 5.

The range is 5 to 5 and the answer is 5. For example 2, `4 4 4 4` with `r = 0` and `k = 3`, the targets 12, 8, 6 and 5 need 8, 4, 4 and 4 extra stations, all above 3, so the answer stays at 4.

## Why the far edge is right

Walk from the left. When city `i` is short, every city before it is already fine, so only cities from `i` onward matter. A new station that helps city `i` sits at some position `p` with `|p - i| <= r`. Moving it to `min(n - 1, i + r)` keeps it in range of city `i` and moves its reach to the right, so it still covers every city `>= i` that it covered before, and possibly more. So no plan is made worse by moving it, and the greedy choice is safe. Each city is fixed with the least number of new stations, and the total can only be too large when no plan fits.
