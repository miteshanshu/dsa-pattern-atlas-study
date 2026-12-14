# Prefix Sum Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

These are my own ordered practice notes, not a record of attempts. The statements, examples and limits come from the official pages read for this lesson: [1413](https://leetcode.com/problems/minimum-value-to-get-positive-step-by-step-sum/) (Easy), [2270](https://leetcode.com/problems/number-of-ways-to-split-array/) (Medium) and [1031](https://leetcode.com/problems/maximum-sum-of-two-non-overlapping-subarrays/) (Medium). All three were free to read when I checked, and none of them was used in this repository before this row.

Running Sum of 1d Array (1480), Find Pivot Index (724) and Maximum Points You Can Obtain from Cards (1423) already appear in earlier Atlas rows, so they are not repeated.

Be aware of two limits. First, no Hard problem is selected here, so the set goes from Easy to Medium. Second, 1413 and 2270 do not need the prefix array. One running variable does the job, and the native classes use one. They are here because the cumulative total is the idea, and the [comparison page](../comparisons/prefix-sum-versus-running-total.md) says when the array is the better form. Problem 1031 is the one that uses the array.

![Diagram: Prefix Sum Practice](../diagrams/prefix-sum-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1413: lowest running total"] --> B
 B["2270: left sum against the total"] --> C
 C["1031: window sums, two orders"] --> D
 D["One idea: sums from cumulative cells"]
```

</details>

[Editable diagram](../diagrams/prefix-sum-practice.mmd).

## Easy

### 1413 Minimum Value to Get Positive Step by Step Sum (Easy)

Official 1413: given an array of integers `nums`, you choose a positive start value, then in each step you add `nums[i]` to it from left to right. Return the minimum positive start value such that the running sum is never less than 1. Official limits: `1 <= nums.length <= 100` and `-100 <= nums[i] <= 100`.

<details>
<summary>Hint 1</summary>

The running total after each step is the start plus a fixed number. Write that fixed number for every step.
</details>

<details>
<summary>Hint 2</summary>

Only the lowest running total can break the rule. What start lifts it to 1?
</details>

<details>
<summary>Hint 3</summary>

Include the empty walk, with total 0, so the answer is never below 1.
</details>

## Medium

### 2270 Number of Ways to Split Array (Medium)

Official 2270: given a 0-indexed integer array `nums` of length `n`, `nums` has a valid split at index `i` if the sum of the first `i + 1` elements is greater than or equal to the sum of the last `n - i - 1` elements, and there is at least one element to the right of `i`, so `0 <= i < n - 1`. Return the number of valid splits. Official limits: `2 <= nums.length <= 10^5` and `-10^5 <= nums[i] <= 10^5`.

<details>
<summary>Hint 1</summary>

A cut splits the array into a left part and a right part. How do the two sums relate to the total?
</details>

<details>
<summary>Hint 2</summary>

Compute the total once. Then the right sum is the total minus the left sum.
</details>

<details>
<summary>Hint 3</summary>

Walk from the left and skip the last index, where the right part is empty. Use long sums.
</details>

### 1031 Maximum Sum of Two Non-Overlapping Subarrays (Medium)

Official 1031: given an integer array `nums` and two integers `firstLen` and `secondLen`, return the maximum sum of elements in two non-overlapping subarrays with lengths `firstLen` and `secondLen`. The subarray of length `firstLen` can come before or after the subarray of length `secondLen`. Official limits: `1 <= firstLen, secondLen <= 1000`, `2 <= firstLen + secondLen <= 1000`, `firstLen + secondLen <= nums.length <= 1000` and `0 <= nums[i] <= 1000`.

<details>
<summary>Hint 1</summary>

A window sum is one subtraction on the prefix array.
</details>

<details>
<summary>Hint 2</summary>

Fix the order, a window of length a then one of length b. Move the end of the second window and keep the best first window before it.
</details>

<details>
<summary>Hint 3</summary>

Run the same walk with the two lengths swapped and take the larger result.
</details>

## Hard

No Hard problem is selected in this lesson.

## Order

Do 1413 first, where the running total is the whole idea. Then 2270, where each cut compares the running left sum with the rest. Do 1031 last: the windows start in the middle of the array, so the prefix array is the natural form, and the order of the two windows has to be tried both ways.
