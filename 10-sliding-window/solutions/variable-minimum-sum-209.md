# Minimum Size Subarray Sum: finish each start

[Chapter](../README.md) | [Repository](../../README.md)

[Official 209 task](https://leetcode.com/problems/minimum-size-subarray-sum/), Medium. Current full statement, every example, constraints and Java starter verified.

## Derive the implementation

Positive values make sufficiency survive extension. Fix a start and reach its first sufficient end. Record that interval before removing the start. Future ends for the same start are longer, so that start is finished. If the live sum becomes insufficient, removing positive values cannot restore it; wait for the next right value.

For target 7 and [2,3,1,2,4,3], first record [0,4), then later [2,5), and finally [4,6) of length 2. The native method returns 2, not the interval. Target 4 with [1,4,4] returns 1; target 11 with eight ones returns 0. Those are every current official example.

A quadratic baseline extends all ends for every start and checks actual sums. The linear method advances each end once and each start at most once. Time O(n), live auxiliary state O(1). Use long for sum even though the official bounds happen to fit a narrower total here. The optional O(n log n) follow-up can binary-search monotone positive prefix sums, but it is not required for this implementation.

Do not return after the first sufficient window, shrink only once, or carry this proof to negative values. The [862 contrast](variable-signed-shortest-862.md) shows why. The reusable core has explicit validation, immutable interval output and zero-cost support; this native class instead trusts the official positive-input promise.

## Complete native Java

This class has no repository dependency. Its packaged adapter changes only package and class name for tests.

```java
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0, best = Integer.MAX_VALUE;
        long sum = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                best = Math.min(best, right - left + 1);
                sum -= nums[left++];
            }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }
}
```

Run the chapter tests for verified official examples and independent direct-interval checks. Local tests do not claim an online submission or personal solve history. [Return to the hints](../problem-sets/variable-window-practice.md).

## Visual explanation

![Diagram: Minimum Size Subarray Sum: finish each start](../diagrams/variable-minimum-sum-209.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Insert the next positive value"] --> B["Sum reaches target?"]
 B --> C["Record nonempty length before removal"]
 C --> D["Remove this start: its earliest sufficient end is now recorded"]
 D --> E["Repeat while sufficient; otherwise expand"]
```

</details>

[Editable diagram source](../diagrams/variable-minimum-sum-209.mmd).
