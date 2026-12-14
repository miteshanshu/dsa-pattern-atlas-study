# 922. Sort Array By Parity II

[Practice](../07-sorting-algorithms/problem-sets/wave-practice.md) | [Wave note](../07-sorting-algorithms/notes/16-wave-zigzag-sorting.md) | [Repository](../README.md)

[Official problem](https://leetcode.com/problems/sort-array-by-parity-ii/), Easy/free, checked 25 November 2026. An even-length input has exactly half even and half odd values. Return any rearrangement matching index and value parity. Two official examples are `[4,2,5,7]` and `[2,3]`. The Java starter returns `int[]` from `sortArrayByParityII(int[] nums)`.

A copying baseline places each even value into the next even output slot and each odd value into the next odd output slot. That is O(n) time/O(n) space. For the in-place version, scan even positions. If one holds an odd value, find an odd position holding an even value and swap them. The two wrong slots fix each other. Balanced counts guarantee a partner exists; the odd pointer never moves backward.

![Diagram: Parity partner exchange](../07-sorting-algorithms/diagrams/wave-parity-922.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 4, 2, 5, 7<br/>Index 2 has odd value 5"] --> B["Odd index 1 has even value 2<br/>These wrong positions are partners"]
 B --> C["Swap values 5 and 2<br/>Output: 4, 5, 2, 7"]
 C --> D["Value parity matches index parity<br/>Every original value retained"]
```

</details>

On `[4,2,5,7]`, index 0 already works. Index 2 holds 5, so advance the odd pointer to index 1, whose 2 has the wrong parity. Swap to get `[4,5,2,7]`. Both repaired positions work and no earlier even position changes. Duplicates and zeros are fine within the official balanced contract.

```java
class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int odd = 1;
        for (int even = 0; even < nums.length; even += 2) {
            if ((nums[even] & 1) != 0) {
                while ((nums[odd] & 1) != 0) odd += 2;
                int held = nums[even]; nums[even] = nums[odd]; nums[odd] = held;
            }
        }
        return nums;
    }
}
```

Each pointer visits at most half the positions. Time is O(n), extra state O(1), and the same array is returned. The inner loop is not quadratic because its pointer is monotonic. An invalid count balance can exhaust the pointer; the judge contract supplies that balance, while a general-purpose API would validate it first. This pattern is about positional categories, not numeric peak comparisons. Tests verify both parity and the full multiset rather than one accepted permutation. No acceptance claim.
