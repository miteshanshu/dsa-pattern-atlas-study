# 324. Wiggle Sort II

[Practice](../07-sorting-algorithms/problem-sets/wave-practice.md) | [Wave note](../07-sorting-algorithms/notes/16-wave-zigzag-sorting.md) | [Repository](../README.md)

[Official problem](https://leetcode.com/problems/wiggle-sort-ii/), Medium/free, checked 25 November 2026. Reorder into `nums[0] < nums[1] > nums[2] < nums[3]...`. Duplicates are allowed and the input is guaranteed feasible. The Java starter is `void wiggleSort(int[] nums)`. The two official examples have inputs `[1,5,1,1,6,4]` and `[1,3,2,2,3,1]`.

A non-strict greedy swap is not enough when an equal neighbor survives. A permutation search is factorial and useful only for tiny test oracles. The reliable sorted construction divides ranks into a smaller half with ceil(n/2) values and a larger half with floor(n/2) values. Fill even valleys from the smaller half's end and odd peaks from the larger half's end.

![Diagram: Reverse-half construction](../07-sorting-algorithms/diagrams/wave-strict-324.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 1, 5, 1, 1, 6, 4"] --> B["Sorted rank halves<br/>Small: 1, 1, 1; large: 4, 5, 6"]
 B --> C["Read both halves backward<br/>Even valleys, odd peaks"]
 C --> D["Output: 1, 6, 1, 5, 1, 4<br/>Strict neighbors, duplicates separated"]
```

</details>

Sorted `[1,1,1,4,5,6]` becomes `[1,6,1,5,1,4]`. For `[1,1,2,2,3,3]`, reverse halves give `[2,3,1,3,1,2]`. Reading halves forward would risk equal boundary neighbors. In reverse order, the right valley is never larger than the left valley beside a peak. The [main proof](../07-sorting-algorithms/notes/16-wave-zigzag-sorting.md#strict-inequalities-change-the-problem) explains the ordered-matching condition and why a feasible input meets it.

```java
import java.util.Arrays;

class Solution {
    public void wiggleSort(int[] nums) {
        int[] ordered = nums.clone();
        Arrays.sort(ordered);
        int low = (nums.length - 1) / 2, high = nums.length - 1;
        for (int i = 0; i < nums.length; i++) {
            nums[i] = ordered[(i & 1) == 0 ? low-- : high--];
        }
    }
}
```

Sorting dominates at O(n log n) time; the snapshot is O(n) space. The method mutates the supplied array but is not constant-space. It deliberately does not claim to meet the optional linear/constant-space followup. `AlternatingOrder.tryStrictMedian` demonstrates the virtual odd-first three-way idea using earlier expected-linear quickselect, with worst quadratic selection and a private O(n) copy for atomic failure. Its detailed invariants and limits are in the main note.

Platform inputs are feasible, but the library also handles impossible multisets by returning false without changing the caller. Empty/singleton library cases are harmless. A raw majority-count bound does not settle odd-length feasibility: `[1,2,2]` has no strict valley-first solution. Exhaustive small arrays compare both library methods with distinct-permutation feasibility; random and official cases also verify multiset preservation. No acceptance claim.
