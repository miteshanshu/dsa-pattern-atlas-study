# Sort Array By Parity with a Predicate Boundary

![Diagram: 05-parity-predicate](../07-sorting-algorithms/diagrams/05-parity-predicate.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Processed prefix contains only even values"] --> B["Scan next input value"]
 B --> C{"Value even?"}
 C -->|yes| D["Swap with evenEnd; grow even prefix"]
 C -->|no| E["Keep it in processed odd region"]
 D --> F["Advance scan"]
 E --> F
```

</details>

[LeetCode 905 Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/) is Easy and free in the checked native metadata. Length 1 to 5000, values 0 to 5000. Return any array whose even values precede every odd value. Relative order is not required.

## Recognise classification rather than full sorting

Sorting all numbers would put 0,1,2,3 in numeric order, which does not group parity. Sorting by a custom parity comparator can work in O(n log n) time, but it solves more order than needed. A fresh even list followed by an odd list gives O(n) time with O(n) extra storage and can preserve group order. The swapping boundary below gives O(n) time with O(1) auxiliary state.

Keep `[0,evenEnd)` even and `[evenEnd,scan)` odd. An even value at scan swaps into the first processed odd slot. That displaced value is odd, so advancing scan is safe. If both positions match, the self-exchange changes nothing. The unknown suffix starts after scan. Every iteration processes one input occurrence.

## Original native adapter

```java
package atlas.sorting.adapters.paritypartition;

public class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int evenEnd = 0;
        for (int i = 0; i < nums.length; i++) {
            if ((nums[i] & 1) == 0) {
                int hold = nums[evenEnd]; nums[evenEnd++] = nums[i]; nums[i] = hold;
            }
        }
        return nums;
    }
}
```

The adapter is a public ordinary-instance `Solution` in a package so all practice classes can compile together. To use the native starter, remove the package line and keep the `int[] sortArrayByParity(int[] nums)` method. It uses no repository helper and returns the same input reference. Native constraints exclude null; this small adapter does not add a separate null contract.

## Dry run

For `[3,1,2,4]`, evenEnd starts 0. Values 3 and 1 leave the prefix empty. At scan 2, swap 2 with 3, giving `[2,1,3,4]` and evenEnd 1. At scan 3, swap 4 with 1, giving `[2,4,3,1]`. The boundary is 2. Both groups satisfy the answer even though 3 precedes 1 in the odd group.

For `[0]`, zero is even and stays at index 0. All-even and all-odd arrays also work. The bit test works for signed values too, but those are an extension beyond the native nonnegative constraints. There is no subtraction overflow.

## Correctness and cost

Initially both processed regions are empty. Each branch preserves their meanings and adds one value to the processed prefix. When scan reaches n, there is no unknown suffix and all even values precede all odd values. Swaps preserve every occurrence. There are n iterations, constant work per iteration, O(n) time and O(1) extra state. It is not stable.

## Hints, mistakes and tests

First ask what property the output needs. Then store the end of the even prefix. Fin ally decide where an even value found later should go. Do not require one exact output array from an any-answer problem. Tests independently check the boundary and sorted occurrence multiset, plus both official examples and the maximum length/value limits. These are local checks, not an online acceptance claim.

See [partitioning](../patterns/four-region-partitioning.md), [colors](color-three-way-partition-75.md) and [practice](../problem-sets/quick-partition-practice.md). The official statement and Java starter were fetched directly; no editorial explanation was copied.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
