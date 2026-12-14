# Longest Subarray Sum Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

These are my own ordered practice notes, not a record of attempts. The statements, examples and limits come from the official pages read for this lesson: [2389](https://leetcode.com/problems/longest-subsequence-with-limited-sum/) (Easy), [1124](https://leetcode.com/problems/longest-well-performing-interval/) (Medium) and [2488](https://leetcode.com/problems/count-subarrays-with-median-k/) (Hard). All three were free to read when I checked, and none of them was used in this repository before this row.

Maximum Size Subarray Sum Equals K (325) is the plain form of this row, but it is a paid problem, so it is not selected and its statement is not reproduced here; an earlier source ledger records that it was read and found paid. Contiguous Array (525) and Minimum Operations to Reduce X to Zero (1658) ask for longest runs with the same first-occurrence walk, and they already appear in earlier rows, so they are not repeated.

Be aware of three limits. First, 2389 is a subsequence question, not a subarray question, so it sorts the values and needs no map. Second, 2488 counts runs instead of finding the longest one, and it works only because the values are distinct. Third, 1124 replaces the map by an offset array, which is possible only because its prefix stays between -n and n. The saved official data also has no Java method template, so the method names are my own choice.

![Diagram: Longest Subarray Sum Practice](../diagrams/subarray-longest-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2389: sorted prefixes, no map"] --> B
 B["1124: earliest index of each prefix"] --> C
 C["2488: balance counts around the pivot"] --> D
 D["One idea: the first occurrence decides"]
```

</details>

[Editable diagram](../diagrams/subarray-longest-practice.mmd).

## Easy

### 2389 Longest Subsequence With Limited Sum (Easy)

Official 2389: given an integer array `nums` of length `n` and an integer array `queries` of length `m`, return an array `answer` of length `m` where `answer[i]` is the maximum size of a subsequence that you can take from `nums` such that the sum of its elements is less than or equal to `queries[i]`. Official limits: `1 <= n, m <= 1000` and `1 <= nums[i], queries[i] <= 10^6`. Examples: `[4,5,2,1]` with queries `[3,10,21]` answers `[2,3,4]`, and `[2,3,4,5]` with query `[1]` answers `[0]`.

<details>
<summary>Hint 1</summary>

A subsequence can pick any positions. Which values would you pick to fit as many as possible under a budget?
</details>

<details>
<summary>Hint 2</summary>

Take the smallest values first. Sort a copy and build prefix sums of it.
</details>

<details>
<summary>Hint 3</summary>

For each query, binary search the longest sorted prefix whose sum is at most the query.
</details>

## Medium

### 1124 Longest Well-Performing Interval (Medium)

Official 1124: given an array `hours`, a day is tiring if and only if the number of hours worked is strictly greater than 8. A well-performing interval is an interval of days for which the number of tiring days is strictly larger than the number of non-tiring days. Return the length of the longest well-performing interval. Official limits: `1 <= hours.length <= 10^4` and `0 <= hours[i] <= 16`. Examples: `[9,9,6,0,6,6,9]` answers 3 and `[6,6,6]` answers 0.

<details>
<summary>Hint 1</summary>

Turn each day into +1 or -1. What does a well-performing interval say about the prefix sums?
</details>

<details>
<summary>Hint 2</summary>

An interval is well-performing when its +1/-1 sum is positive, so the earlier prefix must be at most the current prefix minus 1. Keep the earliest index of each prefix.
</details>

<details>
<summary>Hint 3</summary>

While the prefix is positive, the whole prefix is the answer. Otherwise look up the earliest index of the prefix one below; steps of one make that single lookup enough.
</details>

## Hard

### 2488 Count Subarrays With Median K (Hard)

Official 2488: given an array `nums` of size `n` consisting of distinct integers from 1 to n and a positive integer `k`, return the number of non-empty subarrays in `nums` that have a median equal to `k`. The median is the middle element after sorting, and for even length it is the left middle element. Official limits: `1 <= n <= 10^5`, `1 <= nums[i], k <= n`, and the values are distinct. Examples: `[3,2,1,4,5]` with `k = 4` answers 3 and `[2,3,1]` with `k = 3` answers 1.

<details>
<summary>Hint 1</summary>

The median is k only when the run contains k. What does the median say about the counts of values greater and less than k?
</details>

<details>
<summary>Hint 2</summary>

The median is k exactly when greater minus less is 0 or 1. Count the balances on the left of k, then walk right and match.
</details>

<details>
<summary>Hint 3</summary>

From the pivot, walk left and count each balance in a map. From the pivot, walk right, and for each balance b add the left counts of -b and 1 - b.
</details>

## Order

Do 2389 first, where sorting removes the positions and the prefix sums stand alone. Then 1124, where the first-occurrence map becomes an offset array over a +1/-1 walk. Do 2488 last: it keeps counts of each balance around a pivot and matches two targets, which is the fullest form of the pattern in this set.
