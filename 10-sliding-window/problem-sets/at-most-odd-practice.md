# At Most Odd Practice

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Three problems

These are my own ordered practice notes, not a record of attempts. The statements, examples and limits come from the official pages read for this lesson: [3258](https://leetcode.com/problems/count-substrings-that-satisfy-k-constraint-i/) (Easy), [2799](https://leetcode.com/problems/count-complete-subarrays-in-an-array/) (Medium) and [2537](https://leetcode.com/problems/count-the-number-of-good-subarrays/) (Medium). Solutions are in [3258](../solutions/k-constraint-3258.md), [2799](../solutions/complete-subarrays-2799.md) and [2537](../solutions/good-subarrays-2537.md). Each page has complete native code that I tested against a direct oracle, not an online verdict.

None of the three asks for "at most k odd numbers". The first counts substrings where either of two counts is at most `k`. The other two flip the sense: a window is valid once it is large enough, and the loop counts by the left edge. They use the same two moving edges as the lesson.

![Diagram: At Most Odd Practice](../diagrams/at-most-odd-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["3258: two counts, shrink on both"] --> B
 B["2799: complete once distinct is full"] --> C
 C["2537: complete once pairs reach k"] --> D
 D["One idea: count by the left edge"]
```

</details>

[Editable diagram](../diagrams/at-most-odd-practice.mmd).

## Easy

### 3258 Count Substrings That Satisfy K-Constraint I (Easy)

Official 3258: a binary string satisfies the k-constraint when it has at most `k` zeros or at most `k` ones. Count the substrings of `s` that satisfy it. Official limits: `1 <= s.length <= 50`, `1 <= k <= s.length`, and every character is `0` or `1`.

<details>
<summary>Hint 1</summary>

The rule is satisfied by either count being small. Think about what stays true when you cut characters from the left.
</details>

<details>
<summary>Hint 2</summary>

If a window satisfies the rule, so does any shorter window that ends at the same place. Count by right end.
</details>

<details>
<summary>Hint 3</summary>

Keep a count of zeros and a count of ones. Shrink only while both are above `k`.
</details>

## Medium

### 2799 Count Complete Subarrays in an Array (Medium)

Official 2799: a subarray is complete when its number of distinct values equals the number of distinct values in the whole array. Return the number of complete subarrays. Official limits: `1 <= nums.length <= 1000` and `1 <= nums[i] <= 2000`.

<details>
<summary>Hint 1</summary>

The target is the number of distinct values in the whole array. Count it first.
</details>

<details>
<summary>Hint 2</summary>

Once a window is complete, any longer window to the right with the same start is also complete.
</details>

<details>
<summary>Hint 3</summary>

Slide the left edge while the window is complete, and add the number of right ends still available each time.
</details>

### 2537 Count the Number of Good Subarrays (Medium)

Official 2537: a subarray is good when it has at least `k` pairs of indices `(i, j)` with `i < j` and `arr[i] == arr[j]`. Return the number of good subarrays. Official limits: `1 <= nums.length <= 10^5` and `1 <= nums[i], k <= 10^9`.

<details>
<summary>Hint 1</summary>

Pairs of equal values inside a window come from how many copies of each value it holds.
</details>

<details>
<summary>Hint 2</summary>

When a value appears `f` times and you add one more, `f` new pairs appear. Removing one copy from `f + 1` removes `f`.
</details>

<details>
<summary>Hint 3</summary>

Use the same shrink-while-valid loop as the complete-subarray problem, and keep the pair count in a `long`.
</details>

## Hard

No Hard problem is selected in this lesson.

## Order

Do 3258 first, since it is the at-most loop with a rule built from two counts. Then 2799, which flips the rule to "large enough". Do 2537 last, because the pair count needs the update rule worked out before the loop applies.
