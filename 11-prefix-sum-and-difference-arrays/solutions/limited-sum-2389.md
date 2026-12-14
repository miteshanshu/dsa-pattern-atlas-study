# Solution: Longest Subsequence With Limited Sum (2389)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2389: given an integer array `nums` of length `n` and an integer array `queries` of length `m`, return an array `answer` of length `m` where `answer[i]` is the maximum size of a subsequence that you can take from `nums` such that the sum of its elements is less than or equal to `queries[i]`. Official limits: `1 <= n, m <= 1000` and `1 <= nums[i], queries[i] <= 10^6`. Examples: `[4,5,2,1]` with queries `[3,10,21]` answers `[2,3,4]`, and `[2,3,4,5]` with query `[1]` answers `[0]`.

![Diagram: Solution: Longest Subsequence With Limited Sum (2389)](../diagrams/subarray-longest-solution-2389.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort a copy of the values"] --> B
 B["Prefix sums of the sorted copy"] --> C
 C["Binary search each query"] --> D
 D["Answer: the longest prefix that fits"]
```

</details>

[Editable diagram](../diagrams/subarray-longest-solution-2389.mmd).

## Approach

A subsequence may pick any positions, so only the multiset of values matters. To fit as many values as possible under a budget, take the smallest ones: exchanging a taken value for a smaller untaken one never raises the sum. Sort a copy of `nums`, build its prefix sums, and for each query binary search the longest prefix whose sum is at most the query. This is the prefix-sum half of the lesson with no map at all, because positions do not matter here. The lesson page says so.

## Native code

```java
import java.util.Arrays;

/** Standalone solution: sort a copy, build prefix sums, and binary search the longest prefix that fits each query. */
public final class LimitedSumQueries {
    public int[] answerQueries(int[] nums, int[] queries) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        long[] pre = new long[sorted.length + 1];
        for (int i = 0; i < sorted.length; i++) pre[i + 1] = pre[i] + sorted[i];
        int[] answer = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int lo = 0, hi = sorted.length;
            while (lo < hi) {
                int mid = (lo + hi + 1) >>> 1;
                if (pre[mid] <= queries[q]) lo = mid; else hi = mid - 1;
            }
            answer[q] = lo;
        }
        return answer;
    }
}
```

## Complexity

Time O(n log n + m log n) for the sort and one binary search per query. Space O(n) for the sorted copy and its prefix sums. The prefix sums are `long`, since 1000 values of 10^6 reach 10^9.

## What was tested

The native class returns `[2,3,4]` and `[0]` on the two official examples. In `LongestSubarrayPracticeTest` it matches the main class and a check that tries every subset, on 2000 random arrays of length 1 to 10 with values from 1 to 20 and queries from 0 to 60, and 1000 ones with the queries 1000, 500 and 0 give `1000, 500, 0`. A separate harness compares the native class with its own subset check on 30000 random cases (seed 1027) and printed `ok 30000 seed 1027`. The saved official data has no Java method template, so the method names are my own choice and the classes were not run against an online judge.

## Mistakes to avoid

Building prefix sums of the original order, which answers a subarray question, not this one. Rejecting a sum equal to the query, although "less than or equal" allows it. Forgetting the empty subsequence, which is answer 0 and needs the prefix cell 0. Sorting the caller's array in place when it is still needed; the class sorts a copy.

## A dry run on 4 5 2 1 with the queries 3 10 21

Official example 1 answers `2 3 4`. The sorted copy is `1 2 4 5` with prefix sums `0 1 3 7 12`.

- Query 3: the prefix sum 3 fits at length 2, and 7 does not, so the answer is 2.
- Query 10: 7 fits at length 3 and 12 does not, so the answer is 3.
- Query 21: everything fits, so the answer is 4.

Example 2, `2 3 4 5` with the query 1, fits nothing, so the answer is 0.

## Why the smallest values first

Take any largest set of values that fits the budget. If a smaller value is not in the set while a larger one is, swap them: the sum does not rise and the size does not change. Repeating the swap gives a largest set that picks the values in sorted order, so the question becomes how long a sorted prefix fits, and prefix sums with binary search answer that.
