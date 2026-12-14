# Max Consecutive Ones III: zeros spend the budget

[Chapter](../README.md) | [Repository](../../README.md)

[Official 1004 task](https://leetcode.com/problems/max-consecutive-ones-iii/), Medium. Current full statement, every example, constraints and Java starter verified.

## Derive the implementation

Turning an interval into all ones needs exactly one flip for each zero already inside it. Therefore it is feasible precisely when zeros<=k. Extra unused flips are allowed. No array element needs to be changed to compute the answer.

Add a zero cost when the right item is zero. While over budget, remove left items and reduce the zero count only for a removed zero. After complete restoration, the earliest remaining start gives the longest feasible range ending here. A discarded over-budget start cannot be repaired by any future extension because a new binary value never reduces zero count.

In [1,1,1,0,0,0,1,1,1,1,0] with k 2, the best length is 6. The second current example with k 3 returns 10. For k 0, the method finds an existing run of ones; for all zeros it returns at most k, bounded by array length. These follow from the same feasibility rule, not special flipping code.

The independent baseline counts zeros in each candidate interval. The scan is O(n), with O(1) live state and no mutation. A single right step may remove many ones before it removes a zero. Using an if while claiming each live window is feasible would be a different algorithm. Some lazy variants can compute a length under another invariant; they are not this fully restored implementation.

The native class trusts binary input and 0<=k<=n as the official task promises. The reusable cost API instead accepts general nonnegative costs and validates completely. Using the numeric sum of binary values as the flip cost would count ones and solve a different question.

## Complete native Java

This class has no repository dependency. Its packaged adapter changes only package and class name for tests.

```java
class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0, zeros = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) zeros++;
            while (zeros > k) {
                if (nums[left++] == 0) zeros--;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
```

Run the chapter tests for verified official examples and independent direct-interval checks. Local tests do not claim an online submission or personal solve history. [Return to the hints](../problem-sets/variable-window-practice.md).

## Visual explanation

![Diagram: Max Consecutive Ones III: zeros spend the budget](../diagrams/variable-zero-budget-1004.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["New zero adds one flip cost; one adds none"] --> B["While zeros exceed k, remove left items"]
 B --> C["Discarded excess cannot recover by extension"]
 C --> D["Record longest feasible width for this end"]
 D --> E["Keep the global maximum without changing the array"]
```

</details>

[Editable diagram source](../diagrams/variable-zero-budget-1004.mmd).
