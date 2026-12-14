# Solution: Count Complete Subarrays in an Array (2799)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2799: a subarray is complete when its number of distinct values equals the number of distinct values in the whole array. Return the number of complete subarrays. Official limits: `1 <= nums.length <= 1000` and `1 <= nums[i] <= 2000`.

![Diagram: Solution: Count Complete Subarrays in an Array (2799)](../diagrams/at-most-solution-2799.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count distinct values in the array"] --> B
 B["Add right, track distinct in window"] --> C
 C["Complete? Drop left, add n minus right"] --> D
 D["Repeat until incomplete"]
```

</details>

[Editable diagram](../diagrams/at-most-solution-2799.mmd).

## Approach

This is the mirror of the lesson. A window is complete once it is big enough, so the rule can only break when elements leave on the left, not when they join on the right. First count the distinct values `need` in the whole array. Then slide: add `right`, and while the window `[left, right]` is complete, remove `nums[left]`. Before each removal, the window `[left, right]` is complete, and so is every window `[left, r]` with `r >= right`, because adding elements on the right never loses a distinct value. That is `n - right` complete subarrays that start at `left`. So each removal adds `n - right` to the total. Each complete subarray is counted once, at the smallest right end for which its start gives a complete window.

## Native code

```java
/** Standalone solution: count subarrays that contain every distinct value of the whole array. */
public final class CompleteSubarraysWindow {
    public int countCompleteSubarrays(int[] nums) {
        int[] freq = new int[2001];
        int need = 0;
        for (int x : nums) if (freq[x]++ == 0) need++;
        java.util.Arrays.fill(freq, 0);
        int have = 0, left = 0, total = 0;
        for (int right = 0; right < nums.length; right++) {
            if (freq[nums[right]]++ == 0) have++;
            while (have == need) {
                if (--freq[nums[left++]] == 0) have--;
                total += nums.length - right;
            }
        }
        return total;
    }
}
```

## Complexity

Time O(n) for the scan plus O(n) to count distinct values. The frequency table has size 2001, matching the value limit, so space is O(1) with respect to `n`. The answer is at most `n(n+1)/2`, which is 500500 for `n = 1000`, so an `int` total is enough here.

## What was tested

The native class returns 4 and 10 on the two official examples. It matches a direct count with a set per subarray on 2000 random arrays of length 1 to 14 with values 1 to 5, in `AtMostOddPracticeTest`. The separate harness (seed 1017, 30000 cases) also checks it with value ranges 1, 2, 4 and 2000, and printed `ok 30000 seed 1017`.

## Mistakes to avoid

Adding `right - left + 1` as in the at-most form. This rule counts how many right ends are still possible, not how many starts. Forgetting to reset the frequency table after counting the whole array. Removing `left` only once per right end when several removals can still leave a complete window. Using the whole-array distinct count after changing the array.

## A dry run on 1 3 1 2 2

Official example 1 answers 4. The whole array has 3 distinct values, so `need = 3` and `n = 5`.

- **right 0 to 2.** The windows `1`, `1 3` and `1 3 1` have 1, 2 and 2 distinct values. Nothing is complete. Total 0.
- **right 3, value 2.** The window `[0, 3]` has 3 distinct values, so it is complete. It adds `5 - 3 = 2`, the subarrays `[0, 3]` and `[0, 4]`. Remove index 0, a 1. The window `[1, 3]` is `3 1 2`, still complete, so it adds 2 more, `[1, 3]` and `[1, 4]`. Remove index 1, a 3. The window `[2, 3]` is `1 2`, not complete, so the loop stops. Total 4. Left is 2.
- **right 4, value 2.** The window `[2, 4]` is `1 2 2`, with 2 distinct values. Nothing is added. Total stays 4.

The four complete subarrays are `1 3 1 2`, `1 3 1 2 2`, `3 1 2` and `3 1 2 2`, as the official page lists.

## Why counting by the left edge works

For a fixed left edge, the complete subarrays are those whose right end is at least the first right end that makes the window complete. Once the loop finds a complete window `[left, right]`, all `n - right` right ends from `right` to the end work for this left. Then it moves `left` forward and checks again at the same `right`. A later right end is only reached when no left edge is complete at the current one, so no subarray is counted twice. For `5 5 5 5`, `need = 1`, and every right end removes one left, adding 4, 3, 2 and 1, for 10.
