# Solution: Partition Array into Disjoint Intervals (915)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 915](../diagrams/prefixextreme-solution-915.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Smallest value from each position on"] --> B
 B["Running maximum of the left"] --> C
 C["Try left lengths from 1 upward"] --> D
 D["First length where max <= min"]
```

</details>

## Problem and contract

[Problem 915](https://leetcode.com/problems/partition-array-into-disjoint-intervals/) asks to split `nums` into a non-empty left and a non-empty right contiguous part so that every left element is at most every right element and the left is as short as possible, and returns the length of the left part. Official examples: `[5, 0, 3, 8, 6]` gives `3`, and `[1, 1, 1, 0, 6, 12]` gives `4`. Official constraints: `2 <= nums.length <= 10^5`, `0 <= nums[i] <= 10^6`, and at least one valid answer exists.

## Approach

Every left element is at most every right element exactly when the largest left element is at most the smallest right element. One pass from the right builds the smallest value from each position to the end. Then the left length grows from `1` while a running maximum of the left is kept, and the first length where that maximum is at most the smallest of the right is the answer. The statement guarantees a valid split, so the method returns `n` only as a placeholder that is never reached on valid input.

## Native code

```java
/** Standalone solution: smallest left length where the prefix maximum is at most the suffix minimum. */
public final class DisjointIntervals {
    public int partitionDisjoint(int[] nums) {
        int n = nums.length;
        int[] suffixMin = new int[n];
        suffixMin[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) suffixMin[i] = Math.min(suffixMin[i + 1], nums[i]);
        int prefixMax = nums[0];
        for (int k = 1; k < n; k++) {
            if (prefixMax <= suffixMin[k]) return k;
            prefixMax = Math.max(prefixMax, nums[k]);
        }
        return n;
    }
}
```

## Complexity

O(n) time and O(n) space for the suffix minimum array.

## What was tested

The official examples above, a full-limit input of 100000 values built so that a valid split exists, and 4000 random arrays of two to eleven elements with values below ten against a check of every pair, skipping arrays with no split, in the module tests, plus 30000 random cases from a separate harness.

## Mistakes to avoid

- Comparing with a strict inequality: equal values may sit on both sides of the cut.
- Reading `suffixMin[k - 1]` for the right side: the right part starts at `k`.
- Updating the running maximum before testing the cut: the cut at `k` uses the maximum of the first `k` elements only.
