# Solution: Minimum Difference in Sums After Removal of Elements (2163)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 2163](../diagrams/splitpoint-solution-2163.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Cut k lies between n and 2n"] --> B
 B["Left: smallest n sums by max-heap"] --> C
 C["Right: largest n sums by min-heap"] --> D
 D["Least left minus right over cuts"]
```

</details>

## Problem and contract

[Problem 2163](https://leetcode.com/problems/minimum-difference-in-sums-after-removal-of-elements/) gives `nums` of length `3 * n` and asks to remove exactly `n` elements, as a subsequence, so that the remaining `2 * n` elements split into a first part of `n` and a second part of `n`, and returns the minimum of `sumfirst - sumsecond`. Official examples: `[3, 1, 2]` gives `-1`, and `[7, 9, 5, 8, 1, 3]` gives `1`. Official constraints: `nums.length == 3 * n`, `1 <= n <= 10^5` and `1 <= nums[i] <= 10^5`.

## Approach

The first part comes from a prefix and the second from the rest, so a cut `k` with `n <= k <= 2n` fixes which elements may be used on each side. At each cut, the smallest first sum is the sum of the `n` smallest elements of `nums[0..k - 1]` and the largest second sum is the sum of the `n` largest of `nums[k..3n - 1]`, and the two are independent. A max-heap of size `n` keeps the smallest `n` of a growing prefix by dropping its largest, and its running sum is stored at each cut. A min-heap of size `n` swept from the right keeps the largest `n` of the suffix by dropping its smallest. The least left sum minus right sum over the cuts is the answer. Sums reach `10^10`, so they are `long`.

## Native code

```java
import java.util.Collections;
import java.util.PriorityQueue;

/** Standalone solution: smallest sum of n from the left part and largest sum of n from the right part at every cut, kept by two heaps. */
public final class RemovalDifference {
    public long minimumDifference(int[] nums) {
        int n = nums.length / 3;
        long[] left = new long[nums.length];
        PriorityQueue<Integer> largest = new PriorityQueue<>(Collections.reverseOrder());
        long sum = 0;
        for (int i = 0; i < 2 * n; i++) {
            largest.add(nums[i]);
            sum += nums[i];
            if (largest.size() > n) sum -= largest.poll();
            if (i >= n - 1) left[i] = sum;
        }
        PriorityQueue<Integer> smallest = new PriorityQueue<>();
        sum = 0;
        long best = Long.MAX_VALUE;
        for (int i = 3 * n - 1; i >= n; i--) {
            smallest.add(nums[i]);
            sum += nums[i];
            if (smallest.size() > n) sum -= smallest.poll();
            if (i <= 2 * n) best = Math.min(best, left[i - 1] - sum);
        }
        return best;
    }
}
```

## Complexity

O(n log n) time for the heap operations and O(n) space for the stored left sums and the heaps.

## What was tested

The official examples above, a full-limit input of 300000 values, and 1500 random arrays with n from one to three and values up to nine against a search over every set of removed elements, in the module tests, plus 30000 random cases from a separate harness.

## Mistakes to avoid

- Using `int` for sums: sums reach `10^10` and overflow.
- Reading the left array at `k` instead of `k - 1`: the left part ends just before the cut.
- Letting the heaps grow past `n`: each heap must drop an element as soon as it holds `n + 1`.
- Taking the largest `n` on the left or the smallest on the right: the difference is smallest when the left sum is small and the right sum is large.
