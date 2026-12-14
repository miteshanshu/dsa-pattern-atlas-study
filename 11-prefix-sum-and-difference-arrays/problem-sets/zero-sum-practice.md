# Count Zero-Sum Subarrays Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

These are my own ordered practice notes, not a record of attempts. The statements, examples and limits come from the official pages read for this lesson: [1512](https://leetcode.com/problems/number-of-good-pairs/) (Easy), [437](https://leetcode.com/problems/path-sum-iii/) (Medium) and [2364](https://leetcode.com/problems/count-number-of-bad-pairs/) (Medium). All three were free to read when I checked, and none of them was used in this repository before this row.

Subarray Sum Equals K (560), Binary Subarrays With Sum (930), Count Number of Nice Subarrays (1248) and Number of Submatrices That Sum to Target (1074) ask for counts with a fixed sum, and they already appear in earlier rows, so they are not repeated. Continuous Subarray Sum (523) and Subarray Sums Divisible by K (974) ask the modulo form of the same counting, which the next lesson covers. No Hard problem was selected.

Be aware of three limits. First, 1512 is a pairs question, not a subarray question, so it uses the value as the key and needs no prefix sums. Second, 437 runs the row's exact walk on tree paths and removes each record on the way back. Third, 2364 counts pairs with the derived key `nums[i] - i` instead of a prefix. The saved official data also has no Java method template, so the method names are my own choice.

![Diagram: Count Zero-Sum Subarrays Practice](../diagrams/zero-sum-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1512: count equal values"] --> B
 B["437: prefix counts on tree walks"] --> C
 C["2364: count derived keys"] --> D
 D["One idea: a map counts each key"]
```

</details>

[Editable diagram](../diagrams/zero-sum-practice.mmd).

## Easy

### 1512 Number of Good Pairs (Easy)

Official 1512: given an array of integers `nums`, return the number of good pairs. A pair `(i, j)` is called good if `nums[i] == nums[j]` and `i < j`. Official limits: `1 <= nums.length <= 100` and `1 <= nums[i] <= 100`. Examples: `[1,2,3,1,1,3]` answers 4, `[1,1,1,1]` answers 6 and `[1,2,3]` answers 0.

<details>
<summary>Hint 1</summary>

Each new value pairs with every earlier equal value. How many pairs end here?

</details>

<details>
<summary>Hint 2</summary>

Keep how often each value appeared. Walking left to right, the stored count of the current value is the number of good pairs that end here.

</details>

<details>
<summary>Hint 3</summary>

Add the stored count, then record the value. Each pair is counted once, at its right end.

</details>

## Medium

### 437 Path Sum III (Medium)

Official 437: given the `root` of a binary tree and an integer `targetSum`, return the number of paths where the sum of the values along the path equals `targetSum`. The path does not need to start or end at the root or a leaf, but it must go downwards. Official limits: the number of nodes is in the range `[0, 1000]`, `-10^9 <= Node.val <= 10^9` and `-1000 <= targetSum <= 1000`. Examples: the tree `[10,5,-3,3,2,null,11,3,-2,null,1]` with target 8 answers 3, and `[5,4,8,11,null,13,4,7,2,null,null,5,1]` with target 22 answers 3.

<details>
<summary>Hint 1</summary>

On one root-to-node walk, a downward path that ends here starts at an ancestor boundary. What does its sum say about the prefix sums?

</details>

<details>
<summary>Hint 2</summary>

The path sums to the target exactly when an ancestor boundary has prefix `current - target`. Keep how often each prefix appeared on the current walk, seeded with 0 once.

</details>

<details>
<summary>Hint 3</summary>

Add the node value, look up `prefix - target`, record the prefix and recurse. Remove the record on the way back, so only ancestors are ever counted.

</details>

### 2364 Count Number of Bad Pairs (Medium)

Official 2364: you are given a 0-indexed integer array `nums`. A pair of indices `(i, j)` is a bad pair if `i < j` and `j - i != nums[j] - nums[i]`. Return the total number of bad pairs in `nums`. Official limits: `1 <= nums.length <= 10^5` and `1 <= nums[i] <= 10^9`. Examples: `[4,1,3,3]` answers 5 and `[1,2,3,4,5]` answers 0.

<details>
<summary>Hint 1</summary>

Rewrite `j - i = nums[j] - nums[i]` by moving each index to the other side. What has to match for a good pair?

</details>

<details>
<summary>Hint 2</summary>

A pair is good exactly when `nums[i] - i` is equal. Equal keys are the ones a frequency map can count.

</details>

<details>
<summary>Hint 3</summary>

Count the good pairs with a map on the key, and subtract from all pairs `n * (n - 1) / 2`. Keep the count in a `long`.

</details>

## Order

Do 1512 first, where the key is the value itself and the counting shape stands alone. Then 437, where the prefix frequency walk moves onto a tree and needs the cleanup step. Do 2364 last: the algebra rewrite is the whole problem, and the map finishes it.
