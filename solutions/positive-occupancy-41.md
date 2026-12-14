# First Missing Positive with In-Place Occupancy

![Diagram: positive-occupancy-41](../07-sorting-algorithms/diagrams/positive-occupancy-41.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 3, 4, -1, 1"] --> B["Place 3 at index 2: -1, 4, 3, 1"]
 B --> C["Place 4 at index 3: -1, 1, 3, 4"]
 C --> D["Place 1 at index 0: 1, -1, 3, 4"]
 D --> E["Index 0 has 1; index 1 does not have 2"]
 E --> F["Return 2; values outside 1 through n need no slot"]
```

</details>

[LeetCode 41: First Missing Positive](https://leetcode.com/problems/first-missing-positive/) is Hard and free. The Java method is `public int firstMissingPositive(int[] nums)`. Length is 1 through 100000 and values can be any signed int. The required time is O(n), with O(1) auxiliary space.

This is a related direct-addressing problem, but the final solution is not stable counting sort. The distinction matters. A frequency or boolean array of n slots would find the answer in linear time but fail the constant-space requirement. A full signed-key histogram would be much worse. We use the mutable input itself to represent occupancy.

## Baseline and domain reduction

For every candidate positive, scan the input for its presence. The first absent value is the answer. Among n values, at least one of 1 through n+1 must be missing, so this baseline is O(n squared) time and O(1) extra space. A set gives a simple O(n)-expected-time, O(n)-space oracle. Sorting then scanning takes O(n log n) comparison work.

Only values 1 through n can fill the first n positive slots. Values <=0 or >n cannot change which of those slots are occupied. If all n slots are present, answer n+1. This proves that ignoring out-of-range values for placement is safe for this answer, unlike ignoring keys in a full ordering.

## Place each relevant value at its own address

Value v belongs at index v-1. At current index i, if nums[i] is within 1 through n and its destination does not already hold the same value, swap it there. Recheck the displaced value with a while loop. If the destination already has v, stop; moving another copy there would only swap equal values forever.

Every successful swap permanently fills a previously incorrect destination with its own value. A correct slot is never broken later: only its own equal value would target it, and the equality guard blocks that swap. Thus there are at most n successful swaps across all while loops, not n swaps per outer iteration. Invalid or duplicate values end the current chain.

## Original native-compatible implementation

```java
class Solution {
    public int firstMissingPositive(int[] nums) {
        java.util.Objects.requireNonNull(nums);
        int n = nums.length;
        if (n == Integer.MAX_VALUE) throw new IllegalArgumentException("answer outside int");
        for (int i = 0; i < n; i++) {
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int destination = nums[i] - 1;
                int displaced = nums[destination];
                nums[destination] = nums[i];
                nums[i] = displaced;
            }
        }
        for (int i = 0; i < n; i++) if (nums[i] != i + 1) return i + 1;
        return n + 1;
    }
}
```

## Actual dry run and correctness

For `[3,4,-1,1]`, i=0 moves 3 to index 2, leaving `[-1,4,3,1]`. The displaced -1 is irrelevant. At i=1, move 4 to index 3 for `[-1,1,3,4]`, then move displaced 1 to index 0 for `[1,-1,3,4]`. The next -1 stops. Slots 2 and 3 already match. The first mismatch is index 1, so return 2.

After placement, any present v in 1 through n has its destination filled. Its original position was either processed until v was placed, or it was displaced into a chain that does the same. A duplicate only stops when another copy already occupies the destination. Therefore the first slot i with nums[i] != i+1 identifies a missing positive. All smaller positive slots matched. If there is no mismatch, every 1 through n is present and n+1 is the answer.

The three official examples are `[1,2,0]` giving 3, `[3,4,-1,1]` giving 2, and `[7,8,9,11,12]` giving 1. Duplicate `[1,1]` gives 2. Nonpositive values alone give 1. Signed extrema are safely ignored by the range checks before subtracting 1 or indexing.

## Time, ownership and tests

There are n outer positions, at most n successful placements and O(n) final inspection. Time is O(n), auxiliary workspace O(1), no recursive stack. The array is mutated and original order is not preserved. If callers need it unchanged, copying adds O(n) storage, so do not keep the constant-space claim for that wrapper.

Empty input returns 1 as an extension beyond the native domain. Null is rejected. The numeric maximum-array guard avoids overflowing n+1, not allocation limits. Short-circuit evaluation checks 1 <= value <= n before evaluating destination indexing. Reversing those conditions could index out of bounds.

JUnit enumerates 97656 arrays over -1 through 3 through length 7 against a HashSet membership oracle. It also checks full signed extrema, duplicates and a 100000-value reverse permutation. Exact isolated native compilation passes 15000 seeded cases plus all three official examples. These are local results, not online acceptance.

Do not advance i immediately after one swap, omit the duplicate guard, or confuse this partial occupancy arrangement with a sorted stable output. Explain the monotone number of correct destination slots for amortized work. Compare [counting-sort destinations](../patterns/exclusive-prefix-destinations.md), [domain reduction](../comparisons/counting-sort-and-domain-reduction.md) and [practice](../problem-sets/counting-destinations-practice.md).

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
