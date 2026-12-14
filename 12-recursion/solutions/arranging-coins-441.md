# Solution: Arranging Coins (441)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 441](../diagrams/recursive-binary-search-solution-441.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Rows from 1 to 65535"] --> B
 B["Look at the upper middle row"] --> C
 C["Does that many rows fit in n?"] --> D
 D["Yes: keep it, go right"] --> E
 E["No: drop it, go left"]
```

</details>

## Problem and contract

[Problem 441](https://leetcode.com/problems/arranging-coins/) builds a staircase of `k` rows, where row `i` has exactly `i` coins and the last row may be incomplete. Given `n` coins, return the number of complete rows. Official examples: `n = 5` gives 2, and `n = 8` gives 3. Official constraint: `1 <= n <= 2^31 - 1`.

## Approach

`k` complete rows need `k(k + 1) / 2` coins, and that grows with `k`, so the rows that fit are exactly the ones up to the answer. The call looks at the upper middle of the range, so it cannot repeat itself when it keeps the middle. If the middle fits, the answer is the middle or larger, so the next range is the middle to the high end. If it does not, the answer is below the middle, so the range ends one before it. The range starts at 1 to 65535, because 65535 rows need 2147450880 coins and 65536 rows need 2147516416, which is more than any `int`. The call ends when the range has one row.

## Native code

```java
/** Standalone solution: the number of complete rows k is the largest k with k(k+1)/2 at most n, and the sums grow with k, so one call looks at the middle row count and keeps the half that can still hold the answer. The range 1 to 65535 covers every n up to 2^31 - 1. */
public final class ArrangingCoins {
    public int arrangeCoins(int n) {
        return (int) rows(1, 65_535, n);
    }

    private long rows(long low, long high, long n) {
        if (low == high) return low;
        long mid = (low + high + 1) / 2;
        if (mid * (mid + 1) / 2 <= n) return rows(mid, high, n);
        return rows(low, mid - 1, n);
    }
}
```

## Complexity

Time O(log n) and space O(log n) for the calls. The range of rows is fixed, so every `n` makes 17 calls.

## What was tested

The official examples above, 1, every `n` from 1 to 5000 against a loop that adds one row at a time, the largest `n`, the two `n` 2147450879 and 2147450880, and 300 random `n`, in the module tests, plus 30000 random cases from a separate harness (seed 1047) that covers all three problems. The loop in both places is a different method from the recursion.

## Mistakes to avoid

- Taking the lower middle together with a range that keeps the middle, which repeats forever.
- Multiplying in `int`. The product of a row count and the next needs a `long`.
- Starting the range too high or too low.
