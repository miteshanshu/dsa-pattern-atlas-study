# 992. Subarrays with K Different Integers

[Hashing](../README.md) | [Repository root](../../README.md)

## The target is not a width

[Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/) is Hard. The current Java method returns int. Input length is 1 to 20000, and both values and k lie from 1 through input length. Count all nonempty contiguous ranges containing exactly k different values. Their lengths can differ.

For `[1,2,1,2,3]`,k=2, `[1,2]` and `[1,2,1,2]` both qualify. A fixed-width scan cannot represent that objective. The useful shared component is the positive frequency ledger, not a fixed expiry index.

![Diagram: 992. Subarrays with K Different Integers](../diagrams/exact-distinct-992.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Input 1 2 1 2 3<br/>target 2 distinct"]
 A --> B["Pass A: at most 2<br/>add 1 2 3 4 2<br/>total 12"]
 B --> C["Pass B: at most 1<br/>add 1 1 1 1 1<br/>total 5"]
 C --> D["Subtract totals<br/>12 minus 5 equals 7"]
```

</details>

[Editable source](../diagrams/exact-distinct-992.mmd).

## Why subtract two easier totals

Let A(t) count nonempty subarrays with at most t distinct values. Every range in A(k) belongs to exactly one of two groups: it has exactly k distinct values, or it has at most k-1. Thus the desired total is A(k)-A(k-1). No range is counted with negative multiplicity; we are subtracting a nested set of ranges.

A pair-of-endpoints baseline enumerates every subarray and counts its distinct values. Using a fresh set for every start and extending right gives expected O(n²) time and O(n) auxiliary state. A smaller pair-scan oracle can be slower but independent of the optimized map logic. We use these small-range references in tests instead of claiming that matching another optimized loop proves correctness.

## One at-most pass

Extend right by one position and add its count. While map size exceeds limit, expire the leftmost occurrence and advance left. At the observation point, the range `[left,right]` has at most limit distinct values. Every start from left through right defines a valid suffix, because deleting a prefix cannot create a new distinct value. There are right-left+1 such starts.

Why are earlier starts invalid? A start is discarded only while its current range exceeds the budget. Extending right later cannot reduce distinct count for that same start. Therefore previously discarded starts remain invalid; the shrink loop stops at the earliest start that works now. Adding its suffix count covers exactly all valid subarrays ending at this right endpoint, once each.

## Original native implementation

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return Math.toIntExact(atMost(nums, k) - atMost(nums, k - 1));
    }

    private long atMost(int[] nums, int limit) {
        if (limit <= 0) return 0;
        Map<Integer, Integer> live = new HashMap<>();
        int left = 0;
        long total = 0;
        for (int right = 0; right < nums.length; right++) {
            int incoming = nums[right];
            live.put(incoming, live.getOrDefault(incoming, 0) + 1);
            while (live.size() > limit) {
                int outgoing = nums[left++];
                int remaining = live.get(outgoing) - 1;
                if (remaining == 0) live.remove(outgoing);
                else live.put(outgoing, remaining);
            }
            total += (long) right - left + 1;
        }
        return total;
    }
}
```

The [native source](../native/exact-distinct-992/Solution.java) has no repository dependencies. The [adapter](../src/main/java/atlas/hashing/adapters/windowdistinct/ExactDistinct992.java) changes only package and class name. The [general helper](../src/main/java/atlas/hashing/DistinctWindowPractice.java) returns long and accepts arbitrary int values. Negative values do not break distinct-budget monotonicity because this is not a sum threshold.

## Trace every contribution

For `[1,2,1,2,3]`, A(2) adds 1,2,3,4,2 for the five right endpoints. The total is 12. At the final 3, the left boundary moves to the final 2 at index 3, leaving `[2,3]`. Both `[2,3]` and `[3]` are counted by the at-most pass. A(1) adds 1 at every endpoint, total 5. Their difference is 7.

The fact that `[3]` appears in A(2) is not a bug: it will also appear in A(1) and cancel. Trying to count only exact windows during a single shrink loop often loses this accounting. For `[1,2,1,3,4]`,k=3, the valid ranges are `[1,2,1,3]`, `[2,1,3]` and `[1,3,4]`, total 3.

## Bounds, costs and failure cases

Each pass moves right n times and left at most n times, so there are O(n) updates. With normal hash dispersion, two passes still have expected O(n) total time. Auxiliary state is O(min(n,k+1)) including a possible newly added key before repair, and O(min(n,k)) after repair. The second pass runs after the first and does not need a second retained map at the same time.

A long accumulator is safe for the generic API because the number of nonempty subarrays can reach n(n+1)/2. At the official n=20000 bound, the maximum is 200010000, which fits int. The native method keeps long arithmetic internally, then checks the final narrowing with Math.toIntExact. For 100000 equal values and target 1, the general helper returns 5000050000. Copying the official int return into a larger generic contract would overflow.

A budget of 0 or less admits no nonempty range. Returning 0 before processing also prevents an over-shrink loop for the A(0) helper. Removing a prefix never increases distinct count, which is the monotone fact this proof requires. Arbitrary exact-sum predicates with signed values do not gain the same proof from this code.

A single if instead of while can leave multiple excessive keys. Retaining zero counts makes the budget wrong. Incrementing total only once per endpoint ignores multiple valid starts. Using k as a fixed position width solves a different task. The [comparison](../comparisons/fixed-width-and-distinct-budget.md) keeps these boundary rules separate, and the [practice ladder](../problem-sets/window-distinct-practice.md) explains their progression without changing source coverage.
