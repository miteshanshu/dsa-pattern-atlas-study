# 525: keep the earliest boundary for each balance

[Hashing](../README.md) | [Repository](../../README.md)

[Contiguous Array](https://leetcode.com/problems/contiguous-array/) is Medium 525. The official input has 1 through 100000 binary values. Return the maximum length of a contiguous subarray with equal zeros and ones.

A direct baseline extends every left endpoint while counting zeros and ones. This takes Theta(n squared) time and O(1) auxiliary space. A segment is valid exactly when those two counts match. Transforming 0 to -1 and 1 to +1 makes that condition a zero sum, without changing the caller's array.


![Diagram: exact boundary-state reasoning](../diagrams/contiguous-525.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["[0,1,0,1]
initial balance 0 at boundary 0"] --> B["boundary 1 balance -1
store first position 1"]
 B --> C["boundary 2 balance 0
length 2 minus 0 =2"]
 C --> D["boundary 3 balance -1
length 3 minus 1 =2"]
 D --> E["boundary 4 balance 0
length 4 minus 0 =4"]
 E --> F["Do not replace earliest 0
with the later boundary 2"]
```

</details>

[Editable diagram](../diagrams/contiguous-525.mmd).

## Earliest beats most recent

Let balance at boundary j count ones minus zeros in the first j values. A segment [i,j) is balanced exactly when the two balances match. For a fixed j, its length j-i is largest when i is as small as possible. Store only the first boundary for every balance. Seed balance 0 at boundary 0. At each later boundary, retrieve the earlier stored position if present, update the best length, and otherwise retain the new first position. putIfAbsent does not overwrite the earlier position.

The diagram traces all four values. At the final boundary, using the first 0 at boundary 0 yields length 4. Overwriting it at boundary 2 would shrink the answer to 2. This proves both the lookup condition and why the map stores a position rather than a frequency. No monotone sliding-window shrink rule follows from balances that can rise and fall.

The official examples [0,1] and [0,1,0] both return 2. The example [0,1,1,1,1,1,0,0,0] returns 6. All are tested in both assemblies. The independent oracle enumerates every range and counts symbols directly.

## Costs, boundaries and reuse

HashMap operations give expected O(n) time under the dispersion assumption and O(n) auxiliary entries. A signed balance lies between -n and n, so an int is enough. A length is at most n and also fits int. A direct-address array with a safe offset is another O(n)-space option after verifying allocation limits; it is not the map implementation shown here. An ordered map can trade expected time for O(n log (n+1)) worst-case time.

Empty input returns 0 as an extension. Null and nonbinary values are rejected. All-one and all-zero inputs return 0, repeated calls are independent, and input is unchanged. A 100000-element alternating array returns 100000. Local tests include 30000 random direct-count comparisons. The independently compiled native class also passes 30000 oracle queries and the official fixtures. These are local checks, not an online verdict.


## Exact native Java class

[Standalone source](../judge/contiguous-525/Solution.java). Compile this separately from other Solution classes.

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class Solution {
    public int findMaxLength(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        Map<Integer, Integer> first = new HashMap<>();
        first.put(0, 0); // Prefix boundary positions, not element indices.
        int balance = 0, best = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0 && nums[i] != 1) throw new IllegalArgumentException("binary values required");
            balance += nums[i] == 0 ? -1 : 1;
            int boundary = i + 1;
            Integer earliest = first.putIfAbsent(balance, boundary);
            if (earliest != null) best = Math.max(best, boundary - earliest);
        }
        return best;
    }
}
```


[Main lesson](../notes/19-count-equal-prefix-states.md) | [Practice route](../problem-sets/equal-state-practice.md)
