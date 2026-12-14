# Solution: Best Sightseeing Pair (1014)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1014](../diagrams/prefixextreme-solution-1014.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Score is (v[i]+i) + (v[j]-j)"] --> B
 B["Keep the largest v[i]+i so far"] --> C
 C["Score each later spot with it"] --> D
 D["Update it after use"]
```

</details>

## Problem and contract

[Problem 1014](https://leetcode.com/problems/best-sightseeing-pair/) gives `values[i]` for each sightseeing spot and scores a pair `i < j` as `values[i] + values[j] + i - j`, and asks for the maximum score of a pair. Official examples: `[8, 1, 5, 2, 6]` gives `11`, and `[1, 2]` gives `2`. Official constraints: `2 <= values.length <= 5 * 10^4` and `1 <= values[i] <= 1000`.

## Approach

The score splits into `(values[i] + i)` and `(values[j] - j)`. For a fixed later spot `j`, the best earlier spot is the one with the largest first term, which is the prefix maximum of `values[i] + i` over `i < j`. The scan keeps that maximum in one variable, scores each spot `j` from `1` onward with it, and then folds `values[j] + j` into it. No array is needed because each best partner is read once.

## Native code

```java
/** Standalone solution: keep the largest values[i] + i seen so far and pair it with each later spot. */
public final class BestSightseeingPair {
    public int maxScoreSightseeingPair(int[] values) {
        int bestLeft = values[0];
        int best = Integer.MIN_VALUE;
        for (int j = 1; j < values.length; j++) {
            best = Math.max(best, bestLeft + values[j] - j);
            bestLeft = Math.max(bestLeft, values[j] + j);
        }
        return best;
    }
}
```

## Complexity

O(n) time and O(1) space.

## What was tested

The official examples above, a full-limit input of 50000 random values, and 2000 random arrays of two to thirteen spots with values up to thirty against a check of every pair, in the module tests, plus 30000 random cases from a separate harness.

## Mistakes to avoid

- Updating the running value before scoring the current spot: the spot would be paired with itself.
- Using `values[i] - i` for the earlier spot: the distance is `j - i`, so the earlier term carries `+ i`.
- Starting the best score at zero: every score can be small, and the first pair must set it.
