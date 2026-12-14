# Harmonious subsequences keep frequencies

[Hashing](../README.md) | [Main note](../notes/10-longest-consecutive-sequence.md) | [Repository](../../README.md)

![Diagram: Harmonious subsequences keep frequencies](../diagrams/harmonious-594.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Counts: 1 has 1, 2 has 3<br/>3 has 2, 5 has 1, 7 has 1"] --> B["Pair 1 and 2<br/>Both present: length 4"]
 B --> C["Pair 2 and 3<br/>Both present: length 5"]
 C --> D["Other next keys absent<br/>No spread-one candidate"]
 D --> E["Answer 5<br/>Repeated occurrences matter"]
```

</details>

[LeetCode 594](https://leetcode.com/problems/longest-harmonious-subsequence/) defines a harmonious array by maximum-minus-minimum exactly one. The subsequence may keep every occurrence of either chosen value, in its original relative order. Selecting those occurrences by a source scan always creates a valid subsequence, so the count can be computed without storing positions.

A distinct-value set is insufficient. For `[1,2,2,2,3]`, the best harmonious length is four, not the distinct-run length three. For `[4,4,4]`, the spread is zero, so the answer is zero rather than three.

## Baseline and optimization

One baseline picks each source value x, scans the full array counting x and x+1, and considers the result only if both appear. This is O(n squared) time and constant auxiliary space. Repeated equal candidates recompute the same pair, which is the work a map can summarize.

Build a frequency map once. For each distinct key x, look up x+1. If present, add the two counts. Keep the maximum. There is no need to try x-1 as well: every neighboring pair has exactly one smaller endpoint. At MAX_VALUE there is no representable x+1, so skip that candidate before adding.

## Trace and proof

For `[1,3,2,2,5,2,3,7]`, the map contains 1:1,2:3,3:2,5:1,7:1. Pair 1,2 contributes 4. Pair 2,3 contributes 5. Key 3 has no 4, key 5 has no 6, and key 7 has no 8. The maximum is 5. Map iteration order is irrelevant.

Any harmonious subsequence has some minimum x and maximum x+1. It contains only these two values, and cannot exceed their total frequency in the input. Conversely, choosing all input occurrences of those two present values gives spread exactly one and realizes that total. Maximizing these totals therefore finds the optimum. Requiring the second key to exist excludes spread-zero answers.

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class Solution {
    public int findLHS(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        Map<Integer,Integer> counts = new HashMap<>();
        for (int value : nums) counts.merge(value, 1, Integer::sum);
        int best = 0;
        for (Map.Entry<Integer,Integer> entry : counts.entrySet()) {
            int value = entry.getKey();
            if (value == Integer.MAX_VALUE) continue;
            Integer next = counts.get(value + 1);
            if (next != null) best = Math.max(best, entry.getValue() + next);
        }
        return best;
    }
}
```

The [mechanical Maven adapter](../src/main/java/atlas/hashing/nativeadapters/Harmonious594.java) changes only package and class visibility/name. The native class uses the official findLHS(int[]) signature. It rejects null and leaves the input unchanged. Empty input returns zero as a harmless wider local contract; the current official statement requires at least one element.

## Costs and edges

There are n insertions and d neighbor lookups. With bounded Integer operations and properly dispersed hashing, this is expected O(n) time with amortized growth. The fresh default-grown map retains O(d+1) ordinary storage; a general map traversal also depends on backing capacity. This is not an unconditional worst-case linear hash-table guarantee. The answer fits int because it cannot exceed input length.

Try all equal, only one adjacent pair, several tied pairs, negatives, empty, null, and opposite signed extremes. Widening only the final count does not fix an overflowed neighbor expression. The explicit MAX guard is what prevents MAX_VALUE from looking adjacent to MIN_VALUE.

Tests compare 1500 small arrays against every possible subset and check official examples and boundary behavior. Independent standalone compilation adds 10000 exhaustive-subset cases. Local tests do not imply an online submission. Return to the [practice route](../problem-sets/consecutive-sequence-practice.md) or compare with [distinct sequence starts](../patterns/sequence-start-detection.md).
