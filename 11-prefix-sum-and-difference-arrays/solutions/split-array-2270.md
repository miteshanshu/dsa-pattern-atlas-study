# Solution: Number of Ways to Split Array (2270)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2270: given a 0-indexed integer array `nums` of length `n`, `nums` has a valid split at index `i` if the sum of the first `i + 1` elements is greater than or equal to the sum of the last `n - i - 1` elements, and there is at least one element to the right of `i`, so `0 <= i < n - 1`. Return the number of valid splits. Official limits: `2 <= nums.length <= 10^5` and `-10^5 <= nums[i] <= 10^5`.

![Diagram: Solution: Number of Ways to Split Array (2270)](../diagrams/prefix-sum-solution-2270.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Total of all values"] --> B
 B["Walk left, keep the left sum"] --> C
 C["Right sum is total minus left"] --> D
 D["Count the cuts where left is at least right"]
```

</details>

[Editable diagram](../diagrams/prefix-sum-solution-2270.mmd).

## Approach

Compute the total first. Then walk from the left with a running left sum. After adding `nums[i]` the left part is the first `i + 1` values, and the right part is everything else, whose sum is the total minus the left sum. Count the index when the left sum is at least that. The last index is skipped, because the right part must not be empty. This is the cut rule of the prefix array with the array replaced by one running variable, since each question is about the front part in walk order.

## Native code

```java
/** Standalone solution: count the cuts whose left sum is at least the right sum, from the total and a running left sum. */
public final class SplitArrayWays {
    public int waysToSplitArray(int[] nums) {
        long total = 0;
        for (int v : nums) total += v;
        long left = 0;
        int count = 0;
        for (int i = 0; i + 1 < nums.length; i++) {
            left += nums[i];
            if (left >= total - left) count++;
        }
        return count;
    }
}
```

## Complexity

Time O(n): one pass for the total and one for the cuts. Space O(1). The total can reach `10^5 * 10^5 = 10^10`, so the sums are `long`.

## What was tested

The native class returns 2 and 2 on the two official examples. It matches a count that sums both parts of every cut directly on 3000 random arrays of length 2 to 13 with values from -10 to 10, in `PrefixSumPracticeTest`. The same file runs 100000 values of 100000 each and gets 50000 splits, where the total of 10000000000 is above the `int` range. The separate harness (seed 1021, 30000 cases) printed `ok 30000 seed 1021`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Using `int` for the sums, which overflows near 2147483647. Counting the last index, where the right part is empty. Using strictly greater instead of greater or equal. Computing the right sum with a second loop for every cut, which makes the pass O(n squared). Forgetting that values can be negative, so the left sum is not always growing and no early stop is possible.

## A dry run on 10 4 -8 7

Official example 1 answers 2. The total is 13. The prefix cells are 0, 10, 14, 6 and 13.

- Cut after index 0: left 10, right 3, so yes.
- Cut after index 1: left 14, right -1, so yes.
- Cut after index 2: left 6, right 7, so no.

The last index has no right part and is skipped. Two cuts count, and the answer is 2.

Example 2, `2 3 1 0`, has total 6 and cells 0, 2, 5, 6 and 6. The cuts give left 2 against right 4 (no), 5 against 1 (yes) and 6 against 0 (yes), so the answer is 2.

## Why the right sum is the total minus the left

The left part and the right part together are the whole array, so their sums add to the total. Knowing the total and the left sum gives the right sum with one subtraction, and no second loop is needed. The total is computed once, before the walk, which is the only reason to make a first pass.
