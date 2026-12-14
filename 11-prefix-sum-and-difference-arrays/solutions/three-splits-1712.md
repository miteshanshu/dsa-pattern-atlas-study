# Solution: Ways to Split Array Into Three Subarrays (1712)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1712: a split of an integer array is good if the array is split into three non-empty contiguous subarrays, named left, mid and right from left to right, and the sum of the elements in left is less than or equal to the sum in mid, and the sum in mid is less than or equal to the sum in right. Given an array of non-negative integers `nums`, return the number of good ways to split `nums`, modulo 10^9 + 7. Official limits: `3 <= nums.length <= 10^5` and `0 <= nums[i] <= 10^4`.

![Diagram: Solution: Ways to Split Array Into Three Subarrays (1712)](../diagrams/equilibrium-solution-1712.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Prefix cells and the total"] --> B
 B["For each first cut: left = pre[i]"] --> C
 C["Search the block of good second cuts"] --> D
 D["Add the block size, then take the remainder"]
```

</details>

[Editable diagram](../diagrams/equilibrium-solution-1712.mmd).

## Approach

Build the prefix cells, where `pre[k]` is the sum of the first `k` values, and keep the total. Cut before position `i` and before position `j`. The left sum is `pre[i]`, the mid sum is `pre[j] - pre[i]`, and the right sum is the total minus `pre[j]`. The split is good when `pre[j] >= 2 * pre[i]` and `2 * pre[j] <= total + pre[i]`. Because the values are not negative, the cells never decrease, so for a fixed `i` the good values of `j` form one block. The class finds the start and the end of the block by two binary searches and adds the size of the block. The main class `Equilibrium.goodSplits` does the same with two pointers that only move right. The [proof page](../explanations/equilibrium-proof.md) shows why the block is one piece.

## Native code

```java
/** Standalone solution: prefix cells and the total, then for each first cut a binary search finds the range of good second cuts. */
public final class ThreePartSplits {
    public int waysToSplit(int[] nums) {
        int n = nums.length;
        if (n < 3) return 0;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + nums[i];
        long total = pre[n], count = 0;
        for (int i = 1; i <= n - 2; i++) {
            int lo = i + 1, hi = n;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (pre[mid] >= 2 * pre[i]) hi = mid; else lo = mid + 1;
            }
            int first = lo;
            lo = i + 1;
            hi = n;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (2 * pre[mid] > total + pre[i]) hi = mid; else lo = mid + 1;
            }
            int past = Math.min(lo, n);
            if (past > first) count += past - first;
        }
        return (int) (count % 1_000_000_007L);
    }
}
```

## Complexity

Time O(n log n) for the binary searches, and O(n) for the two-pointer form in the main class. Space O(n) for the cells. The count can reach about 5 billion for 100000 zeros, so it is a `long` until the remainder.

## What was tested

The native class returns 1, 3 and 0 on the three official examples. In `EquilibriumTest` and `EquilibriumPracticeTest` the main class and the native class match the loop oracle, which tries every pair of cuts and adds each part, on 3000 random arrays each. The 100000 zeros give the count `99999 * 99998 / 2` wrapped by the remainder in both. A separate harness compares the native class with its own direct loop on 30000 random cases (seed 1024) and printed `ok 30000 seed 1024`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Letting the second cut reach position `n`, which leaves the right part empty. Letting the second cut start at or before the first, which leaves the mid part empty. Using `int` for the prefix cells. Taking the remainder too early or forgetting it. Searching the block with a condition that is not monotone, which only works because the values are not negative.

## A dry run on 1 2 2 2 5 0

Official example 2 answers 3. The prefix cells are `0 1 3 5 7 12 12` and the total is 12.

- First cut before 1: `pre[1] = 1`. The second cut needs `pre[j] >= 2` and `2 * pre[j] <= 13`. Positions 2 and 3 qualify, so 2 splits.
- First cut before 2: `pre[2] = 3`. The second cut needs `pre[j] >= 6` and `2 * pre[j] <= 15`. Only position 4 qualifies, so 1 split.
- First cut before 3: `pre[3] = 5`. The second cut needs `pre[j] >= 10` and `2 * pre[j] <= 17`. None qualifies.
- First cut before 4: `pre[4] = 7`. The second cut needs `pre[j] >= 14`, which no position reaches.

The total is 2 + 1 = 3. On `1 1 1` the only split is the one with cuts before 1 and 2, and on `3 2 1` none qualifies.

## Why the good cuts form one block

For a fixed first cut, the first condition asks the cell at the second cut to be at least a fixed number, and the second condition asks it to be at most a fixed number. The cells never decrease as the second cut moves right, so the cells that pass the first condition are a suffix of the positions, and the cells that pass the second are a prefix. The positions that pass both are where the two meet, one block, possibly empty.
