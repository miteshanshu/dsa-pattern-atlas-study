# Solution: Special Array II (3152)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 3152: an array is special if every pair of its adjacent elements contains two numbers with different parity. Given an array of integers `nums` and a 2D integer matrix `queries`, where `queries[i] = [fromi, toi]`, check whether the subarray `nums[fromi..toi]` is special. Return an array of booleans `answer` where `answer[i]` is true if `nums[fromi..toi]` is special. Official limits: `1 <= nums.length <= 10^5`, `1 <= nums[i] <= 10^5`, `1 <= queries.length <= 10^5`, `queries[i].length == 2` and `0 <= queries[i][0] <= queries[i][1] <= nums.length - 1`.

![Diagram: Solution: Special Array II (3152)](../diagrams/range-sum-solution-3152.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Flag each adjacent pair: same parity"] --> B
 B["Prefix counts of the flags"] --> C
 C["Query: count[to + 1] minus count[from + 1]"] --> D
 D["Zero flags means special"]
```

</details>

[Editable diagram](../diagrams/range-sum-solution-3152.mmd).

## Approach

Make a flag for each position `i` from 1 on: true when `nums[i]` and `nums[i - 1]` have the same parity. Position 0 gets false, since it has no left neighbor. Build the prefix counts of the flags. The adjacent pairs inside `nums[from..to]` are the pairs ending at positions `from + 1` to `to`, so the number of same-parity pairs in the range is `count[to + 1] - count[from + 1]`. The range is special exactly when that number is 0. A range of one element has no pairs and is always special.

## Native code

```java
/** Standalone solution: prefix counts of adjacent pairs with equal parity, then a range with zero such pairs is special. */
public final class SpecialArrayQueries {
    public boolean[] isArraySpecial(int[] nums, int[][] queries) {
        int[] bad = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            boolean clash = i > 0 && (nums[i] & 1) == (nums[i - 1] & 1);
            bad[i + 1] = bad[i] + (clash ? 1 : 0);
        }
        boolean[] ans = new boolean[queries.length];
        for (int q = 0; q < queries.length; q++) ans[q] = bad[queries[q][1] + 1] - bad[queries[q][0] + 1] == 0;
        return ans;
    }
}
```

## Complexity

Time O(n + q) for `n` values and `q` queries. Space O(n) for the counts, plus the answer array. The counts are at most 100000, so `int` is enough.

## What was tested

The native class returns false for the one query of the first official example, and false, true for the two queries of the second. In `RangeSumPracticeTest` the native class and the main class both match a loop that checks every adjacent pair of each query range on 1500 random arrays of length 1 to 14 with values from 1 to 9, with 8 random queries each. A single-element range is checked to be special. A separate harness (seed 1022, 30000 cases) printed `ok 30000 seed 1022`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Reading the flags from `from` instead of `from + 1`, which counts the pair that straddles the left edge of the range. Reading `count[to] - count[from]`, which leaves out the last pair. Comparing the values instead of their parity. Treating a range of one element as not special. Checking each query by a loop, which is slow for 100000 queries.

## A dry run on 4 3 1 6

Official example 2 answers false and true. The parities are even, odd, odd and even. The flags per position are no, no, yes and no, and the prefix counts are 0, 0, 0, 1 and 1.

- Query `[0, 2]`: `count[3] - count[1] = 1 - 0 = 1`. One pair has the same parity, so the answer is false.
- Query `[2, 3]`: `count[4] - count[3] = 1 - 1 = 0`. No pair inside the range has the same parity, so the answer is true.

Example 1, `3 4 1 2 6`, has one same-parity pair, at positions 3 and 4, so the flags are no, no, no, no and yes. The query `[0, 4]` gives `count[5] - count[1] = 1 - 0 = 1`, so the answer is false.

## Why the pair at the left edge is left out

A flag at position `i` describes the pair of positions `i - 1` and `i`. For the range `from..to` the pair `(from - 1, from)` has one end outside the range, so it must not count. The first pair inside the range is `(from, from + 1)`, whose flag is at position `from + 1`. That is why the subtraction starts at `count[from + 1]`.
