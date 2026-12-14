# 1968. Array With Elements Not Equal to Average of Neighbors

[Practice](../07-sorting-algorithms/problem-sets/wave-practice.md) | [Wave note](../07-sorting-algorithms/notes/16-wave-zigzag-sorting.md) | [Repository](../README.md)

[Official problem](https://leetcode.com/problems/array-with-elements-not-equal-to-average-of-neighbors/), Medium/free, checked 25 November 2026. Values are distinct. Every interior value must differ from the mathematical average of its two neighbors. Return any valid rearrangement. The starter is `int[] rearrangeArray(int[] nums)`. Both official inputs `[1,2,3,4,5]` and `[6,2,0,9,7]` are tested against the predicate, not a single prescribed output.

A permutation search gives a factorial oracle. A simpler production baseline sorts then interleaves small and large ranks, costing O(n log n) time and an output copy. But distinct values let the linear local-repair wave become strict automatically. Each interior value is then smaller than both neighbors or larger than both, so it cannot equal their average. This is sufficient, not necessary: `[1,2,4]` already satisfies the average rule without being a wave.

![Diagram: Extrema avoid the average](../07-sorting-algorithms/diagrams/wave-average-1968.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Distinct values<br/>1, 2, 3, 4, 5"] --> B["Repair alternating edges<br/>1, 3, 2, 5, 4"]
 B --> C["Each interior value is an extremum<br/>Outside its neighbors' interval"]
 C --> D["Cannot equal their average<br/>Sufficient, not necessary"]
```

</details>

For `[1,2,3,4,5]`, keep 1 < 2, swap 2 and 3 to obtain `[1,3,2,4,5]`, then swap 4 and 5 to obtain `[1,3,2,5,4]`. Every interior value is an extremum. The average predicate holds even though this differs from the official example output.

```java
class Solution {
    public int[] rearrangeArray(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            boolean upward = (i & 1) == 1;
            if (upward ? nums[i - 1] > nums[i] : nums[i - 1] < nums[i]) {
                int held = nums[i]; nums[i] = nums[i - 1]; nums[i - 1] = held;
            }
        }
        return nums;
    }
}
```

There are n-1 constant-work comparisons and at most one swap per edge, so time is O(n), state O(1). The [greedy prefix proof](../patterns/greedy-neighbor-swapping.md) shows later swaps preserve earlier edges. Distinctness is essential to infer strictness from non-strict comparisons. With all equal values, the original average rule can be impossible.

The independent test predicate checks `2L*nums[i] != (long)nums[i-1]+nums[i+1]`. Integer division would round half-values and test the wrong condition. Wide arithmetic also supports library stress cases outside the judge's small nonnegative range. Multiset preservation is checked separately. No online acceptance is claimed.
