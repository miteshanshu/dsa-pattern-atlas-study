# Sliding Median Practice

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Three problems

These are my own ordered practice notes, not a record of attempts. The statements, examples and limits come from the official pages read for this lesson: [3318](https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-i/) (Easy), [3321](https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-ii/) (Hard) and [1825](https://leetcode.com/problems/finding-mk-average/) (Hard). Solutions are in [3318](../solutions/x-sum-3318.md), [3321](../solutions/x-sum-large-3321.md) and [1825](../solutions/mk-average-1825.md). Each page has complete native code that I tested against a direct oracle, not an online verdict.

The row's own problem is Sliding Window Median, 480, and its sample is in the [note](../notes/19-sliding-window-median.md) and its official examples are in the tests. Its heap-chapter relative, Find Median from Data Stream, 295, is left for the heap chapter. The three problems below are the ones I could verify as free to read, and none is a plain two-heap median.

Be aware of two limits. First, no Medium problem is selected here, so the set goes from Easy to Hard. Second, 3318 does not need either technique of the row, since its limits are 50. It is there to teach the rule that 3321 keeps up to date.

![Diagram: Sliding Median Practice](../diagrams/sliding-median-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["3318: recount each window"] --> B
 B["3321: two ordered sets of pairs"] --> C
 C["1825: three ordered multisets"] --> D
 D["One idea: keep the middle in order"]
```

</details>

[Editable diagram](../diagrams/sliding-median-practice.mmd).

## Easy

### 3318 Find X-Sum of All K-Long Subarrays I (Easy)

Official 3318: given an integer array `nums` and two integers `k` and `x`, the x-sum of an array keeps only the occurrences of its `x` most frequent values, where a tie in count goes to the bigger value, and adds them up. If the array has fewer than `x` distinct values, the x-sum is the sum of the array. Return an array `answer` of length `n - k + 1` where `answer[i]` is the x-sum of `nums[i..i + k - 1]`. Official limits: `1 <= n <= 50`, `1 <= nums[i] <= 50` and `1 <= x <= k <= n`.

<details>
<summary>Hint 1</summary>

Count the values of one window with a map. Only the pairs of count and value matter.
</details>

<details>
<summary>Hint 2</summary>

Sort the pairs with the higher count first. On equal counts, the bigger value comes first.
</details>

<details>
<summary>Hint 3</summary>

Add count times value for the first x pairs, or for all pairs if there are fewer than x.
</details>

## Medium

No Medium problem is selected in this lesson.

## Hard

### 3321 Find X-Sum of All K-Long Subarrays II (Hard)

Official 3321: the statement and the x-sum rule are the same as in 3318. Return an array `answer` of length `n - k + 1` where `answer[i]` is the x-sum of `nums[i..i + k - 1]`. Official limits: `1 <= n <= 10^5`, `1 <= nums[i] <= 10^9` and `1 <= x <= k <= n`.

<details>
<summary>Hint 1</summary>

The rule is the same as in 3318, but a rescan of each window is too slow for 100000 values.
</details>

<details>
<summary>Hint 2</summary>

Keep every distinct value as a pair of count and value in an ordered set, and split the pairs into the best x and the rest.
</details>

<details>
<summary>Hint 3</summary>

When a count changes, take the old pair out, put the new one in, refill the top, then swap while the best of the rest beats the worst of the top. Keep the sum in a long.
</details>

### 1825 Finding MK Average (Hard)

Official 1825: implement a class `MKAverage(int m, int k)` with `void addElement(int num)` and `int calculateMKAverage()`. The average is -1 while the stream has fewer than `m` values. Otherwise copy the last `m` values, remove the `k` smallest and the `k` largest, and return the average of the rest, rounded down. Official limits: `3 <= m <= 10^5`, `1 < k*2 < m`, `1 <= num <= 10^5`, and at most 10^5 calls to the two methods.

<details>
<summary>Hint 1</summary>

Only the sum of the middle part of the last m values is needed, not its order.
</details>

<details>
<summary>Hint 2</summary>

Keep three ordered multisets: the k smallest, the k largest and the rest, each with a size and a sum.
</details>

<details>
<summary>Hint 3</summary>

Add the new value to the right part, remove the oldest from its part, then move values across the two edges until the sizes are right.
</details>

## Order

Do 3318 first, so the x-sum rule is clear on windows you can count by hand. Then 3321, where the same rule needs two ordered sets of pairs. Do 1825 last: it keeps a window of the last `m` values and needs three parts instead of two.
