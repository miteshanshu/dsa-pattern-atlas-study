# Equilibrium Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

These are my own ordered practice notes, not a record of attempts. The statements, examples and limits come from the official pages read for this lesson: [2574](https://leetcode.com/problems/left-and-right-sum-differences/) (Easy), [2256](https://leetcode.com/problems/minimum-average-difference/) (Medium) and [1712](https://leetcode.com/problems/ways-to-split-array-into-three-subarrays/) (Medium). All three were free to read when I checked, and none of them was used in this repository before this row.

Find Pivot Index (724) is the plain form of this row, and it already appears in an earlier Atlas row, so it is not repeated. Find the Middle Index in Array (1991) is the same problem, and its page says so, so it is left out as well. The main class `Equilibrium` still answers both questions and is tested on them.

Be aware of two limits. First, no Hard problem is selected here, so the set goes from Easy to Medium. Second, 2574 and 2256 need no array of cells, and their classes use one running variable and the total. Only 1712 needs the cells, because the second cut is searched for.

![Diagram: Equilibrium Practice](../diagrams/equilibrium-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2574: gap at every position"] --> B
 B["2256: gap between two averages"] --> C
 C["1712: three sums from cells and the total"] --> D
 D["One idea: the total gives the other side"]
```

</details>

[Editable diagram](../diagrams/equilibrium-practice.mmd).

## Easy

### 2574 Left and Right Sum Differences (Easy)

Official 2574: given a 0-indexed integer array `nums` of size `n`, define `leftSum[i]` as the sum of the elements to the left of index `i`, or 0 if there is none, and `rightSum[i]` as the sum of the elements to the right of index `i`, or 0 if there is none. Return an integer array `answer` of size `n` where `answer[i] = |leftSum[i] - rightSum[i]|`. Official limits: `1 <= nums.length <= 1000` and `1 <= nums[i] <= 10^5`.

<details>
<summary>Hint 1</summary>

The sum on each side of a position is a sum of many values. Is there one number you can find once that gives the right side from the left side?
</details>

<details>
<summary>Hint 2</summary>

The right sum is the total minus the left sum minus the value at the position. Keep the left sum as one running variable.
</details>

<details>
<summary>Hint 3</summary>

Compute the gap before adding the value to the left sum, and take the absolute value.
</details>

## Medium

### 2256 Minimum Average Difference (Medium)

Official 2256: given a 0-indexed integer array `nums` of length `n`, the average difference of index `i` is the absolute difference between the average of the first `i + 1` elements and the average of the last `n - i - 1` elements, both rounded down to the nearest integer. Return the index with the minimum average difference, and the smallest one if there are several. The average of 0 elements is 0. Official limits: `1 <= nums.length <= 10^5` and `0 <= nums[i] <= 10^5`.

<details>
<summary>Hint 1</summary>

The front part and the back part together are the whole array. What does that say about the back sum?
</details>

<details>
<summary>Hint 2</summary>

Keep a running front sum and take the back sum as the total minus it. Both averages use integer division, and an empty back part is 0.
</details>

<details>
<summary>Hint 3</summary>

Use `long` for the sums and replace the answer only when the gap is strictly smaller.
</details>

### 1712 Ways to Split Array Into Three Subarrays (Medium)

Official 1712: a split of an integer array is good if the array is split into three non-empty contiguous subarrays, named left, mid and right from left to right, and the sum of the elements in left is less than or equal to the sum in mid, and the sum in mid is less than or equal to the sum in right. Given an array of non-negative integers `nums`, return the number of good ways to split `nums`, modulo 10^9 + 7. Official limits: `3 <= nums.length <= 10^5` and `0 <= nums[i] <= 10^4`.

<details>
<summary>Hint 1</summary>

A split needs three sums, and each one can be written with prefix cells and the total. Write the two conditions on the cells.
</details>

<details>
<summary>Hint 2</summary>

For a fixed first cut, the second cut has to meet two conditions on the cell at it. Which positions pass each, and how do they relate?
</details>

<details>
<summary>Hint 3</summary>

The positions that pass both form one block, found by two searches over the cells. Add the block size for each first cut and take the remainder at the end.
</details>

## Hard

No Hard problem is selected in this lesson.

## Order

Do 2574 first, where the gap at each position comes from the total and a running left sum. Then 2256, where the same sums feed two averages and a tie must keep the smallest position. Do 1712 last: the sums are cells and the total, and the second cut is a block that has to be searched, so the running variable alone is not enough.
