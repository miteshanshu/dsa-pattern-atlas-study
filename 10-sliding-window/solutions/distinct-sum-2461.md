# 2461, Sum and multiplicity in one fixed window

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/01-fixed-size-sliding-window.md)

## Contract and recognition

[Official Medium problem](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/) asks for the maximum sum among length-k blocks whose elements are all distinct. If none qualify, return zero. Values are positive and at most 100,000, and 1<=k<=n<=100,000. The native method `maximumSubarraySum(int[] nums,int k)` returns long.

Fixed length chooses the boundaries. Distinctness chooses whether a full block is eligible, not how far left should move. I retain both a long sum and positive frequencies for the exact same live positions. A full block has k distinct values exactly when its map has k keys.

## Independent baseline

For every valid start, sum the k values and compare every pair of positions inside that block. If any pair is equal, reject the block. Otherwise compare its sum with the best eligible sum. Every candidate is visited and the pair check states distinctness directly, so the baseline is correct without reusing frequency updates.

The pair checks take O(k^2) worst-case time per block, giving O((n-k+1)&#42;k^2) total worst-case time. Numeric working storage is O(1). A rebuilt HashSet could improve this baseline to expected O((n-k+1)&#42;k) time with O(k) state, but it still discards overlap between adjacent blocks.

## Reuse both states

As right advances, first remove the old left occurrence when right>=k. Subtract its value from the sum, decrease its frequency and remove a zero key. Add the incoming value to the sum and increase its count. When right>=k-1, the block is full. Only then can frequency.size()==k establish that every live value occurs once.

If right<k-1, map size might equal the number of processed positions, but that is still a partial block. The fullness check prevents it from becoming a candidate. If outgoing and incoming values are equal, both updates still happen before observing eligibility.

## Correctness and the zero result

The sum invariant and frequency invariant hold for the same interval after each full transition. A block has exactly k positions. If there are k positive-count keys, each count must be one. Conversely, all distinct positions produce k keys. Thus the key-count test is equivalent to the requested eligibility condition.

After each eligible observation, best is the largest eligible sum seen so far. All full starts are observed exactly once. At the end best is the requested maximum if any block qualifies. Because the judge's values are positive, every eligible sum is positive. An initial best of zero therefore implements its explicit no-eligible-block rule safely.

This sentinel does not work for arbitrary signed values. The [general core](../src/main/java/atlas/window/FixedWindow.java) instead returns OptionalLong for its signed maximum. Keep that contract separate rather than implying this native positive-domain method solves a different problem.

## Native Java 17

The [ordinary judge file](../native/distinct-sum-2461/Solution.java) has no dependency on the repository. The [packaged adapter](../src/main/java/atlas/window/adapters/p2461/DistinctSum2461.java) changes only package and class declarations. Runtime checks reject null and invalid width; numerical values follow the judge contract.

```java
class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        java.util.Objects.requireNonNull(nums, "nums");
        if (k <= 0 || k > nums.length) throw new IllegalArgumentException("invalid width");
        // The judge requires positive values; zero means no eligible window.
        java.util.Map<Integer, Integer> frequency = new java.util.HashMap<>();
        long sum = 0;
        long best = 0;
        for (int right = 0; right < nums.length; right++) {
            if (right >= k) {
                int outgoing = nums[right - k];
                sum -= outgoing;
                int remaining = frequency.get(outgoing) - 1;
                if (remaining == 0) frequency.remove(outgoing);
                else frequency.put(outgoing, remaining);
            }
            int incoming = nums[right];
            sum += incoming;
            frequency.put(incoming, frequency.getOrDefault(incoming, 0) + 1);
            if (right >= k - 1 && frequency.size() == k) best = Math.max(best, sum);
        }
        return best;
    }
}
```

## Complete dry run

For [1,5,4,2,9,9,9] and k=3, [1,5,4] sums to 10 with three keys, so best becomes 10. Removing 1 and adding 2 gives [5,4,2], sum 11 and best 11. Removing 5 and adding 9 gives [4,2,9], sum 15 and best 15.

Next remove 4 and add another 9. The block [2,9,9] sums to 20 but has only two keys, so it cannot replace best. Next [9,9,9] sums to 27 with one key and also fails. There are five candidates, and the result stays 15. A sum-only scan would choose the wrong block.

For [4,4,4] and k=3, the single block has one key and none qualifies, so return zero. For k=1, every full singleton is eligible. A sum such as 5,000,050,000 over distinct positive values needs long even though the count and indices fit int.

## Complexity, bugs and revision

Each position enters once and expires at most once. HashMap operations give expected/amortized O(n) time under ordinary dispersion and resizing behavior. At most k live keys use O(k) working storage, and the scalar long return uses O(1) output storage. Input is unchanged. There is no per-window output list in this native method.

A set cannot expire one of several equal occurrences correctly without extra information. Keeping zero keys makes map size lie about distinctness. Scanning the map to rebuild a sum adds avoidable work. Observing between removal and insertion tests the wrong interval. Sorting the input changes the original consecutive blocks.

Separate compilation and independent pair-check baselines validate this native program locally. [Practice tests](../src/test/java/atlas/window/FixedWindowPracticeTest.java) include both official examples, wide sums and random rebuilt answers. No online acceptance is claimed. For revision, prove why k keys imply k distinct positions only after the width is known to be k, and explain which assumption makes zero a safe sentinel.

## Visual reasoning

![Diagram: 2461, Sum and multiplicity in one fixed window](../diagrams/distinct-sum-2461.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["[4,2,9]<br/>sum 15, keys 3, eligible"] --> B["Remove 4<br/>sum 11, keys 2"]
 B --> C["Add second 9<br/>sum 20, keys still 2"]
 C --> D["[2,9,9] has width 3<br/>but only 2 distinct values"]
 D --> E["Reject larger sum 20<br/>keep eligible best 15"]
```

</details>

[Editable diagram](../diagrams/distinct-sum-2461.mmd).
