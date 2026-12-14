# First Missing Positive without a separate set

[Practice route](../problem-sets/hashset-basics-practice.md) | [HashSet note](../notes/02-hashset-basics.md) | [Repository](../../README.md)

[LeetCode 41](https://leetcode.com/problems/first-missing-positive/) requires O(n) time and O(1) auxiliary space. A set of positive input values would answer the membership question correctly, followed by queries for 1, 2 and so on. That baseline needs linear extra storage and therefore fails the official space requirement. Sorting would use a different time bound. The required solution must use information already available in the input array.

![Diagram: set-missing-41](../diagrams/set-missing-41.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Array 3, 4, -1, 1<br/>3 moves to its home index 2"] --> B["Array -1, 4, 3, 1<br/>4 moves to index 3"]
 B --> C["Array -1, 1, 3, 4<br/>1 moves to index 0"]
 C --> D["Array 1, -1, 3, 4<br/>Index 1 does not contain 2"]
 D --> E["Return 2<br/>Input order was changed"]
```

</details>

With n slots, if every value 1 through n is present, the answer is n+1. Otherwise the first missing value is within 1 through n. Values outside that range do not need home positions. A usable value v belongs at index v-1. While the current value is usable and its home does not already contain it, swap it into that home and inspect the displaced value now at the current index.

The duplicate guard matters. If both the current cell and its home already contain 1, swapping them would change nothing and the loop would never progress. The range guards also have to run before computing and reading the home index. They make every signed integer value safe, including MIN_VALUE.

```java
import java.util.Objects;

/** Mutates the input by placing each usable value at its home index. */
public class Solution {
    public int firstMissingPositive(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        if (nums.length == Integer.MAX_VALUE)
            throw new IllegalArgumentException("n+1cannot be returned as int");
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int home = nums[i] - 1;
                int displaced = nums[home];
                nums[home] = nums[i];
                nums[i] = displaced;
            }
        }
        for (int i = 0; i < n; i++) if (nums[i] != i + 1) return i + 1;
        return n + 1;
    }
}
```

For 3, 4, -1, 1, start at index 0. Move 3 to index 2, leaving -1 at index 0. At index 1, move 4 to index 3 and bring 1 to index 1. Then move 1 to index 0, bringing -1 to index 1. The array is now 1, -1, 3, 4. The scan finds index 1 does not contain 2, so 2 is missing. Negative values are simply irrelevant to the home-placement invariant.

Every successful swap places one usable value into its correct home. A correct home cannot later be displaced by a different value: only its own matching value targets that home, and the duplicate guard stops that swap. Thus at most n successful placements occur. The outer scan is linear and the total loop work is O(n), not O(n) per index. The final scan is another O(n). Only a few integer variables are used, so auxiliary space is O(1).

This implementation mutates the input. It preserves the multiset of values because every change is a swap, but it does not preserve the original order. Copying the array first would change the auxiliary-space contract to O(n). Empty input returns 1 as an explicit extension beyond the current official minimum length. Null is rejected. An impossible-to-return n+1 for an Integer.MAX_VALUE-length array is rejected explicitly; official lengths are at most 100000.

Tests cover the three official examples, 10000 seeded arrays against an independent repeated-membership scan, integer extremes, a 100000 value descending permutation and an all-duplicate array. Tests also compare sorted before/after values to check the multiset is preserved. Online acceptance is not claimed. The important HashSet lesson is recognizing when a useful Boolean-membership baseline does not satisfy the whole problem contract.
