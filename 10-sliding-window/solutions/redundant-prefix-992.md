# 992 with one map and a redundant prefix

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Official contract and objective

[992. Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/) is Hard. Count nonempty contiguous positional ranges with exactly K distinct integers. Official bounds are n at most 20,000 and values and K in 1 through n. This native assumes that contract. It does not add negative-target or null semantics. No online verdict is claimed.

## Baseline and earlier alternatives

For each start, grow an end and count types. Count each equality and stop above K. This costs expected O(n squared) with a map. The [two-pass subtraction](distinct-budget-two-pass-992.md) and [earlier simultaneous frontiers](unique-exact-992.md) remain unchanged. Here I use an original redundant-prefix alternate, showing that direct exact counting is possible when extra state accounts for all valid starts.

## State and derivation

Keep a map for the range beginning at left. Strip a leading occurrence only when its value still has another copy. Each strip preserves all live types and adds one to redundant. Once stripping stops, the leftmost live value has exactly one copy. The earliest retained candidate start is left-redundant.

If a new value makes K+1 types, the previous state was already stripped. Its leftmost value is a singleton, so removing it drops the support back to K. All old exact starts included that singleton and the new type, so they now have too many types. Reset redundant to zero. Strip any newly redundant leading copies. When support is K, starts left-redundant through left all have exactly K types. There are redundant+1 of them. A later start loses the singleton and has too few types.

## Original native implementation

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        Map<Integer,Integer> counts = new HashMap<>();
        int left = 0, redundant = 0;
        long total = 0;
        for (int value : nums) {
            counts.put(value, counts.getOrDefault(value, 0) + 1);
            if (counts.size() > k) {
                // Previous trimming left one copy of the first value.
                counts.remove(nums[left++]);
                redundant = 0;
            }
            while (counts.get(nums[left]) > 1) {
                int outgoing = nums[left++];
                counts.put(outgoing, counts.get(outgoing) - 1);
                redundant++;
            }
            if (counts.size() == k) total += redundant + 1L;
        }
        return Math.toIntExact(total);
    }
}
```

The [packaged adapter](../src/main/java/atlas/window/practice/exactdistinct/RedundantPrefix992.java) differs only by package and class declaration. The [native source](../native/redundant-prefix-992/Solution.java) compiles separately. The [tests](../src/test/java/atlas/window/ExactDistinctPracticeTest.java) enumerate all positional ranges independently.

## Dry run

For [1, 2, 1, 2, 3], K 2, the first value has one type and contributes zero. The second creates two types, redundant zero, contribution one. At the third value, strip the old 1, left 1, redundant one, contribution two. At the fourth, strip old 2, left 2, redundant two, contribution three. At the fifth, support becomes three. The current leftmost 1 has one copy, so remove it, left 3, redundant zero. Contribution one gives total seven.

## Correctness and complexity

The retained map describes exactly its stored range. Stripping duplicates preserves support and records every omitted valid start. An excess-type event invalidates all those starts at once and removes exactly the singleton needed to restore the type budget. Only the represented band has exactly K. Count each band once per right endpoint. Each token is inserted once and passed by left at most once, giving expected O(n) time and O(min(n,K+1)) transient map keys. Long avoids intermediate count overflow; official n bounds permit final int.

## Edge cases, errors and revision

For K 1 with [5, 5, 5], redundant grows 0, 1, 2 and contributions are 1, 2, 3. For all unique values and K n, only the full array qualifies. K above reachable support gives zero. Reset redundant on an excess type. Remove the singleton key rather than keeping a zero. Do not transplant this single-removal step into an arbitrary untrimmed window. Explain why trimming makes that one removal valid here, while ordinary at-most repair often needs a while loop.

## Visual explanation

![Diagram: 992 with one map and a redundant prefix](../diagrams/redundant-prefix-992.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Insert new value"] --> B{"Support above K?"}
 B -->|yes| C["Drop previously trimmed singleton at left"]
 C --> D["Reset redundant to zero"]
 B -->|no| E["Strip leading copies while count above one"]
 D --> E
 E --> F["Each strip adds a remembered start"]
 F --> G{"Exactly K types?"}
 G -->|yes| H["Add redundant plus one"]
```

</details>
