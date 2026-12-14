# Solution: Count Subarrays With Median K (2488)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2488: given an array `nums` of size `n` consisting of distinct integers from 1 to n and a positive integer `k`, return the number of non-empty subarrays in `nums` that have a median equal to `k`. The median is the middle element after sorting, and for even length it is the left middle element. Official limits: `1 <= n <= 10^5`, `1 <= nums[i], k <= n`, and the values are distinct. Examples: `[3,2,1,4,5]` with `k = 4` answers 3 and `[2,3,1]` with `k = 3` answers 1.

![Diagram: Solution: Count Subarrays With Median K (2488)](../diagrams/subarray-longest-solution-2488.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Find the pivot of k"] --> B
 B["Count each balance to the left"] --> C
 C["Walk right with a running balance"] --> D
 D["Match balances 0 and 1"]
```

</details>

[Editable diagram](../diagrams/subarray-longest-solution-2488.mmd).

## Approach

The values are distinct, so a run has median `k` only when it contains `k`, and then `k` is the pivot. Let the balance of a piece be its count of values greater than `k` minus its count less than `k`. A run through the pivot has median `k` exactly when its total balance is 0 or 1, because then `k` sits at the left-middle position after sorting. Walk left from the pivot and count how often each balance occurs in a map. Then walk right from the pivot with a running balance, and for each balance `b` add the left counts of `-b` and `1 - b`, the two left balances that make the total 0 or 1. This row is about the longest run, and this problem counts runs instead, so it uses first occurrences as counts; the practice page says so.

## Native code

```java
import java.util.HashMap;
import java.util.Map;

/** Standalone solution: counts of each balance on the left of k, then a walk to the right that matches balances 0 and 1. */
public final class MedianKSubarrays {
    public int countSubarrays(int[] nums, int k) {
        int n = nums.length, pivot = -1;
        for (int i = 0; i < n; i++) if (nums[i] == k) { pivot = i; break; }
        Map<Integer, Integer> left = new HashMap<>();
        left.put(0, 1);
        int balance = 0;
        for (int i = pivot - 1; i >= 0; i--) {
            balance += nums[i] > k ? 1 : -1;
            left.merge(balance, 1, Integer::sum);
        }
        balance = 0;
        long count = 0;
        for (int i = pivot; i < n; i++) {
            if (nums[i] != k) balance += nums[i] > k ? 1 : -1;
            count += left.getOrDefault(-balance, 0) + left.getOrDefault(1 - balance, 0);
        }
        return (int) count;
    }
}
```

## Complexity

Time O(n) expected. Space O(n) for the balance counts. The count is kept in a `long` during the walk and returned as an `int`, as the official signature says.

## What was tested

The native class returns 3 and 1 on the two official examples. In `LongestSubarrayPracticeTest` it matches the main class and a check that sorts a copy of every run, on 3000 random permutations of length 1 to 9, a permutation of 100000 values matches the main class, and `[1]` with `k = 1` gives 1. A separate harness compares the native class with its own sorted-window check on 30000 random cases (seed 1027) and printed `ok 30000 seed 1027`. The saved official data has no Java method template, so the method names are my own choice and the classes were not run against an online judge.

## Mistakes to avoid

Letting the pivot value `k` change the balance; it is neither greater nor less. Looking for median `k` in runs that do not contain `k`. Matching only total balance 0 and forgetting balance 1, which covers the even-length runs. Using this count on an array with repeated values, where the median rule fails.

## A dry run on 3 2 1 4 5 with k = 4

Official example 1 answers 3. The pivot is at position 3.

- Left side: walking left from the pivot, `1`, `2` and `3` are all less than 4, so the balance counts are 0 once for the empty left side, and -1, -2 and -3 once each.
- Right side at the pivot: the balance is 0, and the left counts of 0 and 1 give 1 run, `4`.
- Right side at `5`: the balance is 1, and the left counts of -1 and 0 give 2 runs, `4 5` and `1 4 5`.

The total is 3. Example 2, `2 3 1` with `k = 3`, has the pivot at the end, so only `3` itself counts and the answer is 1.

## Why balances 0 and 1

A run through the pivot has `G` values greater than `k` and `L` values less, so sorted, `k` sits at position `L + 1` of `G + L + 1` values. The left-middle position is the ceiling of half the length. When the length is odd that position is `(G + L) / 2 + 1`, which equals `L + 1` exactly when `G = L`. When the length is even it is `(G + L + 1) / 2`, which equals `L + 1` exactly when `G = L + 1`. So the median is `k` exactly when the balance is 0 or 1, and the map of left balances with the two matching right lookups counts every such run once at its right end.
