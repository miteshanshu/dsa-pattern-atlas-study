# 442 Find All Duplicates in an Array

[Practice](../problem-sets/find-duplicates-practice.md) | [Main note](../notes/04-find-duplicates.md) | [Repository](../../README.md)

[Official statement](https://leetcode.com/problems/find-all-duplicates-in-an-array/), Medium. Values are in 1 through n, and each occurs once or twice. Return the values appearing twice in O(n) time with O(1) auxiliary space excluding the answer.

A frequency map or two sets would find the correct values in expected linear time, but uses O(n) auxiliary space. That fails this problem's full requirement. The stronger value domain gives each value a home slot value-1. Its sign can store whether the value has appeared.

![Diagram: The sign at a value's home slot records earlier arrival](../diagrams/duplicates-442.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read absolute arrival v<br/>Home slot is v-1"] --> B["Inspect home sign<br/>Positive: mark negative<br/>Negative: append v"]
 B --> C["Continue with next arrival<br/>Magnitudes stay unchanged"]
 C --> D["After whole scan<br/>Restore every absolute value"]
```

</details>

For [1, 1, 2], read 1 and negate slot 0. Read the second 1; slot 0 is already negative, so append 1. Read 2 and mark slot 1, even if that slot's arrival has already been processed. Finally restore every sign. The answer is [1] and the original input is recovered.

The invariant is that a home slot is negative exactly when that value has appeared in the processed prefix. Marking changes signs only, so absolute magnitudes always recover the original arrivals. At most two copies means a negative slot corresponds to the one required report. With three copies, the same method would append twice, so that generalisation is invalid.

Java source: [native Solution](../native/duplicates-442/Solution.java). The complete scan and restoration each take O(n). Outside the answer, only loop variables and scalar temporaries are used. Restoring on normal completion does not promise the input is unchanged during execution. Concurrent readers must not inspect it mid-scan.

Zero, negative original values, out-of-range values and Integer.MIN_VALUE are outside the official contract. Do not silently treat this as a general replacement for the set method. Test cases compare the result with independent frequency-based reports and verify exact restoration for 3000 seeded valid inputs.

## Java implementation

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> answer = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int value = Math.abs(nums[i]);
            int slot = value - 1;
            if (nums[slot] < 0) answer.add(value);
            else nums[slot] = -nums[slot];
        }
        // The official range is positive. Restore it without an extra array.
        for (int i = 0; i < nums.length; i++) nums[i] = Math.abs(nums[i]);
        return answer;
    }
}
```
