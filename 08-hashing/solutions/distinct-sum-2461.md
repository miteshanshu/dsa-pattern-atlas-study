# 2461. Maximum Sum of Distinct Subarrays With Length K

[Hashing](../README.md) | [Repository root](../../README.md)

## Count and sum describe the same window

[Maximum Sum of Distinct Subarrays With Length K](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/) is Medium. The current Java signature returns long. The judge guarantees `1<=k<=nums.length<=100000` and values from 1 through 100000. Return 0 if no complete length-k window has all distinct values.

The fixed-window ledger already knows multiplicities. Attach a long sum to the same interval. A complete k-position window is all-distinct exactly when its number of positive keys is k. Checking just the sum or just whether the incoming value was new is insufficient.

![Diagram: 2461. Maximum Sum of Distinct Subarrays With Length K](../diagrams/distinct-sum-2461.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 subgraph A["Accept distinct window"]
 a["4 2 9<br/>sum 15, keys 3<br/>width 3 equals key count"]
 end
 subgraph B["Reject repeated window"]
 b["2 9 9<br/>sum 20, keys 2<br/>larger sum is not enough"]
 end
 A ~~~ B
```

</details>

[Editable source](../diagrams/distinct-sum-2461.mmd).

## Baseline and change in state

A baseline rebuilds a set and recomputes a long sum for each candidate. Expected time is O((n-k+1)k), auxiliary state O(k). A pairwise uniqueness baseline can avoid hashing at O((n-k+1)k²) worst-case time. Both are useful for small independent checks.

In the optimized scan, subtract the outgoing value and decrement its frequency when right>=k. Then add the incoming value and increment its frequency. After right>=k-1, the window is complete. Compare its sum with best only if the map contains k keys. This last condition rejects duplicates without iterating through every count.

## Original native implementation

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> live = new HashMap<>();
        long sum = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            if (right >= k) {
                int outgoing = nums[right - k];
                sum -= outgoing;
                int remaining = live.get(outgoing) - 1;
                if (remaining == 0) live.remove(outgoing);
                else live.put(outgoing, remaining);
            }
            int incoming = nums[right];
            sum += incoming;
            live.put(incoming, live.getOrDefault(incoming, 0) + 1);
            if (right >= k - 1 && live.size() == k) best = Math.max(best, sum);
        }
        return best;
    }
}
```

[Native file](../native/distinct-sum-2461/Solution.java) and [runnable adapter](../src/main/java/atlas/hashing/adapters/windowdistinct/DistinctSum2461.java) have the same algorithm. The separate [general helper](../src/main/java/atlas/hashing/DistinctWindowPractice.java) accepts signed values and returns OptionalLong. It distinguishes no valid window from a valid negative maximum. That is a different API contract, not a change to the official positive-input task.

## Follow the official example

For `[1,5,4,2,9,9,9]`,k=3, candidate sums are 10,11,15,20,27. The first three windows have three keys; the final two do not. The valid maximum is 15 from `[4,2,9]`. A maximum over every sum would incorrectly choose 27. In `[4,4,4]`,k=3, key count 1 rejects the only window and the native method returns 0.

Initialization is implicit warmup. Before the first complete window, the method has fewer than k positions and cannot update best. After each later expiry and insertion, frequency state and sum again describe exactly the last k positions. A window of k positions has k distinct values if and only if all its multiplicities are 1. Therefore every accepted candidate is valid and every valid complete window is compared once. Taking their maximum gives the answer.

## Overflow and contract traps

The official upper sum can be 10000000000, larger than int. Use long for the running sum and returned result. The test with values 1 through 100000 and width 100000 has sum 5000050000. All these values are distinct and valid under the official bound. Individual array values and counts remain int.

Starting best at 0 is correct here only because values are positive and the judge defines 0 for absence. For signed input `[-2,-1,-7]`,width 2, the correct valid maximum is-3, not 0. The generic OptionalLong helper captures that distinction. It also returns empty for positive width larger than input rather than reading beyond the array.

Expected time is O(n), since every value enters and leaves once and map operations have the usual hashing assumptions. Auxiliary storage is O(k); output is one long. The map can keep k keys after the insertion, and never needs a range-sized frequency array. A deterministic ordered-map alternative has O(n log(k+1)) update time.

Common mistakes are using int for sum, checking before warmup, failing to remove zero keys and retaining only a set while repeated values are allowed in rejected windows. The algorithm must continue tracking rejected windows correctly so later valid windows can emerge. The [source note](../notes/12-distinct-elements-in-window.md) explains that exact expiry invariant; [992](exact-distinct-992.md) changes the constraint to a variable distinct budget.
