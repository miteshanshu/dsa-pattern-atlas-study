# Range Sum Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

These are my own ordered practice notes, not a record of attempts. The statements, examples and limits come from the official pages read for this lesson: [1588](https://leetcode.com/problems/sum-of-all-odd-length-subarrays/) (Easy), [2559](https://leetcode.com/problems/count-vowel-strings-in-ranges/) (Medium) and [3152](https://leetcode.com/problems/special-array-ii/) (Medium). All three were free to read when I checked, and none of them was used in this repository before this row.

Range Sum Query - Immutable (303) is the plain form of this row, and it already appears in an earlier Atlas row on hashing, so it is not repeated.

Be aware of two limits. First, no Hard problem is selected here, so the set goes from Easy to Medium. Second, 1588 asks for a sum of many windows and not for a list of queries, so it uses the cells for the windows only. The two Medium problems are the query form, with a flag per position.

![Diagram: Range Sum Practice](../diagrams/range-sum-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1588: windows from two cells"] --> B
 B["2559: count flags in a range"] --> C
 C["3152: count bad pairs in a range"] --> D
 D["One idea: prefix cells, one subtraction"]
```

</details>

[Editable diagram](../diagrams/range-sum-practice.mmd).

## Easy

### 1588 Sum of All Odd Length Subarrays (Easy)

Official 1588: given an array of positive integers `arr`, return the sum of all possible odd-length subarrays of `arr`. A subarray is a contiguous subsequence of the array. Official limits: `1 <= arr.length <= 100` and `1 <= arr[i] <= 1000`. The official follow-up asks whether it can be solved in O(n) time.

<details>
<summary>Hint 1</summary>

A window sum is a difference of two prefix cells. How many windows of odd length are there?
</details>

<details>
<summary>Hint 2</summary>

Build the cells once. For each odd length and each start, subtract two cells and add the result to the total.
</details>

<details>
<summary>Hint 3</summary>

For the follow-up, count how many odd-length subarrays hold each position, and weigh the value by that count.
</details>

## Medium

### 2559 Count Vowel Strings in Ranges (Medium)

Official 2559: given a 0-indexed array of strings `words` and a 2D array of integers `queries`, each query `[li, ri]` asks for the number of strings at the indices from `li` to `ri`, both inclusive, that start and end with a vowel. Return an array `ans` where `ans[i]` is the answer to the `i`-th query. The vowels are a, e, i, o and u. Official limits: `1 <= words.length <= 10^5`, `1 <= words[i].length <= 40`, lowercase letters only, the total length of all words is at most `3 * 10^5`, `1 <= queries.length <= 10^5` and `0 <= li <= ri < words.length`.

<details>
<summary>Hint 1</summary>

Turn each word into a 0 or a 1. What does a range of 0s and 1s sum to?
</details>

<details>
<summary>Hint 2</summary>

Build the prefix counts of the flags with a leading 0, so a query from position 0 needs no special case.
</details>

<details>
<summary>Hint 3</summary>

Answer a query with `count[r + 1] - count[l]`, with the end included.
</details>

### 3152 Special Array II (Medium)

Official 3152: an array is special if every pair of its adjacent elements contains two numbers with different parity. Given an array of integers `nums` and a 2D integer matrix `queries`, where `queries[i] = [fromi, toi]`, check whether the subarray `nums[fromi..toi]` is special. Return an array of booleans `answer` where `answer[i]` is true if `nums[fromi..toi]` is special. Official limits: `1 <= nums.length <= 10^5`, `1 <= nums[i] <= 10^5`, `1 <= queries.length <= 10^5`, `queries[i].length == 2` and `0 <= queries[i][0] <= queries[i][1] <= nums.length - 1`.

<details>
<summary>Hint 1</summary>

A range is special when none of its adjacent pairs has the same parity. Turn each pair into a 0 or a 1.
</details>

<details>
<summary>Hint 2</summary>

The flag at position `i` stands for the pair `(i - 1, i)`. Which positions belong to the range `from..to`?
</details>

<details>
<summary>Hint 3</summary>

The pairs in the range are at positions `from + 1` to `to`. The range is special when their count is 0.
</details>

## Hard

No Hard problem is selected in this lesson.

## Order

Do 1588 first, where the windows are sums of two cells and the follow-up asks for a count. Then 2559, where each word becomes a flag and a query is one subtraction. Do 3152 last: the flag stands for a pair of positions, so the start of the subtraction moves by one, and that step is easy to get wrong.
