# Two Sum: earlier complement index

[Repository](../../README.md) | [Main note](../notes/01-hashmap-basics.md) | [Practice route](../problem-sets/hashmap-basics-practice.md)

## Contract and baseline

[Official problem](https://leetcode.com/problems/two-sum/?search=%2F), Easy 1. Return two distinct original indices whose values sum to target. The official input guarantees one solution and permits either index order. The input array must not be sorted in place if I still intend to return its original positions.

A pair scan tests every i<j and returns the first matching sum. It costs O(n^2) time and O(1) extra space. A sorted value/index copy plus two pointers is another valid approach, but sorting raw values would lose the position association. The map scan below avoids sorting entirely.

## Invariant and recognition

Before processing position i, the map stores an earlier index for each distinct value in positions 0 through i-1. Compute the mathematical complement in long arithmetic. If it fits an int and the map has it, the stored index is earlier than i and cannot equal i. Their values add to the target by construction.

If no complement exists, retain an index for the current value and advance. Querying after insertion would incorrectly allow a single 3 to answer target 6. Keeping only membership would identify the values but not the requested indices. The map need not store every duplicate index because one earlier occurrence is enough for this output contract.

## Dry run

For [3,2,4] and target 6, position 0 needs 3 but the map is empty, so store 3 to 0. Position 1 needs 4 but none exists, so store 2 to 1. Position 2 needs 2 and finds index 1. Return [1,2]. For [3,3], the second 3 finds the first 3 and returns distinct indices.

The standalone extension uses a long complement so Integer.MAX_VALUE and 1 cannot wrap into a false pair for Integer.MIN_VALUE. If no pair exists it throws. The official guarantee makes that branch unnecessary for valid judge input, but explicit failure is safer for a reusable class.

![Diagram: map-two-sum-1](../diagrams/map-two-sum-1.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 3, 2, 4; target six<br/>Index zero needs value three"] --> B["No earlier value<br/>Store 3 to index zero"]
 B --> C["Index one needs value four<br/>Absent, store 2 to index one"]
 C --> D["Index two needs value two<br/>Earlier index one exists"]
 D --> E["Return indices 1 and 2<br/>Distinct original positions"]
```

</details>

## Original native Java 17

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        if (nums == null) throw new NullPointerException("nums");
        Map<Integer, Integer> firstIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            long needed = (long) target - nums[i];
            if (needed >= Integer.MIN_VALUE && needed <= Integer.MAX_VALUE) {
                Integer earlier = firstIndex.get((int) needed);
                if (earlier != null) return new int[]{earlier, i};
            }
            firstIndex.putIfAbsent(nums[i], i);
        }
        throw new IllegalArgumentException("no pair has the requested sum");
    }
}
```

## Costs and checks

The loop performs at most n lookups and n insertions. Under the HashMap dispersion and unit-cost integer-key assumptions, expected total time is O(n), with O(n) stored mappings. This is not a worst-case constant guarantee for every hash operation. The pair-scan oracle uses long sums independently. Native checks include 10000 seeded arrays, all three official examples, duplicates, no-pair rejection and signed-int extremes. No online acceptance claim.
