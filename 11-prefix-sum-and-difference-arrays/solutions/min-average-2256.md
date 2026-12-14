# Solution: Minimum Average Difference (2256)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2256: given a 0-indexed integer array `nums` of length `n`, the average difference of index `i` is the absolute difference between the average of the first `i + 1` elements and the average of the last `n - i - 1` elements, both rounded down to the nearest integer. Return the index with the minimum average difference, and the smallest one if there are several. The average of 0 elements is 0. Official limits: `1 <= nums.length <= 10^5` and `0 <= nums[i] <= 10^5`.

![Diagram: Solution: Minimum Average Difference (2256)](../diagrams/equilibrium-solution-2256.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add all values once: total"] --> B
 B["Running front sum, back = total - front"] --> C
 C["Both averages by integer division"] --> D
 D["Keep the first smallest gap"]
```

</details>

[Editable diagram](../diagrams/equilibrium-solution-2256.mmd).

## Approach

Add all values once to get the total. Walk the positions with a running front sum. The back sum is the total minus the front sum. The front average is the front sum divided by `i + 1`, and the back average is the back sum divided by `n - i - 1`, or 0 for the last position. Both divisions are integer divisions. Keep the position whose gap is strictly smaller than every earlier one, so the smallest position wins a tie. The sums use `long`, because 100000 values of 100000 add to 10 billion.

## Native code

```java
/** Standalone solution: a running sum of the front and the total give the back sum, and a long keeps the sums safe. */
public final class MinAverageGap {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int v : nums) total += v;
        long front = 0, bestGap = Long.MAX_VALUE;
        int bestIndex = 0;
        for (int i = 0; i < n; i++) {
            front += nums[i];
            long frontAverage = front / (i + 1);
            long backAverage = i == n - 1 ? 0 : (total - front) / (n - i - 1);
            long gap = Math.abs(frontAverage - backAverage);
            if (gap < bestGap) {
                bestGap = gap;
                bestIndex = i;
            }
        }
        return bestIndex;
    }
}
```

## Complexity

Time O(n). Space O(1). The sums are `long` and the gaps are at most 100000.

## What was tested

The native class returns 3 and 0 on the two official examples. In `EquilibriumTest` and `EquilibriumPracticeTest` the main class and the native class match the loop oracle on 3000 random arrays each, with values below 20 and below 30, and the 100000 values of 100000 give position 0 in both. A separate harness compares the native class with its own direct loop on 30000 random cases (seed 1024) and printed `ok 30000 seed 1024`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Using `int` for the sums, which overflows for large inputs. Dividing the back sum by `n - i` or by `n - i + 1` instead of `n - i - 1`. Dividing by zero at the last position instead of using 0. Rounding the averages after subtracting. Replacing the answer on a tie, which returns the latest position.

## A dry run on 2 5 3 9 5 3

Official example 1 answers 3. The total is 27.

- Position 0: front 2 / 1 = 2, back 25 / 5 = 5, gap 3. This is the first gap, so the best is position 0.
- Position 1: front 7 / 2 = 3, back 20 / 4 = 5, gap 2. Smaller, so the best is position 1.
- Position 2: front 10 / 3 = 3, back 17 / 3 = 5, gap 2. Equal, not smaller.
- Position 3: front 19 / 4 = 4, back 8 / 2 = 4, gap 0. Smaller, so the best is position 3.
- Position 4: front 24 / 5 = 4, back 3 / 1 = 3, gap 1. Not smaller.
- Position 5: front 27 / 6 = 4, back 0, gap 4. Not smaller.

The answer is 3. Example 2, `0`, has one position with gap 0.

## Why the strict test picks the smallest position

The walk visits the positions in increasing order. The test `gap < bestGap` is strict, so a later position with the same gap never replaces the answer. The first position that reaches the smallest gap stays, and that is the smallest such position.
