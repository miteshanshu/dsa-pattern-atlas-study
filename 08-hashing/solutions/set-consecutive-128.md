# Longest Consecutive Sequence starts only at a boundary

[Practice route](../problem-sets/hashset-basics-practice.md) | [HashSet note](../notes/02-hashset-basics.md) | [Repository](../../README.md)

[LeetCode 128](https://leetcode.com/problems/longest-consecutive-sequence/) asks for a sequence of consecutive values regardless of their input positions. Sorting a copy and scanning distinct neighbors gives a simple O(n log n) baseline and preserves the caller's array. Sorting in place would change that mutation contract. Duplicates must not reset or extend a run.

![Diagram: set-consecutive-128](../diagrams/set-consecutive-128.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Distinct values: 1, 2, 3, 4, 100, 200"] --> B["1 has no predecessor<br/>Expand through 2, 3, 4"]
 B --> C["2, 3, 4 have predecessors<br/>Do not start again"]
 C --> D["100 and 200 each start<br/>Each run has length 1"]
 D --> E["Best run length is 4<br/>Distinct starts prevent repeats"]
```

</details>

A membership set lets me find run boundaries directly. A distinct value x starts a run exactly when x-1 is absent. Expand upward only from those starts. Every finite consecutive component has exactly one smallest value, so it is expanded once. Interior values skip expansion because their predecessor exists. Iterating distinct set values is important: iterating a source with many repeated starts could repeat the same long scan and lose the expected linear bound.

```java
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Solution {
    public int longestConsecutive(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        Set<Integer> values = new HashSet<>();
        for (int value : nums) values.add(value);
        int best = 0;
        for (int value : values) {
            if (value != Integer.MIN_VALUE && values.contains(value - 1)) continue;
            int cursor = value;
            int length = 1;
            while (cursor != Integer.MAX_VALUE && values.contains(cursor + 1)) {
                cursor++;
                length++;
            }
            best = Math.max(best, length);
        }
        return best;
    }
}
```

For 100, 4, 200, 1, 3, 2, the distinct starts are 100, 200 and 1. Only 1 expands through 2, 3, 4. The best length is 4. The set's iteration order does not matter because each component contributes the same length independently. A repeated 1 does not create another expansion because only distinct values are iterated.

The code guards MIN_VALUE before subtracting and MAX_VALUE before adding. Without those guards, signed wrapping could join opposite ends of the integer range into a false consecutive run. The official domain is narrower, but the original class deliberately supports all signed ints. Empty input returns zero and null is rejected. The input is never modified.

Building the set and checking starts uses O(n) expected hash operations. The expansions collectively traverse each distinct member once, so expected total time is O(n) under well-dispersed hashes and bounded integer-key operation cost. Space is O(d) live elements plus table capacity for d distinct values. This is an expected hash-table bound, not an unconditional adversarial worst-case linear guarantee.

Tests cover all three current official examples, 10000 seeded arrays against an independent sorted-copy oracle, repeated 100000 value input, a descending 100000 value run and integer-boundary counterexamples. No online acceptance is claimed. This practice explanation does not complete the later explicit Longest Consecutive Sequence source row.
