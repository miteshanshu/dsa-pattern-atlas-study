# 2653 Sliding Subarray Beauty: value rank, not first arrival

[Chapter](../README.md) | [Repository](../../README.md)

## Verified official contract

[LeetCode 2653](https://leetcode.com/problems/sliding-subarray-beauty/) is Medium. Given nums, k and x, each complete size-k window contributes its xth smallest value when that value is negative, otherwise 0. Current bounds are n <= 100,000, 1 <= x <= k <= n and -50 <= nums[i] <= 50. The native method is getSubarrayBeauty(int[] nums, int k, int x).

This is not the first negative by original index. In [-2, -9, 4], x = 1 selects -9. A FIFO negative queue would select -2, which is wrong here. The values are ranked with repeated occurrences counted separately. Sorting a copied window is a useful O((n - k + 1) * k log k) baseline with O(k) temporary storage, plus the returned result.

## Use a bounded frequency distribution

Only values -50 through -1 can produce a negative output. Map them to buckets 0 through 49 by adding 50. Remove the outgoing negative's count, add the incoming negative's count and scan buckets in increasing value order. Start remaining at x. Subtract each bucket count until remaining <= 0; that bucket contains the requested occurrence rank. If there are fewer than x negatives, no bucket answers and the result remains 0.

Ignoring nonnegative values is safe because any nonnegative xth value is clipped to 0. It would not be safe for a general xth-smallest API. The code relies on the verified small value domain. Arbitrary signed-int input needs another structure and is not accepted by this native judge-specific method.

## Complete native Java

```java
class Solution {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        int[] negativeCounts = new int[50];
        int[] result = new int[nums.length - k + 1];
        for (int right = 0; right < nums.length; right++) {
            if (right >= k && nums[right - k] < 0) negativeCounts[nums[right - k] + 50]--;
            if (nums[right] < 0) negativeCounts[nums[right] + 50]++;
            if (right < k - 1) continue;
            int remaining = x;
            for (int bucket = 0; bucket < 50; bucket++) {
                remaining -= negativeCounts[bucket];
                if (remaining <= 0) { result[right - k + 1] = bucket - 50; break; }
            }
        }
        return result;
    }
}
```

The [packaged adapter](../src/main/java/atlas/window/adapters/p2653/SubarrayBeauty2653.java) contains the same algorithm for JUnit. The [comparison](../comparisons/negative-position-rank-and-extremum.md) separates this value-order query from positional order and maximum dominance.

## Dry run

For [1, -1, -3, -2, 3], k = 3, x = 2, the first window has negative counts {-3:1, -1:1}. Cumulative negative rank 2 reaches -1. The next window removes 1, which has no bucket, and adds -2, giving {-3:1, -2:1, -1:1}; rank 2 is -2. The last window removes -1 and adds 3, leaving {-3:1, -2:1}; rank 2 remains -2. Output is [-1, -2, -2].

For [-1, -2, -3, -4, -5], k = 2, x = 2, each output is the less-negative of the two values, giving [-1, -2, -3, -4]. The official third example [-3, 1, 2, -3, 0, -3], k = 2, x = 1 gives [-3, 0, -3, -3, -3]. All three official examples are in the [tests](../src/test/java/atlas/window/FirstNegativePracticeTest.java).

## Cost, edges and failure cases

Each incoming/outgoing update is constant work. Every complete window inspects at most 50 negative buckets, so time is O(n + 50 * (n - k + 1)), conventionally O(50 n) or O(n) under this fixed domain. Auxiliary counters use O(50), separate from O(n - k + 1) result storage. The input is unchanged.

x = 1 means the smallest negative by value, not the first negative. x = k returns 0 whenever at least one item is nonnegative. Duplicate values contribute their full multiplicity. Zero has no bucket. Remove the old occurrence before reading the new window's rank, and reset remaining for every window. Sorting the input once would destroy every window's original composition.

Independent scan-and-sort oracles check the native program on 30,000 local cases. This is an implemented contrast here, not closure of future frequency or rank source rows. No online acceptance or personal solve history is claimed. Return to the [practice hints](../problem-sets/first-negative-practice.md) to justify the data structure before the loop.

## Visual explanation

![Diagram: 2653 Sliding Subarray Beauty: value rank, not first arrival](../diagrams/subarray-beauty-2653.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["First window: 1, -1, -3; rank 2"] --> B["Negative value order: -3, -1"]
 B --> C["Second occurrence is -1"]
 C --> D["Next window: -1, -3, -2"]
 D --> E["Negative value order: -3, -2, -1"]
 E --> F["Second occurrence is -2"]
```

</details>
