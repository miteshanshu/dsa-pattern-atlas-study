# Exact 992 counts the difference of two nested sets

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Contract and relation to this lesson

Official Hard [Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/) has 1 <= n <= 20000 and 1 <= values, K <= n. It counts nonempty contiguous ranges with exactly K types. This is an alternate two-complete-pass implementation; the earlier simultaneous-frontier solution stays unchanged. Practice here does not complete the later exact-K source row 10.10.

## Baseline and identity

Enumerate every start/end pair, count distinct types, and increment when support equals K. Expected quadratic maintained-map work is enough for a reference but not the optimized route. Let A (K) be the set of ranges with at most K types. A (K-1) is a subset. Removing that subset leaves exactly the ranges with K types, so answer=countAtMost (K)-countAtMost (K-1).

Each at-most pass fully repairs to the earliest valid start. All later starts through right are valid, so add right-left+1. The two passes may have different boundaries, so complete them independently rather than sharing a mutated map. At K 1, the second budget is 0 and returns 0 through ordinary empty-window repair.

For [1, 2, 1, 2, 3], K 2, the at-most counts are 12 and 5, giving 7. For [1, 2, 1, 3, 4], K 3, the answer is 3. Tests verify every current official example and compare independent pair-enumeration counts.

## Costs and bounds

Two expected-linear scans are still O(n). Each pass transiently stores at most min (n, K+1) keys; maps from finished calls do not need to coexist. Counts use long internally. The maximum total count at official n 20000 is 200010000, so the final result fits int. Math.toIntExact makes that conversion explicit rather than relying on an unchecked narrowing cast.

Do not subtract best lengths; the identity is about counted sets. Exactly-K validity is not hereditary under taking subranges. Do not call a final invalid length-only candidate a source of valid suffix counts. Input is read-only and official K is positive.

## Original ordinary Java class

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return Math.toIntExact(atMost(nums, k) - atMost(nums, k - 1));
    }

    private long atMost(int[] nums, int k) {
        Map<Integer,Integer> counts = new HashMap<>();
        int left = 0;
        long total = 0;
        for (int right = 0; right < nums.length; right++) {
            counts.put(nums[right], counts.getOrDefault(nums[right], 0) + 1);
            while (counts.size() > k) {
                int old = nums[left++], next = counts.get(old) - 1;
                if (next == 0) counts.remove(old);
                else counts.put(old, next);
            }
            total += right - left + 1;
        }
        return total;
    }
}
```

The matching packaged adapter and independent checks use the same method body. These are local validations, not an online verdict. Return to the [practice route](../problem-sets/distinct-budget-practice.md).

## Visual explanation

![Diagram: Exact 992 counts the difference of two nested sets](../diagrams/distinct-budget-two-pass-992.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count all ranges with at most K types"] --> B
 B["Count all with at most K minus one types"] --> C
 C["Second set is nested inside first"] --> D
 D["Subtract long totals"] --> E
 E["Convert under official result bounds"]
```

</details>

[Editable diagram source](../diagrams/distinct-budget-two-pass-992.mmd).
