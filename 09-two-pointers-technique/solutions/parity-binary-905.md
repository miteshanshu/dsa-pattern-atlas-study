# Sort Array By Parity, do only the grouping requested

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Contract and alternatives

[905 Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/) is currently Easy. Length is 1 to 5000, values 0 to 5000. Any even-prefix/odd-suffix arrangement is valid. Neither stability nor internal sorting is required.

Stable adjacent rotation is correct but can shift quadratically many values when odds precede evens. A buffer gives stable linear output with linear storage. Inward swaps are linear and constant-space because this statement permits unstable output. Earlier array parity implementations stay unchanged; this native accompanies the selected-range contract lesson.

## Invariant and full native Java

[0,left) is even, [left,right) unknown and [right,n) odd. An even left value extends the prefix. An odd exchanges with the last unknown and extends the suffix. The incoming value still needs classification, so leave left unchanged. Empty unknown interval proves grouping. Exchanges preserve the multiset.

```java
class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int left = 0, right = nums.length;
        while (left < right) {
            if ((nums[left] & 1) == 0) left++;
            else {
                int saved = nums[left];
                nums[left] = nums[--right];
                nums[right] = saved;
            }
        }
        return nums;
    }
}
```

This ordinary instance class compiles alone. It mutates and returns the same int[] reference. The [adapter](../src/main/java/atlas/twopointers/adapters/BinaryParity905.java) changes only package and outer class name. It trusts non-null judge input. Bit testing also handles signed values in extended local checks, but those do not alter official constraints.

## Actual example movement

Start [3,1,2,4], left=0,right=4. Swap odd 3 with 4: [4,1,2,3], right=3. Consume even 4, left=1. Swap odd 1 with 2: [4,2,1,3], right=2. Consume 2 and stop at left=right=2. This differs from the displayed official answer but meets its contract. On [0], zero is even and the scan finishes without a swap.

There are n parity tests and one swap call for each odd occurrence, including a possible self swap. Best and worst time are Theta(n+1), space O(1). Stability and no-mutation requirements would need another method.

The [tests](../src/test/java/atlas/twopointers/PartitionApplicationsTest.java) check examples, same-reference return, parity order and independent occurrence preservation. Grouped output with a missing even fails the multiset check. Separate native execution is local evidence, not online acceptance. Return to the [practice route](../problem-sets/partition-contract-practice.md).

![Diagram: parity binary 905](../diagrams/parity-binary-905.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["[3,1,2,4]<br/>left 0,right 4"] --> B["3 odd: swap last unknown 4<br/>[4,1,2,3],right 3"]
 B --> C["Consume even 4<br/>left 1"]
 C --> D["1 odd: swap last unknown 2<br/>[4,2,1,3],right 2"]
 D --> E["Consume even 2<br/>left=right=2<br/>both groups complete"]
```

</details>

[Editable diagram](../diagrams/parity-binary-905.mmd) | [SVG](../diagrams/parity-binary-905.svg)
