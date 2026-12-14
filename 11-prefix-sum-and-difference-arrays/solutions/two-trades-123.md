# Solution: Best Time to Buy and Sell Stock III (123)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 123: given an array `prices` where `prices[i]` is the price of a stock on day `i`, find the maximum profit with at most two transactions. A new transaction cannot start before the previous one is sold. Official limits: `1 <= prices.length <= 10^5` and `0 <= prices[i] <= 10^5`.

![Diagram: Solution: Best Time to Buy and Sell Stock III (123)](../diagrams/suffix-sum-solution-123.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Best trade from day i to the end, built from the right"] --> B
 B["Walk the days from the left"] --> C
 C["Keep the lowest price and the best trade so far"] --> D
 D["Answer: largest of left plus right"]
```

</details>

[Editable diagram](../diagrams/suffix-sum-solution-123.mmd).

## Approach

Split the days at a day `i`. One trade lies up to day `i` and the other lies from day `i` on, so the answer is the largest value of the best trade up to `i` plus the best trade from `i`. The best trade from `i` on is built from the right with a running highest price, and each cell is the larger of the cell to its right and the highest price minus the price at `i`. That is a suffix accumulation with the maximum as the operation, and it is not a sum. The best trade up to `i` is built from the left with a running lowest price. The [proof page](../explanations/suffix-sum-proof.md) shows why the split covers every plan.

## Native code

```java
/** Standalone solution: the best trade up to each day from the left, plus the best trade after it from the right. */
public final class StockTwoTrades {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        if (n == 0) return 0;
        int[] fromRight = new int[n + 1];
        int highest = prices[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            highest = Math.max(highest, prices[i]);
            fromRight[i] = Math.max(fromRight[i + 1], highest - prices[i]);
        }
        int lowest = prices[0], bestLeft = 0, best = 0;
        for (int i = 0; i < n; i++) {
            lowest = Math.min(lowest, prices[i]);
            bestLeft = Math.max(bestLeft, prices[i] - lowest);
            best = Math.max(best, bestLeft + fromRight[i]);
        }
        return best;
    }
}
```

## Complexity

Time O(n) for the right pass and O(n) for the left pass. Space O(n) for the right cells, which can drop to O(1) with a different method that this lesson does not cover. Profits are at most 200000, so `int` is enough.

## What was tested

The native class returns 6 on the first official example. The main class returns 6, 4 and 0 on the three official examples. In `SuffixSumPracticeTest` the main class and the standalone class both match the loop oracle on 3000 random price arrays of length 0 to 11 with prices from 0 to 9, and 100000 prices alternating between 0 and 100000 give 200000 in both. A separate harness compares the native class with its own direct loop on 30000 random cases (seed 1023) and printed `ok 30000 seed 1023`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Calling the right pass a suffix sum. It is a suffix maximum of profits. Updating the lowest price after reading the profit of the day instead of before. Taking the best trade up to day `i - 1` and the best from `i + 1`, which can miss a plan that sells and buys on the same day. Returning the best single trade. Forgetting that a plan with no profit has the value 0.

## A dry run on 3 3 5 0 0 3 1 4

Official example 1 answers 6. The right cells for days 0 to 7 are 4, 4, 4, 4, 4, 3, 3 and 0.

| day | price | lowest | best left | best right | sum |
| --- | --- | --- | --- | --- | --- |
| 0 | 3 | 3 | 0 | 4 | 4 |
| 1 | 3 | 3 | 0 | 4 | 4 |
| 2 | 5 | 3 | 2 | 4 | 6 |
| 3 | 0 | 0 | 2 | 4 | 6 |
| 4 | 0 | 0 | 2 | 4 | 6 |
| 5 | 3 | 0 | 3 | 3 | 6 |
| 6 | 1 | 0 | 3 | 3 | 6 |
| 7 | 4 | 0 | 4 | 0 | 4 |

The largest sum is 6. On `1 2 3 4 5` the right cells are 4, 3, 2, 1 and 0, and the best is 4 from day 0. On `7 6 4 3 1` every cell is 0, so the answer is 0.

## Why the right pass is a maximum

The best trade from day `i` on is either the best trade from day `i + 1` on, or a trade that buys at day `i` and sells at the highest later price. Taking the larger of the two covers every trade that starts at `i` or later. Two cells cannot be subtracted to get a range here, since a maximum has no inverse. The lesson keeps this problem to show where the suffix idea reaches past sums.
